package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.DespawnComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.PositionComponent;

public class DespawnSystem extends EntitySystem
{
    ImmutableArray<Entity> despawnableEntities;

    @Override
    public void update(float deltaTime)
    {
        for (Entity entity : despawnableEntities)
        {
            if (entity.getComponent(PositionComponent.class).x <= entity.getComponent(DespawnComponent.class).despawnPosition_x || entity.getComponent(PositionComponent.class).y <= entity.getComponent(DespawnComponent.class).getDespawnPosition_y)
            {
                getEngine().removeEntity(entity);
            }
        }
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        despawnableEntities = engine.getEntitiesFor(Family.all(
                PositionComponent.class,
                DespawnComponent.class
        ).get());
    }
}
