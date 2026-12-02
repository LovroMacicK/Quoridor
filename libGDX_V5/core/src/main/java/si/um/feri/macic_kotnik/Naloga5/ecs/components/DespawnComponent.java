package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

public class DespawnComponent implements Component, Pool.Poolable
{
    public float despawnPosition_x;
    public float getDespawnPosition_y;

    @Override
    public void reset()
    {
        despawnPosition_x = 0;
        getDespawnPosition_y = 0;
    }
}
