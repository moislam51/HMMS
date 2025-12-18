import java.io.*;
import javax.swing.JOptionPane;

public class LoginModule {

    public static User login(String username, String password,String role) {
     

        try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(";");   // id;username;password;role

                if (parts.length == 4) {

                    int id = Integer.parseInt(parts[0]);
                    String fileUser = parts[1].trim();
                    String filePass = parts[2].trim();
                    String fileRole = parts[3].trim();

                    // Check username + password
                    if (fileUser.equals(username) && filePass.equals(password)  && fileRole.equalsIgnoreCase(role)) {

                        // Return the correct user object based on role
                        switch (fileRole) {

                            case "Admin":
                                return new AdminUser(id, fileUser, filePass);

                            case "Marketing":
                                return new MarketingEmployee(id, fileUser, filePass);

                            case "Inventory":
                                return new InventoryEmployee(id, fileUser, filePass);

                            case "Sales":
                                return new SalesEmployee(id, fileUser, filePass);
                                
                            default:
                                    return null ;
                        }
                    }
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error: " + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE);
        }

        return null; // login failed
    }
}