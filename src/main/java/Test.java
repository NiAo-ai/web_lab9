
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;


@Component
public class Test {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @PostConstruct
    public void test() {
        Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
        System.out.println("Database connection test result: " + result);
    }
}