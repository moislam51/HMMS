import java.io.* ;
import javax.swing.*;
public class LoginValidator {
    public static boolean isValid(String username, String password, String id, String role) {
    File file = new File("employees.txt");

    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
        String line;

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(";");
            if (parts.length < 4) continue;

            String fileId = parts[0].trim();
            String fileUser = parts[1].trim();
            String filePass = parts[2].trim();
            String fileRole = parts[3].trim();

            if (fileId.equals(id) &&
                fileUser.equals(username) &&
                filePass.equals(password) &&
                fileRole.equalsIgnoreCase(role)) {
                return true;
            }
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    return false;
}

}
