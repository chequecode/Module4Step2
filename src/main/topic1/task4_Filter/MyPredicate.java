package main.topic1.task4_Filter;

@FunctionalInterface
public interface MyPredicate<T> {
    boolean test(T t);
}
