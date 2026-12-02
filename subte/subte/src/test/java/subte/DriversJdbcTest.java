package subte;

import java.sql.DriverManager;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Comprueba las dependencias y el registro automático JDBC, sin abrir conexiones. */
class DriversJdbcTest {
    @Test
    void cadaUrlSeleccionaElDriverDelMotorCorrespondiente() throws Exception {
        assertEquals("com.mysql.cj.jdbc.Driver",
                DriverManager.getDriver("jdbc:mysql://localhost:3306/subte").getClass().getName());
        assertEquals("org.postgresql.Driver",
                DriverManager.getDriver("jdbc:postgresql://localhost:5432/subte").getClass().getName());
    }
}
