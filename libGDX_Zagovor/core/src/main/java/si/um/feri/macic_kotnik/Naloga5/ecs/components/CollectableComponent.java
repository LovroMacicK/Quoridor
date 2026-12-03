package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

public class CollectableComponent implements Component, Pool.Poolable {
    public int heal;

    @Override
    public void reset()
    {
        heal = 0;
    }
}
