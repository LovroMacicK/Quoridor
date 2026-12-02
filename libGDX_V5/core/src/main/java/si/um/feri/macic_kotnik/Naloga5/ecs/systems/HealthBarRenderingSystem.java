package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.Viewport;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.DimensionsComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.HealthComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.PositionComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.PlayerComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.UIElementComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ui.ShapeComponent;

public class HealthBarRenderingSystem extends EntitySystem
{
    private ImmutableArray<Entity> players;
    private ImmutableArray<Entity> hudElements;

    private Viewport viewport;

    public HealthBarRenderingSystem(Viewport viewport)
    {
        super(10);
        this.viewport = viewport;
    }


    @Override
    public void update(float deltaTime)
    {
        for (Entity player : players)
        {
            for (Entity element : hudElements)
            {
                float width = 200 * (player.getComponent(HealthComponent.class).health / 100f);
                viewport.apply();
                element.getComponent(ShapeComponent.class).shape.setProjectionMatrix(viewport.getCamera().combined);

                element.getComponent(ShapeComponent.class).shape.begin(ShapeRenderer.ShapeType.Filled);

                element.getComponent(ShapeComponent.class).shape.setColor(Color.RED);
                element.getComponent(ShapeComponent.class).shape.rect(element.getComponent(PositionComponent.class).x, element.getComponent(PositionComponent.class).y, width, element.getComponent(DimensionsComponent.class).height);

                element.getComponent(ShapeComponent.class).shape.end();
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
                ShapeComponent.class,
                DimensionsComponent.class
        ).get());
    }
}
