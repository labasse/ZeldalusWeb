package com.syllab.games.gwt;

import com.syllab.games.services.base.GWTReadyService;
import com.syllab.games.services.base.ServiceHostBase;

public class GWTServiceHost extends ServiceHostBase {
    @Override
    public void register(Object instance) {
        register(
            instance, 
            ((GWTReadyService)instance).getImplementedInterfaces()
        );
    }
}
