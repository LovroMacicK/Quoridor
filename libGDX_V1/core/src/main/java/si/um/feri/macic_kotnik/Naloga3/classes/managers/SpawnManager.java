package si.um.feri.macic_kotnik.Naloga3.classes.managers;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.Pool;
import si.um.feri.macic_kotnik.Naloga3.classes.objects.Collectable;
import si.um.feri.macic_kotnik.Naloga3.classes.objects.GameObject;
import si.um.feri.macic_kotnik.Naloga3.classes.objects.Obstacle;

public class SpawnManager implements Disposable
{
    private Texture plankTexture;
    private Texture barrelTexture;
    private Texture coinTexture;

    public Pool<GameObject> collectablePool;
    public Pool<GameObject> obstaclePool;

    public SpawnManager()
    {
        plankTexture = new Texture("Plank.png");
        barrelTexture = new Texture("Barrel.png");
        coinTexture = new Texture("Coin.png");

        collectablePool = new Pool<GameObject>()
        {
            @Override
            protected GameObject newObject()
            {
                return new Collectable();
            }
        };
        obstaclePool = new Pool<GameObject>()
        {
            @Override
            protected GameObject newObject()
            {
                return new Obstacle();
            }
        };
    }

    public GameObject spawn(float worldWidth, float worldHeight)
    {
        GameObject object;
        int random_obstacle = MathUtils.random(0, 2);
        if (random_obstacle == 0)
        {
            object = obstaclePool.obtain();
            object.setUp(plankTexture);
        }
        else if (random_obstacle == 1)
        {
            object = obstaclePool.obtain();
            object.setUp(barrelTexture);
            ((Obstacle) object).changeSpeed(180f);
        }
        else
        {
            object = collectablePool.obtain();
            object.setUp(coinTexture);
        }
        return setSpawnPosition(object, worldWidth, worldHeight);
    }

    private GameObject setSpawnPosition(GameObject object, float worldWidth, float worldHeight)
    {
        object.setX(MathUtils.random(0f, (worldWidth - object.getSpriteWidth())));
        object.setY(worldHeight);
        return object;
    }
    public void free(GameObject object)
    {
        if (object instanceof Collectable)
        {
            collectablePool.free(object);
        }
        else if (object instanceof Obstacle)
        {
            obstaclePool.free(object);
        }
    }

    @Override
    public void dispose()
    {
        plankTexture.dispose();
        coinTexture.dispose();
        barrelTexture.dispose();
    }

}
