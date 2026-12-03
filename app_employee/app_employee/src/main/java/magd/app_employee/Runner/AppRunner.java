package magd.app_employee.Runner;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@AllArgsConstructor
public class AppRunner implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public void run(String @NonNull ... args) throws Exception {

        log.info("### Execute script SQL to start data base 2... ###");

//        var sql = """
//                INSERT INTO product (name, unit_price, stock)
//                VALUES (?, ?, ?)
//                """;
//
//        jdbcTemplate.update(sql, "Pipeline 15", 2499.900, 15.00000);

        log.info("### Product inserted successfully... ###");
    }
}