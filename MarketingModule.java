
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.Scanner;

public class MarketingModule {

    private List<Offer> activeOffers;
    private final String FILE_NAME = "Offers.txt";

    public MarketingModule() {
        this.activeOffers = new ArrayList<>();
        loadOffersFromFile();
    }

    public void createOffer(int offerId, int productID, String description, double discountValue, String validityDateString) {
        LocalDate validUntil = LocalDate.parse(validityDateString);

        Offer newOffer = new Offer(offerId, productID, description, discountValue, validUntil);
        activeOffers.add(newOffer);

        saveOfferToFile(newOffer);
    }

    public String getReport() {
        StringBuilder report = new StringBuilder();

        report.append("\n--- Marketing Report ---\n");
        report.append("Total Active Offers: ").append(activeOffers.size()).append("\n");
        report.append("Offer Details:\n");

        if (activeOffers.isEmpty()) {
            report.append("No active offers available.\n");
        } else {
            for (Offer offer : activeOffers) {
                report.append("ID: ").append(offer.getOfferID())
                        .append(" | Desc: ").append(offer.getOfferDescription())
                        .append(" | Discount: ").append(offer.getDiscountValue())
                        .append("%")
                        .append(" | Expires: ").append(offer.getExpiryDate())
                        .append("\n");
            }
        }
        report.append("------------------------\n");

        return report.toString();
    }

    public List<Offer> getActiveOffers() {
        return activeOffers;
    }

    private void saveOfferToFile(Offer offer) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true); BufferedWriter bw = new BufferedWriter(fw); PrintWriter out = new PrintWriter(bw)) {

            out.println(offer.getOfferID() + ","
                    + offer.getProductID() + ","
                    + offer.getOfferDescription() + ","
                    + offer.getDiscountValue() + ","
                    + offer.getExpiryDate());

        } catch (IOException e) {
            System.err.println("Error saving offer to file: " + e.getMessage());
        }
    }

    private void loadOffersFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");

                if (parts.length == 5) {
                    try {
                        int Offer_id = Integer.parseInt(parts[0].trim());
                        int Product_id = Integer.parseInt(parts[1].trim());
                        String desc = parts[2].trim();
                        double discount = Double.parseDouble(parts[3].trim());
                        LocalDate date = LocalDate.parse(parts[4].trim());

                        Offer loadedOffer = new Offer(Offer_id, Product_id, desc, discount, date);
                        activeOffers.add(loadedOffer);
                    } catch (Exception e) {

                        System.err.println("Skipping invalid line: " + line);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
    }

    public boolean deleteOffer(int offerId) {

        Offer offerToRemove = null;
        for (Offer offer : activeOffers) {
            if (offer.getOfferID() == offerId) {
                offerToRemove = offer;
                break;
            }
        }

        if (offerToRemove == null) {
            return false;
        }
        InventoryModule inventoryModule = new InventoryModule();
        Product product = inventoryModule.findById(offerToRemove.getProductID());
        if (product != null && "ON OFFER".equals(product.getStatus())) {
            product.setPrice(product.getOriginalPrice());
            product.setStatus("NO OFFER");
            inventoryModule.updateProduct(product);
        }
        activeOffers.remove(offerToRemove);
        rewriteOffersToFile();
        return true;
    }

    
    private void rewriteOffersToFile() {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Offer offer : activeOffers) {
                out.println(offer.getOfferID() + ","
                        + offer.getProductID() + ","
                        + offer.getOfferDescription() + ","
                        + offer.getDiscountValue() + ","
                        + offer.getExpiryDate());
            }
        } catch (IOException e) {
            System.err.println("Error updating file: " + e.getMessage());
        }
    }

    public boolean applyOfferToProduct(int offerId, InventoryModule productStorage) {
        Offer offer = null;
        for (Offer o : activeOffers) {
            if (o.getOfferID() == offerId) {
                offer = o;
                break;
            }
        }
        if (offer == null) {
            return false;
        }

        if (LocalDate.now().isAfter(offer.getExpiryDate())) {
            return false;
        }

        Product product = productStorage.findById(offer.getProductID());
        if (product == null) {
            return false;
        }

        if ("ON OFFER".equals(product.getStatus())) {
            return false;
        }

        double discountedPrice
                = product.getOriginalPrice()
                - (product.getOriginalPrice() * offer.getDiscountValue() / 100);

        product.setPrice(discountedPrice);
        product.setStatus("ON OFFER");

        productStorage.updateProduct(product);

        return true;
    }

}
