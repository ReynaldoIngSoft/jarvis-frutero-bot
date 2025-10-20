package bot.para.registro.y.consulta.de.ventas.config;

import bot.para.registro.y.consulta.de.ventas.MyTelegramBot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Configuration
public class BotConfig {
    private static final Logger log = LoggerFactory.getLogger(BotConfig.class);
    private final MyTelegramBot myTelegramBot;

    public BotConfig(MyTelegramBot myTelegramBot){
        this.myTelegramBot = myTelegramBot;
    }

    @Bean
    public TelegramBotsApi telegramBotsApi() throws Exception {
        TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
        botsApi.registerBot(myTelegramBot);
        log.info("Bot registrado: {}", myTelegramBot.getBotUsername());
        return botsApi;
    }
}
