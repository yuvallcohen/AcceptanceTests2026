
package acceptance;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ProjectSystemStub implements ProjectSystemBridge {

    private final Map<String, String> projects = new HashMap<>();
    private final Map<String, String> statuses = new HashMap<>();
    private final Set<String> registeredStudents = new HashSet<>();

    @Override
    public String addProject(String projectName,
                             String description,
                             int estimatedHours,
                             String firstName,
                             String lastName,
                             String email,
                             String phone,
                             String organization) {

        if (estimatedHours <= 0) {
            return null;
        }

        String projectCode = "P101";

        projects.put(projectCode, projectName);
        statuses.put(projectCode, "Under Review");

        return projectCode;
    }

    @Override
    public String registerProject(String projectCode,
                                  String[] studentIds,
                                  String supervisorName) {

        if (studentIds.length == 2 &&
            studentIds[0].equals(studentIds[1])) {

            return "Error: Duplicate student ID";
        }

        for (String studentId : studentIds) {
            registeredStudents.add(
                    projectCode + ":" + studentId);
        }

        return "ACCESS101";
    }

    @Override
    public String getProjectStatus(String projectCode) {
        return statuses.get(projectCode);
    }

    @Override
    public boolean projectExists(String projectName) {
        return projects.containsValue(projectName);
    }

    @Override
    public boolean isStudentRegistered(String projectCode,
                                       String studentId) {

        return registeredStudents.contains(
                projectCode + ":" + studentId);
    }
}
