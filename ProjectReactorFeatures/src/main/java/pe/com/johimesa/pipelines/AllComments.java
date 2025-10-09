package pe.com.johimesa.pipelines;

import pe.com.johimesa.database.Databasee;
import reactor.core.publisher.Flux;

public class AllComments {

    /**
     * La diferencia entre map y flatMap, el map sale la misma cantidad q entra x ej:
     * box => [item1, item2, item3], [item1, item2]
     * .map box -> botWithLabel = 2 items
     *
     * .flatMap item -> useItem(item) // 5 items
     */
    public static Flux<String> getAllReviewsComments() {
        return Databasee.getDataAsFlux()
                .flatMap(videogame -> Flux.fromIterable(videogame.getReviews()))
                .map(review -> review.getComment());
    }

}
