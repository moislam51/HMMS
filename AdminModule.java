import java.util.ArrayList;

public class AdminModule {

    private EmployeeStorageFile storage;

    
    public AdminModule() {
        this.storage = new EmployeeStorageFile();
    }

    public boolean addEmployee(User u) {
        if (u == null || u.getId() <= 0) return false;

        ArrayList<User> list = storage.load();

        // prevent duplicate ID
        for (User user : list) {
            if (user.getId() == u.getId()) {
                return false;
            }
        }

        list.add(u);
        storage.save(list);
        return true;
    }

    public boolean deleteEmployee(int id) {
        ArrayList<User> list = storage.load();

        User target = null;
        for (User u : list) {
            if (u.getId() == id) {
                target = u;
                break;
            }
        }

        if (target == null) return false;

        list.remove(target);
        storage.save(list);
        return true;
    }

    public boolean updateEmployee(User updated) {
        if (updated == null) return false;

        ArrayList<User> list = storage.load();

        for (User u : list) {
            if (u.getId() == updated.getId()) {
                u.setUsername(updated.getUsername());
                u.setPassword(updated.getPassword());
                u.setRole(updated.getRole());
                storage.save(list);
                return true;
            }
        }

        return false;
    }

    public User searchEmployee(int id) {
        ArrayList<User> list = storage.load();

        for (User u : list) {
            if (u.getId() == id) {
                return u;
            }
        }

        return null;
    }

    public ArrayList<User> listEmployees() {
        return storage.load();
    }
}
