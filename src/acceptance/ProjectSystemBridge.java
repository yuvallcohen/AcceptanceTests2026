
package acceptance;

public interface ProjectSystemBridge {

    String addProject(String projectName,
                      String description,
                      int estimatedHours,
                      String firstName,
                      String lastName,
                      String email,
                      String phone,
                      String organization);

    String registerProject(String projectCode,
                           String[] studentIds,
                           String supervisorName);

    String getProjectStatus(String projectCode);

    boolean projectExists(String projectName);

    boolean isStudentRegistered(String projectCode,
                                String studentId);
}
