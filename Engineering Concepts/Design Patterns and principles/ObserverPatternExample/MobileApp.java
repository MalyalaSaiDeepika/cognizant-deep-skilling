public class MobileApp implements Observer {

    private String name;

    public MobileApp(String name) {
        this.name = name;
    }

    @Override
    public void update(float price) {
        System.out.println("Mobile App (" + name + ") notified. New Price: " + price);
    }
}