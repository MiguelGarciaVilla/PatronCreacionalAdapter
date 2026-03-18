package ejemplo2;

public class StripeGateway {
    public boolean charge(int amountCents,
                          String token) {
        System.out.println("Stripe: cobro de "
                + amountCents + " centavos");
        return true;
    }
}
