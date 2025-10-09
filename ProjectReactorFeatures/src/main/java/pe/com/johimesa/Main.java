package pe.com.johimesa;

import lombok.extern.java.Log;
import reactor.core.publisher.Flux;

@Log
public class Main {
    public static void main(String[] args) {

        // Publisher
        Flux<String> flux = Flux.just("jose", "medina", "sánchez")
                .doOnNext(value -> log.info("[onNext]: " + value))
                .doOnComplete(() -> log.info("[onComplete]: Success"));

        // Consumer
        flux.subscribe(s -> log.info("Receiving: " + s),
                throwable -> log.info(throwable.getMessage()),
                () -> log.info("Complete success!"));
    }
}