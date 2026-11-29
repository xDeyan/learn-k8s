package bg.dyurukov.learnk8s.migrator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DatabaseMigratorApplication {

    static void main(String[] args) {
        SpringApplication.run(DatabaseMigratorApplication.class, args);
    }
}
