package ejemplo2;

public class Main {
    public static void main(String[] args) {
        StripeGateway stripeAPI = new StripeGateway();
        ProccesadorPago proccesadorPago= new AdapterStripe(stripeAPI);

        proccesadorPago.procesarPago(800);
    }
}
