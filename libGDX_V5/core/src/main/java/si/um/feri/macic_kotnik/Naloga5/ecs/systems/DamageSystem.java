package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.utils.Array;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.DamageComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.HealthComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.PendingDamageComponent;

public class DamageSystem extends EntitySystem {
    private ImmutableArray<Entity> entities;

    public DamageSystem () {
        super(4);
    }

    @Override
    public void update(float deltaTime) {
        Array<Entity> toRemove = new Array<>();

        for (Entity entity : entities) {
            if(entity.getComponent(PendingDamageComponent.class).damageToTake.size != 0) {
                for (int damage : entity.getComponent(PendingDamageComponent.class).damageToTake) {
                    takeDamage(damage, entity);
                    entity.getComponent(PendingDamageComponent.class).damageToTake.removeValue(damage, true);
                }
            }
        }
    }

    public void takeDamage(int damage, Entity entity) {
        if ( entity.getComponent(HealthComponent.class).isAlive && entity.getComponent(HealthComponent.class).health > damage) {
            entity.getComponent(HealthComponent.class).health -= damage;
        }
        else {
            entity.getComponent(HealthComponent.class).isAlive = false;
        }
    }

    @Override
    public void addedToEngine(Engine engine) {
        entities = engine.getEntitiesFor(Family.all(
            HealthComponent.class,
            PendingDamageComponent.class
        ).get());
    }
}
