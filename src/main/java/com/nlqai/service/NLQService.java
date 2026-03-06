package com.nlqai.service;

import org.springframework.stereotype.Service;

import java.sql.*;

@Service
public class NLQService {

    private final GemmaService gemmaService;

    private final String url = "jdbc:mysql://localhost:3306/nlq_ai";
    private final String user = "root";
    private final String password = "aditi@2905";

    public NLQService(GemmaService gemmaService) {
        this.gemmaService = gemmaService;
    }

    public void processQuestion(String question) {

        try {

            System.out.println("\nGenerating SQL using AI...");

            // Dynamically fetch schema
            String schema = getTableSchema();

            String prompt = """
You are a SQL generator.

Database schema:
""" + schema + """

Rules:
- Use ONLY the tables and columns listed above
- Return ONLY SQL
- Do not include markdown
- Do not include explanations
- If the user does not mention a date, do not filter by timestamp

Question:
""" + question;

            String sql = gemmaService.generateSQL(prompt);

            // Remove markdown if model adds it
            sql = sql.replace("```sql", "")
                     .replace("```", "")
                     .trim();

            // Remove unwanted date filters if user didn't ask for date
            if (!question.toLowerCase().contains("date")
                    && !question.toLowerCase().contains("day")) {

                sql = sql.replaceAll(
                        "AND DATE\\(timestamp\\).*?;",
                        ";"
                );

                sql = sql.replaceAll(
                        "AND timestamp.*?;",
                        ";"
                );
            }

            System.out.println("Generated SQL:\n" + sql);

            if (!sql.toLowerCase().contains("select")) {
                System.out.println("Only SELECT queries allowed.");
                return;
            }

            System.out.println("\nExecuting Query...\n");

            try (Connection conn = DriverManager.getConnection(url, user, password);
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                ResultSetMetaData meta = rs.getMetaData();
                int columns = meta.getColumnCount();

                boolean hasData = false;

                while (rs.next()) {

                    hasData = true;

                    for (int i = 1; i <= columns; i++) {
                        System.out.print(meta.getColumnName(i) + ": "
                                + rs.getString(i) + " | ");
                    }

                    System.out.println();
                }

                if (!hasData) {
                    System.out.println("No data found.");
                }
            }

        } catch (Exception e) {
            System.out.println("System Error: " + e.getMessage());
        }
    }

    // Fetch table schema from database
    private String getTableSchema() {

    StringBuilder schema = new StringBuilder();

    try (Connection conn = DriverManager.getConnection(url, user, password)) {

        DatabaseMetaData metaData = conn.getMetaData();

        ResultSet tables = metaData.getTables(null, null, "%", new String[]{"TABLE"});

        while (tables.next()) {

            String tableName = tables.getString("TABLE_NAME");

            schema.append("Table: ").append(tableName).append("\nColumns:\n");

            ResultSet columns = metaData.getColumns(null, null, tableName, "%");

            while (columns.next()) {

                schema.append("- ")
                        .append(columns.getString("COLUMN_NAME"))
                        .append(" (")
                        .append(columns.getString("TYPE_NAME"))
                        .append(")\n");
            }

            schema.append("\n");
        }

    } catch (Exception e) {
        System.out.println("Schema detection error: " + e.getMessage());
    }

    return schema.toString();
}
}