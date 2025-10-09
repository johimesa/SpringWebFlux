package pe.com.johimesa;

import lombok.AllArgsConstructor;
import lombok.extern.java.Log;
import java.util.function.Function;

@Log
@AllArgsConstructor
public class SubscriberImpl<T> implements Subscriber<T> {

    private final Function<T, String> mapper;
    private final String name;

    @Override
    public void onNext(T next) {
        var apply = mapper.apply(next);
        log.info("[onNext] " + next);
        log.info("[onNext] mapped " + apply);
    }

    @Override
    public String getName() {
        return this.name;
    }
}
