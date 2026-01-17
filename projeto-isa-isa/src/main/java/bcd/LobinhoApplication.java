package bcd;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Scanner;

@SpringBootApplication
public class LobinhoApplication {

    public static void main(String[] args) {
        SpringApplication.run(LobinhoApplication.class, args);
    }

    @Bean
    public Scanner scanner() {
        return new Scanner(System.in);
    }

    @Bean
    public CommandLineRunner runApp(App app) {
        return (args) -> {
            app.iniciar();
        };
    }
}