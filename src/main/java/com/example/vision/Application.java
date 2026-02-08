package com.example.vision;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.model.Media;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.FileSystemResource;
import org.springframework.util.MimeTypeUtils;
import java.io.File;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public CommandLineRunner chatbot(OllamaChatModel chat) {
        return args -> {
    
            
        try(Scanner scanner = new Scanner(System.in)) {
            System.out.println("Vision Chatbot Started. Place images in 'invoices/' folder.");
            while (true) {
                System.out.print("\nQuery (or 'exit'): ");
                String q = scanner.nextLine();
                if ("exit".equalsIgnoreCase(q)) break;

                File[] files = new File("invoices").listFiles((dir, name) -> name.endsWith(".webp") || name.endsWith(".png") || name.endsWith(".jpg"));
                if (files == null || files.length == 0) {
                    System.out.println("No images found in 'invoices/'");
                    continue;
                }

                var media = new Media(MimeTypeUtils.IMAGE_JPEG, new FileSystemResource(files[0]));
                System.out.println("Analyzing: " + files[0].getName());
                System.out.println("Response: " + chat.call(new Prompt(new UserMessage(q, List.of(media)))).getResult().getOutput().getContent());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        };
    }
}
