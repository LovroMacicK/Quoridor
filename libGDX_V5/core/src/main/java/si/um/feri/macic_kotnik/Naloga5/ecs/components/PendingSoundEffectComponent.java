package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Pool;

public class PendingSoundEffectComponent implements Component, Pool.Poolable
{
    public Array<Sound> soundsToPlay;

    @Override
    public void reset()
    {
        soundsToPlay = new Array<>();
    }
}
