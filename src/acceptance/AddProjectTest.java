
package acceptance;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AddProjectTest {

    private ProjectSystemBridge bridge;

    public void setBridge(ProjectSystemBridge bridge) {
        this.bridge = bridge;
    }

    @BeforeEach
    public void setUp() {
        setBridge(BridgeFactory.createBridge());
    }

    @Test
    public void testAddProjectSuccess() {

        assertFalse(bridge.projectExists("Smart Parking"));

        String projectCode = bridge.addProject(
                "Smart Parking",
                "Parking management system",
                120,
                "Yuval",
                "Cohen",
                "Yuval@example.com",
                "050-0000000",
                "Sapir College");

        assertNotNull(projectCode);
        assertFalse(projectCode.trim().isEmpty());

        assertTrue(bridge.projectExists("Smart Parking"));

        String status = bridge.getProjectStatus(projectCode);

        assertNotNull(status);
        assertTrue(
                status.equals("Under Review") ||
                status.equals("Approved") ||
                status.equals("Rejected") ||
                status.equals("In Progress"));
    }

    @Test
    public void testAddProjectNegativeHours() {

        assertFalse(bridge.projectExists("Smart Parking"));

        String projectCode = bridge.addProject(
                "Smart Parking",
                "Parking management system",
                -20,
                "Yuval",
                "Cohen",
                "Yuval@example.com",
                "050-0000000",
                "Sapir College");

        assertNull(projectCode);
        assertFalse(bridge.projectExists("Smart Parking"));
    }
}
