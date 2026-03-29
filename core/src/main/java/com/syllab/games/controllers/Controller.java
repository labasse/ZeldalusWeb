package com.syllab.games.controllers;

import com.syllab.games.services.base.ServiceHostBase;
import com.syllab.games.views.View;

public interface Controller {
    boolean update(ServiceHostBase services);
    View getView(ServiceHostBase services);
}
