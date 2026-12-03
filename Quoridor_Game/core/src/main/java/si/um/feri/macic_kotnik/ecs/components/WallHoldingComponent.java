package si.um.feri.macic_kotnik.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.ashley.core.Entity;
import com.badlogic.gdx.utils.Pool;

public class WallHoldingComponent implements Component, Pool.Poolable
{
    public Entity wall;
    @Override
    public void reset()
    {
        wall = null;
    }
}
