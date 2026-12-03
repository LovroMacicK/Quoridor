package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import si.um.feri.macic_kotnik.Naloga5.ecs.enums.DataValueEnum.DataValue;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.HealthComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.PositionComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.PlayerComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.UIElementComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ui.ScoreComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ui.TextComponent;

public class TextValueSystem extends EntitySystem
{
    private ImmutableArray<Entity> players;
    private ImmutableArray<Entity> hudElements;

    public TextValueSystem()
    {
        super(9);
    }

    @Override
    public void update(float deltaTime)
    {
        for (Entity player : players)
        {
            DataValue dataValue;
            for (Entity element : hudElements)
            {
                switch (element.getComponent(TextComponent.class).dataValue)
                {
                    case SCORE:
                        element.getComponent(TextComponent.class).valueAfter = Integer.toString(player.getComponent(ScoreComponent.class).score);
                        break;
                    case HEALTH:
                        element.getComponent(TextComponent.class).valueAfter = Integer.toString(player.getComponent(HealthComponent.class).health);
                        break;
                }
            }
        }
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        players = engine.getEntitiesFor(Family.all(
                HealthComponent.class,
                PlayerComponent.class
        ).get());

        hudElements = engine.getEntitiesFor(Family.all(
                UIElementComponent.class,
                PositionComponent.class,
                TextComponent.class
        ).get());
    }
}
