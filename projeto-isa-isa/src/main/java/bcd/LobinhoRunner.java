package bcd;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class LobinhoRunner implements CommandLineRunner {

    private final App app;

    public LobinhoRunner(App app) {
        this.app = app;
    }

    @Override
    public void run(String... args) throws Exception {
        app.iniciar();
    }
}