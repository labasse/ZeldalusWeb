package com.syllab.games.services.gdx;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.syllab.games.services.base.DisposableService;
import com.syllab.games.services.base.GWTReadyService;
import com.syllab.games.services.base.ServiceHostBase;
import com.syllab.games.services.base.UpdatableService;

public class GdxBatchService implements UpdatableService, DisposableService, GWTReadyService {

    private final SpriteBatch batch;

    public GdxBatchService() {
        batch = new SpriteBatch();
    }
    public SpriteBatch getBatch() {
        return this.batch;
    }
    @Override
    public void update(ServiceHostBase services) {
        this.batch.begin();
        services.getServices(GdxRenderable.class).forEach(s -> s.render(services));
        this.batch.end();
    }
    @Override
    public void dispose() {
        batch.dispose();
    }
    @Override
    public Class<?>[] getImplementedInterfaces() {
        return new Class<?>[]{
            UpdatableService.class, 
            DisposableService.class
        };
    }

}
