package com.example;

import com.spotifyxp.injector.InjectorInterface;

public class InitHello implements InjectorInterface {
    @Override
    public void init() {
        System.out.println("Hello World extension");
    }
}
