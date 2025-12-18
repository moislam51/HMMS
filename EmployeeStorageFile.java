
import java.io.*;
import java.util.*;

public class EmployeeStorageFile {

    private final String filePath = "employees.txt";

    public ArrayList<User> load() {
        ArrayList<User> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                User u = parseUser(line);
                if (u != null) {
                    list.add(u);
                }
            }

        } catch (IOException e) {
            System.out.println("File not found, starting empty");
        }

        return list;
    }

    public void save(ArrayList<User> list) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (User u : list) {
                bw.write(formatUser(u));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Cannot save file");
        }
    }

    private User parseUser(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length < 4) {
                return null; // ignore invalid lines
            }
            int id = Integer.parseInt(parts[0].trim());
            String username = parts[1].trim();
            String password = parts[2].trim();
            String role = parts[3].trim();
            return new User(id, username, password, role);
        } catch (NumberFormatException e) {
            System.out.println("Skipping invalid user line: " + line);
            return null;
        }
    }

    private String formatUser(User u) {
        return u.getId() + ";" + u.getUsername() + ";"
                + u.getPassword() + ";" + u.getRole();
    }

    public ArrayList<Object> loadEmployees() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    public void saveEmployees(ArrayList<Object> employees) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
