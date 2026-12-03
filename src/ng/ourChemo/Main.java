package ng.ourChemo;

import ng.ourChemo.presentation.PharmacyConsoleUI;
import ng.ourChemo.utils.DataInitializer;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = new SpringApplicationBuilder(Main.class)
                .web(WebApplicationType.NONE)
                .run(args);

        context.getBean(DataInitializer.class).seedIfEmpty();
        context.getBean(PharmacyConsoleUI.class).start();
    }
}
