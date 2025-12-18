

import java.util.Map;

public class SalesModule {

    private SalesStorage storage;



    public SalesModule() {
        this.storage = new SalesStorage();
    }

   
    
    public int createOrder(Map<Integer, Integer> items) {
        return storage.createOrder(items);
    }

    public void cancelOrder(int orderId) {
        storage.cancelOrder(orderId);
    }

    public SalesStorage getStorage() {
        return storage;
    }
}
