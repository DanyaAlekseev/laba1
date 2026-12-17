public class Shop {
    public static void main(String[] args) {
        String product = "iphone 18 pro";
        int quanity = 100;
        double price = 1199;
        boolean available = true;
        var category = "phone";
        String[] products = {
                "iphone",
                "ipad",
                "macbook",
        };
        System.out.println(product);
        System.out.println(price);
        System.out.println(available);
        System.out.println(category);
        System.out.println(products[1]);
        System.out.println(products[0]);
    }
}