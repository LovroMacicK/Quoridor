package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.utils.Pool;

public class HealthComponent implements Component, Pool.Poolable
{
    public int maxHealth;
    public int health;
    public boolean isAlive;

    @Override
    public void reset()
    {
        maxHealth = 0;
        health = 0;
        isAlive = true;
    }
}
