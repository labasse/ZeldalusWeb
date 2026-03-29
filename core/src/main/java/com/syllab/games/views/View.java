package com.syllab.games.views;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.syllab.games.services.gdx.GdxBatchService;
import com.syllab.games.services.base.ServiceHostBase;

public abstract class View {
    public void render(ServiceHostBase services) {
        render(services, services.getInstance(GdxBatchService.class).getBatch());
    }
    public abstract void render(ServiceHostBase services, SpriteBatch batch);
}
