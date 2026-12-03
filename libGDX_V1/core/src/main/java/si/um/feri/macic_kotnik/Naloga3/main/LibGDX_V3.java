package si.um.feri.macic_kotnik.Naloga3.main;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import si.um.feri.macic_kotnik.Naloga3.classes.screens.GameScreen;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms.
 */

public class LibGDX_V3 extends Game
{
    private float deltaTime;
    private GameScreen gameScreen;

    @Override
    public void create()
    {
        gameScreen = new GameScreen();
    }

    @Override
    public void render()
    {
        deltaTime = Gdx.graphics.getDeltaTime();

        gameScreen.update(deltaTime);
        gameScreen.render();
    }

    @Override
    public void resize(int width, int height)
    {
        gameScreen.resize(width, height);
    }


    @Override
    public void dispose ()
    {
        gameScreen.dispose();
    }
}
