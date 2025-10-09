package pe.com.johimesa;

public interface Subscriber<T> {

    void onNext(T next);
    String getName();
}
