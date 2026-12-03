package si.um.feri.macic_kotnik.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.PooledEngine;
import si.um.feri.macic_kotnik.ecs.config.GameConfig;
import si.um.feri.macic_kotnik.ecs.main.EntityFactory;

public class GridSystem extends EntitySystem
{
    private final PooledEngine engine;
    private final EntityFactory entityFactory;

    private final float startX;
    private final float startY;

    private final int numOfRows = 9;
    private final int numOfCellsInRow = 9;

    public GridSystem(PooledEngine engine, float startingPos_x, float startingPos_y, EntityFactory entityFactory)
    {
        this.engine = engine;
        this.entityFactory = entityFactory;

        this.startX = startingPos_x;
        this.startY = startingPos_y;
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        super.addedToEngine(engine);

        for (int row = 0; row < GameConfig.CELL_COUNT_X; row++)
        {
            for (int col = 0; col < GameConfig.CELL_COUNT_Y; col++)
            {
                float x = startX + col * (GameConfig.CELL_WIDTH + GameConfig.CELL_GAP);
                float y = startY + row * (GameConfig.CELL_HEIGHT + GameConfig.CELL_GAP);

                Entity cell = entityFactory.createCell(x, y);
                this.engine.addEntity(cell);

                if (col < numOfCellsInRow - 1)
                {
                    Entity verticalGap = entityFactory.createCellGap(x + GameConfig.CELL_WIDTH, y, GameConfig.CELL_GAP, GameConfig.CELL_HEIGHT);
                    this.engine.addEntity(verticalGap);
                }

                if (row < numOfRows - 1)
                {
                    Entity horizontalGap = entityFactory.createCellGap(x, y + GameConfig.CELL_HEIGHT, GameConfig.CELL_WIDTH, GameConfig.CELL_GAP);
                    this.engine.addEntity(horizontalGap);
                }
            }
        }
    }
}