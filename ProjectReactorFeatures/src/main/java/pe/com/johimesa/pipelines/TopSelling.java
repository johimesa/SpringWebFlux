package pe.com.johimesa.pipelines;

import pe.com.johimesa.database.Databasee;
import pe.com.johimesa.models.Videogame;
import reactor.core.publisher.Flux;

import java.util.List;

public class TopSelling {

    /**
     * return all names of videogames with have a sold > 80
     */
    public static Flux<String> getTopSellingGames() {

        return Databasee.getDataAsFlux()
                .filter(e -> e.getTotalSold() > 80)
                .map(Videogame::getName);
    }
}
