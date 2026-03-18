package ejemplo1;

public class TelegramAPI {
    public void sendTelegramMessage(
            long chatId,
            String message,
            boolean silent) {
        System.out.println("Telegram ["
                + chatId + "]: " + message);
    }

}
