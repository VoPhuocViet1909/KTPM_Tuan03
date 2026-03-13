package com.example.demosingletonpattern.singleton;

import java.io.Serializable;

public class SingletonSerializable implements Serializable {
    private SingletonSerializable() { }

    private static class SingletonHelper {
        private static final SingletonSerializable INSTANCE = new SingletonSerializable();
    }

    public static SingletonSerializable getInstance() {
        return SingletonHelper.INSTANCE;
    }

    private Object readResolve() {
        return SingletonHelper.INSTANCE;
    }
}