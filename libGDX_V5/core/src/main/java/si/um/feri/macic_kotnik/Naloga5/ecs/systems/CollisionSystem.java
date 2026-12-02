package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import si.um.feri.macic_kotnik.Naloga5.ecs.EntityFactory;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.*;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.PlayerComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ui.ScoreComponent;

public class CollisionSystem extends EntitySystem
{
    ImmutableArray<Entity> players;
    ImmutableArray<Entity> obstacles;
    EntityFactory entityFactory;

    public CollisionSystem(EntityFactory entityFactory)
    {
        super(3);
        this.entityFactory = entityFactory;
    }

    @Override
    public void update(float deltaTime)
    {
        Array<Entity> toRemove = new Array<>();

        for (Entity player : players)
        {
            Rectangle playerCollider = player.getComponent(CollisionComponent.class).collider;
            for (Entity obstacle : obstacles)
            {
                Rectangle obstacleCollider = obstacle.getComponent(CollisionComponent.class).collider;
                if (playerCollider.overlaps(obstacleCollider))
                {
                    player.getComponent(PendingSoundEffectComponent.class).soundsToPlay.add(obstacle.getComponent(SoundEffectComponent.class).sound);
                    if (!toRemove.contains(obstacle, true))
                    {
                        if (obstacle.getComponent(CollectableComponent.class) != null)
                        {
                            player.getComponent(PendingHealComponent.class).healthToTake.add(obstacle.getComponent(HealingComponent.class).healing);
                            player.getComponent(ScoreComponent.class).score++;
                        }
                        else if (obstacle.getComponent(DamageComponent.class) != null)
                        {
                            getEngine().addEntity(entityFactory.woodParticleEffect(obstacle.getComponent(PositionComponent.class).x, obstacle.getComponent(PositionComponent.class).y, obstacle.getComponent(TextureComponent.class).width, obstacle.getComponent(TextureComponent.class).height));
                            player.getComponent(PendingDamageComponent.class).damageToTake.add(obstacle.getComponent(DamageComponent.class).damage);
                        }
                        toRemove.add(obstacle);
                    }
                }
            }
        }
        for (Entity obstacle : toRemove)
        {
            getEngine().removeEntity(obstacle);
        }
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        players = engine.getEntitiesFor(Family.all(
                PlayerComponent.class,
                PositionComponent.class,
                CollisionComponent.class,
                PlayerComponent.class).get());

        obstacles = engine.getEntitiesFor(Family.all(
                PositionComponent.class,
                CollisionComponent.class
        ).exclude(PlayerComponent.class).get());
    }
}
