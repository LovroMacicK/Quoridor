package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

public class VelocityComponent implements Component, Pool.Poolable
{
    public float speed_X;
    public float speed_Y;

    @Override
    public void reset()
    {
        speed_X = 0;
        speed_Y = 0;
    }
}
