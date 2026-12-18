import com.example.EmployeeSalary;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmployeeSalaryTest {

    EmployeeSalary employee = new EmployeeSalary();

    @Test
    public void testHRA() {
        assertEquals(6000, employee.calculateHRA(30000), 0.001);
    }

    @Test
    public void testDA() {
        assertEquals(3000, employee.calculateDA(30000), 0.001);
    }

    @Test
    public void testGrossSalary() {
        assertEquals(39000, employee.calculateGrossSalary(30000), 0.001);
    }

    @Test
    public void testNetSalary() {
        assertEquals(37050, employee.calculateNetSalary(30000), 0.001);
    }

    @Test
    public void testZeroSalary() {
        assertEquals(0, employee.calculateNetSalary(0), 0.001);
    }
}
