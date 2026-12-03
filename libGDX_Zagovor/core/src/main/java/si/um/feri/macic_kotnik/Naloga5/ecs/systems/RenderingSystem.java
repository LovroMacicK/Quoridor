package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;
import si.um.feri.macic_kotnik.Naloga5.ecs.EntityFactory;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.PositionComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.TextureComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ZOrderComponent;

public class RenderingSystem extends EntitySystem
{
    private ImmutableArray<Entity> entities;
    private Array<Entity> entitiesSorted;
    private SpriteBatch batch;

    public RenderingSystem(SpriteBatch batch)
    {
        super(2);
        this.batch = batch;
        entitiesSorted = new Array<>();
    }

    @Override
    public void update(float deltaTime)
    {
        entitiesSorted.clear();

        for (Entity entity : entities)
        {
            entitiesSorted.add(entity);
        }


        entitiesSorted.sort((a, b) ->
        {
            int zA = a.getComponent(ZOrderComponent.class).order;
            int zB = b.getComponent(ZOrderComponent.class).order;

            return Integer.compare(zA, zB);
        });

        batch.begin();
        for (Entity entity : entitiesSorted)
        {
            TextureComponent texture = entity.getComponent(TextureComponent.class);
            PositionComponent position = entity.getComponent(PositionComponent.class);

            batch.draw(texture.texture, position.x, position.y, texture.width, texture.height);
        }
        batch.end();
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        entities = engine.getEntitiesFor(Family.all(
                TextureComponent.class,
                PositionComponent.class,
                ZOrderComponent.class
        ).get());
    }
}
