package pe.com.johimesa;

import lombok.extern.java.Log;

@Log
public class Main {
    public static void main(String[] args) {

        final ReactiveStream<String> publisher1 = new ReactiveStream<>();
        final ReactiveStream<Integer> publisher2 = new ReactiveStream<>();

        final Subscriber<String> subscriber1 = new SubscriberImpl<>(
                str -> "Length: " + str.length(),
                "subscriptor 1"
        );

        final Subscriber<String> subscriber2 = new SubscriberImpl<>(
                str -> "UpperCase: " + str.toUpperCase(),
                "subscriptor 2"
        );

        final Subscriber<Integer> subscriber3 = new SubscriberImpl<>(
                num -> "Value " + num,
                "subscriptor 3"
        );

        final Subscriber<Integer> subscriber4 = new SubscriberImpl<>(
                num -> num + " al cuadrado " + (num * num),
                "subscriptor 4"
        );

        publisher1.subscribe(subscriber1)
        /*publisher1  */          .subscribe(subscriber2);
        publisher2.subscribe(subscriber3)
        /*publisher2   */         .subscribe(subscriber4);

        log.info("---[String]---");
        publisher1.emits("hola");
        publisher1.emits("como");
        publisher1.emits("estas");

        log.info("---[Numbers]---");
        publisher2.emits(45);
        publisher2.emits(100);
        publisher2.emits(3000);

        publisher1.unsubscribe(subscriber1);
        publisher1.unsubscribe(subscriber2);

        publisher2.unsubscribe(subscriber3);
        publisher2.unsubscribe(subscriber4);
    }
}