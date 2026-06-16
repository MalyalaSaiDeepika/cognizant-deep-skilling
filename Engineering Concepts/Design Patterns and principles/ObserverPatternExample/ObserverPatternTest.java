public class ObserverPatternTest {

    public static void main(String[] args) {

        StockMarket stockMarket = new StockMarket();

        Observer mobile1 = new MobileApp("Android User");
        Observer web1 = new WebApp("Chrome User");

        stockMarket.registerObserver(mobile1);
        stockMarket.registerObserver(web1);

        stockMarket.setPrice(150.5f);
        stockMarket.setPrice(155.2f);

        stockMarket.removeObserver(web1);

        stockMarket.setPrice(160.0f);
    }
}