package bot;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

public class TelegramBot extends TelegramLongPollingBot {

    @Override
    public String getBotUsername() {
        return "avito_drom_parser_bot";
    }

    @Override
    public String getBotToken() {
        return "8733344050:AAEP4WgLyOezWe9pDvmCFzdEpKj5FA5sQhc";
    }

    @Override
    public void onUpdateReceived(Update update) {

        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return;
        }

        String chatId = update.getMessage().getChatId().toString();
        String text = update.getMessage().getText();

        SendMessage message = new SendMessage();
        message.setChatId(chatId);

        if (text.equals("/parse")) {

            String result = SeleniumTest.test();
            message.setText(result);

        } else {

            message.setText("Отправь команду /parse");

        }

        try {
            execute(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}