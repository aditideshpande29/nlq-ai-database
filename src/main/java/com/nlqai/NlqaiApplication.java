package com.nlqai;

import com.nlqai.service.NLQService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Scanner;

@SpringBootApplication
public class NlqaiApplication {

    public static void main(String[] args) {
        SpringApplication.run(NlqaiApplication.class, args);
    }

    @Bean
    CommandLineRunner run(NLQService nlqService) {
        return args -> {

            Scanner scanner = new Scanner(System.in);

            System.out.println("=== AI Powered NLQ Console Tool ===");

            while (true) {

                System.out.print("\nAsk your question (type exit to stop): ");

                if (!scanner.hasNextLine()) break;

                String question = scanner.nextLine();

                if (question.equalsIgnoreCase("exit")) break;

                nlqService.processQuestion(question);
            }

            scanner.close();
        };
    }
}