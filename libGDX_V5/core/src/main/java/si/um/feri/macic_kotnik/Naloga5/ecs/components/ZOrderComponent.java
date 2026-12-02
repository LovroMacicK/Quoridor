package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

public class ZOrderComponent implements Component, Pool.Poolable
{
    public int order;

    @Override
    public void reset()
    {
        order = 0;
    }
}
