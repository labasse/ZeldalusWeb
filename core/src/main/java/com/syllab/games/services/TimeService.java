package com.syllab.games.services;

import com.badlogic.gdx.Gdx;
import com.syllab.games.services.base.GWTReadyService;
import com.syllab.games.services.base.ServiceHostBase;
import com.syllab.games.services.base.UpdatableService;

public class TimeService implements UpdatableService, GWTReadyService {
    private float dt = 0f;
    private float time = 0f;

    @Override
    public void update(ServiceHostBase services) {
        dt = Gdx.graphics.getDeltaTime();
        time += dt;
    }
    public float getTime() {
        return time;
    }
    public float getDeltaTime() {
        return dt;
    }
    @Override
    public Class<?>[] getImplementedInterfaces() {
        return new Class<?>[] { UpdatableService.class };
    }

}
