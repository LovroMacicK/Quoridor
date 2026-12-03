package si.um.feri.macic_kotnik.ecs.systems;

import com.badlogic.ashley.core.*;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import si.um.feri.macic_kotnik.ecs.components.CollisionComponent;
import si.um.feri.macic_kotnik.ecs.components.DimensionComponent;
import si.um.feri.macic_kotnik.ecs.components.PositionComponent;
import si.um.feri.macic_kotnik.ecs.components.WallHoldingComponent;
import si.um.feri.macic_kotnik.ecs.components.tag.GapComponent;
import si.um.feri.macic_kotnik.ecs.config.GameConfig;
import si.um.feri.macic_kotnik.ecs.config.Mappers;
import si.um.feri.macic_kotnik.ecs.main.EntityFactory;

public class CellClickDetectionSystem extends EntitySystem
{
    private Viewport viewport;
    private EntityFactory entityFactory;
    private PooledEngine engine;

    private ImmutableArray<Entity> gaps;

    public CellClickDetectionSystem(Viewport viewport, EntityFactory entityFactory, PooledEngine engine)
    {
        this.viewport = viewport;
        this.entityFactory = entityFactory;
        this.engine = engine;
    }

    @Override
    public void update(float deltaTime)
    {
        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT))
        {
            Vector2 mouse = new Vector2(Gdx.input.getX(), Gdx.input.getY());
            viewport.unproject(mouse);
            for (Entity gap : gaps)
            {
                CollisionComponent collider = Mappers.COLLISION.get(gap);
                WallHoldingComponent wall = Mappers.WALL_HOLDING.get(gap);

                if (collider.collider.contains(mouse) && wall.wall.getComponent(PositionComponent.class)!= null)
                {
                    PositionComponent position = Mappers.POSITION.get(gap);
                    DimensionComponent dimensions = Mappers.DIMENSION.get(gap);

                    Entity entity = entityFactory.createWallHorizontal(position.x, position.y, (dimensions.width*2)+GameConfig.CELL_GAP, dimensions.height);
                    wall.wall = entity;
                    engine.addEntity(entity);
                    System.out.println("Wall");
                }
            }
        }
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        gaps = engine.getEntitiesFor(Family.all(
                GapComponent.class,
                CollisionComponent.class
        ).get());
    }
}
