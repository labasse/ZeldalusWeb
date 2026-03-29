package com.syllab.games.services.gdx;

import com.syllab.games.controllers.Controller;
import com.syllab.games.services.base.GWTReadyService;
import com.syllab.games.services.base.ServiceHostBase;
import com.syllab.games.services.base.UpdatableService;

public class GdxControllerViewService implements GdxRenderable, UpdatableService, GWTReadyService {
    private Controller current;

    public GdxControllerViewService(Controller initial) {
        this.change(initial);
    }
    public void change(Controller current) {
        this.current = current;
    }
    public void update(ServiceHostBase services) {
        while(this.current.update(services))
            ;
    }
    @Override
    public void render(ServiceHostBase services) {
        this.current.getView(services).render(services);
    }
    @Override
    public Class<?>[] getImplementedInterfaces() {
        return new Class<?>[]{
            GdxRenderable.class,
            UpdatableService.class
        }; 
    }
    
}
