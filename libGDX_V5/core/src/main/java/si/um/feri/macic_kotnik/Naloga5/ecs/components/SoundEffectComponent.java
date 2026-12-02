package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.utils.Pool;

public class SoundEffectComponent implements Component, Pool.Poolable
{
    public Sound sound;

    @Override
    public void reset()
    {
        sound = null;
    }
}
