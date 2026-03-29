package com.syllab.games.lwjgl3;

import com.syllab.games.services.base.ServiceHostBase;

public class ServiceHost extends ServiceHostBase {
    @Override
    public void register(Object instance) {
        register(instance, instance.getClass().getInterfaces());
    }
}
