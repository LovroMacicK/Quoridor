package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.DamageComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.HealthComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.PendingDamageComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.PendingHealComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.PlayerComponent;

public class HealingSystem extends EntitySystem
{
    private ImmutableArray<Entity> entities;

    public HealingSystem()
    {
        super(4);
    }

    @Override
    public void update(float deltaTime)
    {
        for (Entity entity : entities)
        {
            if (entity.getComponent(PendingHealComponent.class).healthToTake.size != 0)
            {
                for (int amount : entity.getComponent(PendingHealComponent.class).healthToTake)
                {
                    takeHealing(amount, entity);
                    entity.getComponent(PendingHealComponent.class).healthToTake.removeValue(amount, true);
                }
            }
        }
    }

    public void takeHealing(int amount, Entity entity)
    {
        if (entity.getComponent(HealthComponent.class).isAlive && entity.getComponent(HealthComponent.class).health > 0 && entity.getComponent(HealthComponent.class).health + amount <= entity.getComponent(HealthComponent.class).maxHealth)
        {
            entity.getComponent(HealthComponent.class).health += amount;
        }
        else if (entity.getComponent(HealthComponent.class).isAlive && entity.getComponent(HealthComponent.class).health > 0 && entity.getComponent(HealthComponent.class).health + amount >= entity.getComponent(HealthComponent.class).maxHealth)
        {
            entity.getComponent(HealthComponent.class).health = entity.getComponent(HealthComponent.class).maxHealth;
        }
        else if (entity.getComponent(HealthComponent.class).health <= 0)
        {
            entity.getComponent(HealthComponent.class).isAlive = false;
        }
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        entities = engine.getEntitiesFor(Family.all(
                HealthComponent.class,
                PendingHealComponent.class
        ).get());
    }
}
