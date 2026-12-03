package magd.app_employee.Runner;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
@AllArgsConstructor
public class SqlFileRunner implements ApplicationRunner {

    private final DataSource dataSource;

    @Override
    public void run(@NonNull ApplicationArguments args) throws Exception {
        log.info("### Loading initial data into the initialized database... ###");

//        var populator = new ResourceDatabasePopulator();
//        populator.setSqlScriptEncoding(StandardCharsets.UTF_8.name());
//        populator.addScript(new ClassPathResource("db/data.sql"));
//        populator.execute(dataSource);

        log.info("### Initial data loaded successfully... ###");
    }
}
