package com.landsea.game.input;

import com.badlogic.gdx.InputAdapter;

public class InputHandler extends InputAdapter {
    
    @Override
    public boolean keyDown(int keycode) {
        // Handle key press
        return true;
    }

    @Override
    public boolean keyUp(int keycode) {
        // Handle key release
        return true;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        // Handle mouse/touch press
        return true;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        // Handle mouse/touch release
        return true;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        // Handle mouse movement
        return true;
    }
}
