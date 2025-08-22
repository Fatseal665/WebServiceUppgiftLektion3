package com.martin.WebService_Uppgifter_Lektion_3;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicInteger;

@RestController
public class CounterController {

    private final AtomicInteger counter = new AtomicInteger();

    @GetMapping("/counter")
    public Counter counter() {

        return new Counter(counter.incrementAndGet(), counter.incrementAndGet(), counter.incrementAndGet());
    }
}
