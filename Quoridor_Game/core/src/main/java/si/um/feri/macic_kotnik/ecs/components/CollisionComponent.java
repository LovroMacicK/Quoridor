package si.um.feri.macic_kotnik.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Pool;

public class CollisionComponent implements Component, Pool.Poolable
{
    public Rectangle collider;

    @Override
    public void reset()
    {
        collider = new Rectangle();
    }
}
