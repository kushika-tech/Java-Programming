public class RestaurantBillingSystem {
    public static void main(String[] args) {
        double subtotal = 800, gst = subtotal * 0.05;
        System.out.println("Subtotal: " + subtotal + " | GST(5%): " + gst + " | Grand Total: " + (subtotal + gst));
    }
}
