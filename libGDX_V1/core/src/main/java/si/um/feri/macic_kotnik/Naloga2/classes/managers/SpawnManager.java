package si.um.feri.macic_kotnik.Naloga2.classes.managers;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import si.um.feri.macic_kotnik.Naloga2.classes.objects.Collectable;
import si.um.feri.macic_kotnik.Naloga2.classes.objects.GameObject;
import si.um.feri.macic_kotnik.Naloga2.classes.objects.Obstacle;

public class SpawnManager
{
    public GameObject spawn(float worldWidth, float worldHeight)
    {
        GameObject object;
        int random_obstacle = MathUtils.random(0, 2);
        if (random_obstacle == 0)
        {
            object = new Obstacle(new Texture("Plank.png"), 250f, 10);
            return setSpawnPosition(object, worldWidth, worldHeight);
        }
        else if (random_obstacle == 1)
        {
            object = new Obstacle(new Texture("Barrel.png"), 180f, 25);
            return setSpawnPosition(object, worldWidth, worldHeight);
        }
        else
        {
            object = new Collectable(new Texture("Coin.png"));
            return setSpawnPosition(object, worldWidth, worldHeight);
        }
    }

    private GameObject setSpawnPosition(GameObject object, float worldWidth, float worldHeight)
    {
        object.setX(MathUtils.random(0f, (worldWidth - object.getSpriteWidth())));
        object.setY(worldHeight);
        return object;
    }
}
