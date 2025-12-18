import java.time.LocalDate;

public class Offer {

    private int offerID;
    private int productID;
    private String offerDescription;
    private double discountValue;
    private LocalDate ExpiryDate;

    public Offer(int offerID, int productID, String offerDescription, double discountValue, LocalDate ExpiryDate) {
        this.offerID = offerID;
        this.productID = productID;
        this.offerDescription = offerDescription;
        this.discountValue = discountValue;
        this.ExpiryDate = ExpiryDate;
    }

    public int getOfferID() {
        return offerID;
    }

    public void setOfferID(int offerID) {
        this.offerID = offerID;
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public String getOfferDescription() {
        return offerDescription;
    }

    public void setOfferDescription(String offerDescription) {
        this.offerDescription = offerDescription;
    }

    public double getDiscountValue() {
        return discountValue;
    }

    public void setDiscountValue(double discountValue) {
        this.discountValue = discountValue;
    }

    public LocalDate getExpiryDate() {
        return ExpiryDate;
    }

    public void setExpiryDate(LocalDate ExpiryDate) {
        this.ExpiryDate = ExpiryDate;
    }
}