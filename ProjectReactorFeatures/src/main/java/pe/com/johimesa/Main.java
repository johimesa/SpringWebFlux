package pe.com.johimesa;

import reactor.core.publisher.Mono;

public class Main {
    public static void main(String[] args) {

        // Publisher
        Mono<String> mono = Mono.just("Hello world")
                .doOnNext(e -> System.out.println("[onNext] " + e))
                .doOnSuccess(e -> System.out.println("[onSuccess] " + e))
                .doOnError(throwable -> System.err.println(throwable));

        // Consumer
        mono.subscribe(System.out::println,
                throwable -> System.out.println("Error: " + throwable.getMessage()),
                () -> System.out.println("Complete success!"));
    }
}