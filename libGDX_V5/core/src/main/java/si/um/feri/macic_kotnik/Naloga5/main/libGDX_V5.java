package si.um.feri.macic_kotnik.Naloga5.main;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import si.um.feri.macic_kotnik.Naloga5.main.GameScreen;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms.
 */

public class libGDX_V5 extends Game
{

    @Override
    public void create()
    {
        setScreen(new GameScreen());
    }
}
