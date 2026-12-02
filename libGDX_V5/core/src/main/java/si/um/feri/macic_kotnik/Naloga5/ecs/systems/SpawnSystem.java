package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.gdx.math.MathUtils;
import si.um.feri.macic_kotnik.Naloga5.ecs.EntityFactory;

public class SpawnSystem extends EntitySystem
{
    private EntityFactory entityFactory;
    private Engine engine;
    private float spawnTimer;
    private float screenHeight;
    private float screenWidth;

    public SpawnSystem(EntityFactory entityFactory, float screenHeight, float screenWidth)
    {
        super(2);
        spawnTimer = 0;
        this.entityFactory = entityFactory;
        this.screenHeight = screenHeight;
        this.screenWidth = screenWidth;
    }

    @Override
    public void update(float deltaTime)
    {
        spawnTimer += deltaTime;
        if (spawnTimer > 1)
        {
            int ran = MathUtils.random(0, 2);
            float x = MathUtils.random(0, screenWidth - 128);
            engine = getEngine();
            if (ran == 0)
            {
                engine.addEntity(entityFactory.barrelObstacle(screenHeight, x));
            }
            else if (ran == 1)
            {
                engine.addEntity(entityFactory.plankObstacle(screenHeight, x));
            }
            else
            {
                engine.addEntity(entityFactory.coinCollectable(screenHeight, x));
            }
            spawnTimer = 0;
        }
    }
}
