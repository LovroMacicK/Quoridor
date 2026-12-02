package si.um.feri.macic_kotnik.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.PooledEngine;

import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.Viewport;
import si.um.feri.macic_kotnik.ecs.components.CollisionComponent;
import si.um.feri.macic_kotnik.ecs.config.GameConfig;
import si.um.feri.macic_kotnik.ecs.config.Mappers;
import si.um.feri.macic_kotnik.ecs.main.EntityFactory;

import javax.swing.*;

public class GridSystem extends EntitySystem
{
    private final PooledEngine engine;
    private final EntityFactory entityFactory;
    private Viewport viewport;

    private Array<Entity> gaps;

    private final float startX;
    private final float startY;

    private final int numOfRows = 9;
    private final int numOfCellsInRow = 9;

    public GridSystem(PooledEngine engine, float startingPos_x, float startingPos_y, EntityFactory entityFactory, Viewport viewport)
    {
        this.engine = engine;
        this.entityFactory = entityFactory;
        this.viewport = viewport;

        gaps = new Array<>();

        this.startX = startingPos_x;
        this.startY = startingPos_y;
    }

    @Override
    public void update(float deltaTime)
    {
        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT))
        {
            int mouseX = Gdx.input.getX();
            int mouseY = Gdx.input.getY();

            for (Entity gap : gaps)
            {
                viewport.unproject(new Vector2(mouseX, mouseY));
                CollisionComponent collider = Mappers.COLLISION.get(gap);
                if (collider.collider.contains(mouseX, mouseY))
                {
                    System.out.println("Klik!");
                }
            }
        }
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        super.addedToEngine(engine);

        for (int row = 0; row < numOfRows; row++)
        {
            for (int col = 0; col < numOfCellsInRow; col++)
            {
                float x = startX + col * (GameConfig.CELL_WIDTH + GameConfig.CELL_GAP);
                float y = startY + row * (GameConfig.CELL_HEIGHT + GameConfig.CELL_GAP);

                Entity cell = entityFactory.createCell(x, y);
                this.engine.addEntity(cell);

                if (col < numOfCellsInRow - 1)
                {
                    Entity verticalGap = entityFactory.createCellGap(x + GameConfig.CELL_WIDTH, y, GameConfig.CELL_GAP, GameConfig.CELL_HEIGHT);
                    gaps.add(verticalGap);
                    this.engine.addEntity(verticalGap);
                }

                if (row < numOfRows - 1)
                {
                    Entity horizontalGap = entityFactory.createCellGap(x, y + GameConfig.CELL_HEIGHT, GameConfig.CELL_WIDTH, GameConfig.CELL_GAP);
                    gaps.add(horizontalGap);
                    this.engine.addEntity(horizontalGap);
                }
            }
        }
    }
}