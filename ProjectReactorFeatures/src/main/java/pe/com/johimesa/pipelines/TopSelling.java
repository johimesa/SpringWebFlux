package pe.com.johimesa.pipelines;

import pe.com.johimesa.database.Databasee;
import pe.com.johimesa.models.Videogame;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.stream.Collectors;

public class TopSelling {

    /**
     * return all names of videogames with have a sold > 80
     */
    public static Flux<String> getTopSellingGames() {

        return Databasee.getDataAsFlux()
                .filter(e -> e.getTotalSold() > 80)
                .map(Videogame::getName);
    }

    public static Mono<Double> getSumAllPrices() {
        return Databasee.getDataAsFlux()
                //.filter( v -> v.getIsDiscount())
                .filter(Videogame::getIsDiscount)
                //.map(v -> v.getPrice())
                .map(Videogame::getPrice)
                //.reduce(0.0, (a, b) -> a + b);
                .reduce(0.0, Double::sum);
    }
}
