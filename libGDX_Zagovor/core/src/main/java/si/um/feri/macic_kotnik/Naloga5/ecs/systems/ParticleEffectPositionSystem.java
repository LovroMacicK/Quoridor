package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ParticleEffectComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.TextureComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.BarrelComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.PlankComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.enums.DataValueEnum.DataValue;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.HealthComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.PositionComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.PlayerComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.UIElementComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ui.ScoreComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ui.TextComponent;

import static si.um.feri.macic_kotnik.Naloga5.ecs.enums.ParticlePositionEnum.ParticlePosition.PLAYER;

public class ParticleEffectPositionSystem extends EntitySystem
{
    private ImmutableArray<Entity> entities;
    private ImmutableArray<Entity> particleEffects;

    public ParticleEffectPositionSystem()
    {
        super(9);
    }


    @Override
    public void update(float deltaTime)
    {
        for (Entity entity : entities)
        {
            for (Entity effect : particleEffects)
            {
                switch (effect.getComponent(ParticleEffectComponent.class).particlePositionEnum)
                {
                    case PLAYER:
                        if (entity.getComponent(PlayerComponent.class) != null)
                        {
                            effect.getComponent(ParticleEffectComponent.class).particleEffect.setPosition(
                                    (entity.getComponent(PositionComponent.class).x + entity.getComponent(TextureComponent.class).width / 2f) - 30f,
                                    entity.getComponent(PositionComponent.class).y
                            );
                        }
                        break;

                    case OBSTACLE:
                        if (entity.getComponent(BarrelComponent.class) != null || entity.getComponent(PlankComponent.class) != null)
                        {
                            effect.getComponent(ParticleEffectComponent.class).particleEffect.setPosition(
                                    (entity.getComponent(PositionComponent.class).x + entity.getComponent(TextureComponent.class).width / 2f),
                                    entity.getComponent(PositionComponent.class).y + entity.getComponent(TextureComponent.class).height / 2f
                            );
                        }
                        break;
                    case UNDEFINED:
                        break;
                }
            }
        }
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        entities = engine.getEntitiesFor(Family.all(
                PositionComponent.class,
                TextureComponent.class
        ).get());

        particleEffects = engine.getEntitiesFor(Family.all(
                ParticleEffectComponent.class
        ).get());
    }
}
