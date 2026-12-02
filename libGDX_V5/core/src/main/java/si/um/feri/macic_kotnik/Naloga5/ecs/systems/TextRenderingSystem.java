package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.HealthComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.PositionComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.PlayerComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.UIElementComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ui.TextComponent;

public class TextRenderingSystem extends EntitySystem
{
    private ImmutableArray<Entity> players;
    private ImmutableArray<Entity> hudElements;

    private SpriteBatch batch;
    private Viewport viewport;

    public TextRenderingSystem(Viewport viewport, SpriteBatch batch)
    {
        super(11);
        this.viewport = viewport;
        this.batch = batch;
    }


    @Override
    public void update(float deltaTime)
    {
        batch.begin();
        for (Entity player : players)
        {
            for (Entity element : hudElements)
            {
                element.getComponent(TextComponent.class).text.draw(batch, element.getComponent(TextComponent.class).valueBefore + element.getComponent(TextComponent.class).valueAfter, element.getComponent(PositionComponent.class).x, element.getComponent(PositionComponent.class).y);
            }
        }
        batch.end();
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
