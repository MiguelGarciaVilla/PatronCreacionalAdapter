package ejemplo2;

public class AdapterStripe implements ProccesadorPago {
    private StripeGateway stripeAPI;
    public AdapterStripe(StripeGateway gateway) {
        this.stripeAPI = gateway;
    }
    @Override
    public boolean procesarPago(double monto) {
        int amountCents = (int) (monto * 100);
        String tokenPorDefecto = "token123";
        return stripeAPI.charge(amountCents, tokenPorDefecto);
    }
}
