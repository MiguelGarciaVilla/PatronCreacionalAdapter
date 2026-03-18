package ejemplo1;

public class AdapterTelegram implements ServicioMensajeria{
    private TelegramAPI  telegramAPI;
    public AdapterTelegram(TelegramAPI api){
        this.telegramAPI = api;
    }

    @Override
    public void enviarMensaje(String destinatario, String texto) {
        long idDestinatario= Long.parseLong(destinatario);
        telegramAPI.sendTelegramMessage(idDestinatario, texto, false);
    }
}
