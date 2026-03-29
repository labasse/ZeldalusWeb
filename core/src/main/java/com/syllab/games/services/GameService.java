package com.syllab.games.services;

import com.syllab.games.models.Character;
import com.syllab.games.models.Daedalus;
import com.syllab.games.services.base.DisposableService;
import com.syllab.games.services.base.GWTReadyService;

public class GameService implements DisposableService, GWTReadyService {
    private final Daedalus map;
    private final Character character;

    public GameService() {
        this.map = new Daedalus();
        this.character = new Character(map);
        this.character.addBorderListener(c -> reset());
    }
    @Override
    public void dispose() {
        // only for gwt to have getInterfaces()
    }
    public Daedalus getMap() {
        return this.map;
    }
    public Character getCharacter() {
        return this.character;
    }
    public void reset() {
        this.character.reset();
        this.map.reset();
    }
    @Override
    public Class<?>[] getImplementedInterfaces() {
        return new Class<?>[] { DisposableService.class };
    }

}
