package ejemplo1;

public class Main {
    public static void main(String[] args) {
        TelegramAPI telegramAPI = new TelegramAPI();
        ServicioMensajeria servicioMensajeria= new AdapterTelegram(telegramAPI);

        servicioMensajeria.enviarMensaje("1234", "hola");
    }
}
