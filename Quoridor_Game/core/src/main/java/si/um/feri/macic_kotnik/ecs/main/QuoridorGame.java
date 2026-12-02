package si.um.feri.macic_kotnik.ecs.main;

import com.badlogic.gdx.Game;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms.
 */
public class QuoridorGame extends Game
{

    @Override
    public void create()
    {
        setScreen(new GameScreen());
    }

    @Override
    public void dispose()
    {
        if (getScreen() != null)
        {
            getScreen().dispose();
        }
        super.dispose();
    }
}
