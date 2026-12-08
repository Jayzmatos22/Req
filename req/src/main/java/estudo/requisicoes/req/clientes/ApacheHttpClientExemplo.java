package estudo.requisicoes.req.clientes;

import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.message.BasicHeader;
import org.apache.hc.core5.util.Timeout;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.List;

@Configuration
public class ApacheHttpClientExemplo {

    @Bean
    public CloseableHttpClient httpclient() {
        // requestconfig para configurar timeouts
        RequestConfig config = RequestConfig.custom()
                .setConnectionRequestTimeout(Timeout.ofSeconds(5))
                .setResponseTimeout(Timeout.ofSeconds(5))
                .build();

        // client
        return HttpClients.custom()
                .setDefaultRequestConfig(config)
                .setDefaultHeaders(List.of(
                        new BasicHeader("accept", "application/json")))
                .build();
    }
}
