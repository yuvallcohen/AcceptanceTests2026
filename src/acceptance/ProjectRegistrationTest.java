
package acceptance;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProjectRegistrationTest {

    private ProjectSystemBridge bridge;

    public void setBridge(ProjectSystemBridge bridge) {
        this.bridge = bridge;
    }

    @BeforeEach
    public void setUp() {
        setBridge(BridgeFactory.createBridge());
    }

    @Test
    public void testRegistrationSuccess() {

        String[] studentIds = {
                "123456782", "987654324"
        };

        assertFalse(bridge.isStudentRegistered(
                "P101", studentIds[0]));

        assertFalse(bridge.isStudentRegistered(
                "P101", studentIds[1]));

        String result = bridge.registerProject(
                "P101",
                studentIds,
                "David Levi");

        assertNotNull(result);
        assertFalse(result.trim().isEmpty());
        assertFalse(result.startsWith("Error:"));

        assertTrue(bridge.isStudentRegistered(
                "P101", studentIds[0]));

        assertTrue(bridge.isStudentRegistered(
                "P101", studentIds[1]));
    }

    @Test
    public void testRegistrationDuplicateId() {

        String[] studentIds = {
                "123456782", "123456782"
        };

        assertFalse(bridge.isStudentRegistered(
                "P101", studentIds[0]));

        String result = bridge.registerProject(
                "P101",
                studentIds,
                "David Levi");

        assertEquals("Error: Duplicate student ID", result);

        assertFalse(bridge.isStudentRegistered(
                "P101", studentIds[0]));
    }
}
