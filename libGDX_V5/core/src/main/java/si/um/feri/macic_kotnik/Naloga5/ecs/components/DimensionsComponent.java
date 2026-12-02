package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

public class DimensionsComponent implements Component, Pool.Poolable
{
    public float width;
    public float height;

    @Override
    public void reset()
    {
        width = 0;
        height = 0;
    }
}
