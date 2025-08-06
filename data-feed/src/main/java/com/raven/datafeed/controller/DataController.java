package com.raven.datafeed.controller;

import com.raven.datafeed.consumer.DataFeedConsumer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/data")
@RequiredArgsConstructor
public class DataController {
    private final DataFeedConsumer consumer;

    @GetMapping
    public void publish() {
        consumer.consumeDataAndPublish();

    }

}
