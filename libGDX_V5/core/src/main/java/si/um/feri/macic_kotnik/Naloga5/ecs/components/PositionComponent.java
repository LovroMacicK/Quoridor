package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

public class PositionComponent implements Component, Pool.Poolable
{
    public float x;
    public float y;

    @Override
    public void reset()
    {
        x = 0;
        y = 0;
    }
}
