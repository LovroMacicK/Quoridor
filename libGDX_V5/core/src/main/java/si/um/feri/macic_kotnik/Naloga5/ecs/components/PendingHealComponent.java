package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Pool;

public class PendingHealComponent implements Component, Pool.Poolable
{
    public Array<Integer> healthToTake;

    @Override
    public void reset()
    {
        healthToTake = new Array<>();
    }
}
