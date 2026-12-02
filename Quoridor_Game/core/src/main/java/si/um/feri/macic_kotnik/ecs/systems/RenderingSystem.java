package si.um.feri.macic_kotnik.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;
import si.um.feri.macic_kotnik.ecs.components.DimensionComponent;
import si.um.feri.macic_kotnik.ecs.components.PositionComponent;
import si.um.feri.macic_kotnik.ecs.components.TextureComponent;
import si.um.feri.macic_kotnik.ecs.components.ZOrderComponent;
import si.um.feri.macic_kotnik.ecs.config.Mappers;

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
            TextureComponent texture = Mappers.TEXTURE.get(entity);
            PositionComponent position = Mappers.POSITION.get(entity);
            DimensionComponent dimension = Mappers.DIMENSION.get(entity);

            batch.draw(texture.texture, position.x, position.y, dimension.width, dimension.height);
        }
        batch.end();
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        entities = engine.getEntitiesFor(Family.all(
                TextureComponent.class,
                PositionComponent.class,
                ZOrderComponent.class,
                DimensionComponent.class
        ).get());
    }
}
