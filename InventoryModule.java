
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InventoryModule {

    private List<Product> products;
    private final String fileName = "products.txt";

    public InventoryModule() {
        products = new ArrayList<>();
        loadProductsFromFile();
    }

    // Controller Files Functions
    private void loadProductsFromFile() {
        products.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length != 8) {
                    continue;
                }
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                int qty = Integer.parseInt(parts[2]);
                double price = Double.parseDouble(parts[3]);
                double originalPrice = Double.parseDouble(parts[4]);
                String cat = parts[5];
                String stat = parts[6];
                LocalDate expiry = LocalDate.parse(parts[7]);
                Product p = new Product(id, name, qty, originalPrice, cat, expiry);
                products.add(p);
                p.setStatus(stat);
                p.setPrice(price);
            }
        } catch (IOException e) {
            System.out.println("File not found or error reading file.");
        }
    }

    private void saveProductsToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (Product p : products) {
                pw.println(p.getId() + ";" + p.getName() + ";" + p.getQuantity() + ";"
                        + p.getPrice() + ";" + p.getOriginalPrice() + ";" + p.getCategory() + ";" + p.getStatus() + ";" + p.getExpiryDate());
            }
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }

    // Controller Logic Functions 
    public void addProduct(Product p) {
        products.add(p);
        saveProductsToFile();
    }

    public void updateProduct(Product product) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == product.getId()) {
                products.set(i, product);
                saveProductsToFile();
                return;
            }
        }
    }

    public boolean deleteProduct(int productId) {
        for (Product p : products) {
            if (p.getId() == productId) {
                products.remove(p);
                saveProductsToFile();
                return true;
            }
        }
        return false;
    }

    public Product findById(int productId) {
        for (Product p : products) {
            if (p.getId() == productId) {
                return p;
            }
        }
        return null;
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public List<Product> checkExpiry() {
        List<Product> expired = new ArrayList<>();
        for (Product p : products) {
            if (LocalDate.now().isAfter(p.getExpiryDate())) {
                expired.add(p);
            }
        }
        return expired;
    }

    public List<Product> checkLowStock() {
        List<Product> low = new ArrayList<>();
        for (Product p : products) {
            if (p.getQuantity() <= 5) {
                low.add(p);
            }
        }
        return low;
    }
}
