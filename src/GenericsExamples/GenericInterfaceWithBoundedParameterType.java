package GenericsExamples;

public interface GenericInterfaceWithBoundedParameterType<T extends Number> {
    T get();
    void set(T item);
}
