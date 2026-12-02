package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Pool;

public class CollisionComponent implements Component, Pool.Poolable
{
    public Rectangle collider;
    public float offset_x;
    public float offset_y;
    public float offset_width;
    public float offset_height;

    @Override
    public void reset()
    {
        collider = new Rectangle();
        offset_x = 0;
        offset_y = 0;
        offset_width = 0;
        offset_height = 0;
    }
}
