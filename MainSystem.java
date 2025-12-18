
public class MainSystem {

    private User currentUser = null;
    private final LoginModule loginModule = new LoginModule();

    private final AdminModule adminModule = new AdminModule();
    private final MarketingModule marketingModule = new MarketingModule();
    private final InventoryModule inventoryModule = new InventoryModule();
    private final SalesModule salesModule = new SalesModule();

    public boolean login(String username, String password, String role) {
        currentUser = loginModule.login(username, password, role);
        return currentUser != null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void logout() {
        currentUser = null;
    }

    public Object loadMenuByRole() {

        if (currentUser == null) {
            return null;
        }

        switch (currentUser.getRole()) {

            case "Admin":
                return adminModule;

            case "Marketing":
                return marketingModule;

            case "Inventory":
                return inventoryModule;

            case "Sales":
                return salesModule;

            default:
                return null;
        }
    }
}
