package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

public class HealingComponent implements Component, Pool.Poolable
{
    public int healing;

    @Override
    public void reset()
    {
        healing = 0;
    }
}
