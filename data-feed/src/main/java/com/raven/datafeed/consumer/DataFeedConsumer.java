package com.raven.datafeed.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.raven.datafeed.producer.DataProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@Slf4j
public class DataFeedConsumer {

    private final WebClient webClient;

    private final DataProducer dataProducer;

    public DataFeedConsumer(final WebClient.Builder webClientBuilder, final DataProducer dataProducer) {
        this.webClient = webClientBuilder
                .baseUrl("https://stream.wikimedia.org/v2")
                .build();
        this.dataProducer = dataProducer;
    }

    public void consumeDataAndPublish() {
        webClient.get()
                .uri("/stream/recentchange")
                .retrieve()
                .bodyToFlux(String.class)
                .subscribe(dataProducer::send) ;
    }
}
