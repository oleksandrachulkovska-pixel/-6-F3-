package org.example.collections;

@FunctionalInterface
public interface Printer<T> {

    void print(T value);
}