package pe.com.johimesa;

import lombok.extern.java.Log;
import pe.com.johimesa.pipelines.AllComments;
import pe.com.johimesa.pipelines.TopSelling;
import reactor.core.publisher.Flux;

@Log
public class Main {
    public static void main(String[] args) {

        // Publisher
        var result = TopSelling.getTopSellingGames()
                .doOnNext( v -> log.info(v))
                .doOnError(e -> log.info(e.getMessage()))
                .doOnComplete(() -> log.info("Complete success!"));

        // Consumer
        result.subscribe(System.out::println);


        // Publisher
        var result1 = TopSelling.getSumAllPrices();
        result1.subscribe(v -> log.info("Price total: " + v));

        AllComments.getAllReviewsComments()
                .subscribe(c -> log.info("Comment: " + c));
    }
}