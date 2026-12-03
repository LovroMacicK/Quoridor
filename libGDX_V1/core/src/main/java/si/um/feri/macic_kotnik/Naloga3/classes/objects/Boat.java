package si.um.feri.macic_kotnik.Naloga3.classes.objects;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Pool;

public class Boat extends GameObject
{
    private float speed;
    private int health;
    private int score;
    private Boolean isAlive;
    private float worldWidth = 1024;

    public Boat () {}

    @Override
    public void setUp(Texture texture)
    {
        sprite = new Sprite(texture);
        collider = new Rectangle();

        sprite.setSize(128, 128);
        sprite.setX(480);
        speed = 500f;
        health = 100;
        score = 0;
        isAlive = true;
    }

    @Override
    public void update(float deltaTime)
    {
        collider.set(sprite.getX()+9, sprite.getY(), sprite.getWidth()-9, sprite.getHeight()-5);
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) || Gdx.input.isKeyPressed(Input.Keys.D))
        {
            float x = sprite.getX() + speed * deltaTime;
            x = MathUtils.clamp(x, -16, (worldWidth-112));
            sprite.setX(x);
        }

        else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)  || Gdx.input.isKeyPressed(Input.Keys.A))
        {
            float x = sprite.getX() + (-(speed * deltaTime));
            x = MathUtils.clamp(x, -16, (worldWidth-112));
            sprite.setX(x);
        }
    }
    public Boolean CheckCollision (GameObject object)
    {
            if(collider.overlaps(object.collider))
            {
                return true;
            }
        return  false;
    }

    public int getHealth()
    {
        return health;
    }
    public int getScore()
    {
        return score;
    }
    public void takeHit(int damage)
    {
        if(health > damage)
        {
            health -= damage;
        }
        else
        {
            health = 0;
            isAlive = false;
        }
    }
    public void heal(int amount)
    {
        if(health <= (100-amount))
        {
            health += amount;

        }
        else
        {
            health = 100;
        }
    }
    public void addScore(int amount)
    {
        score += amount;
    }
    public Boolean getIsAlive() { return isAlive; }
    public void restart()
    {
        health = 100;
        score = 0;
        sprite.setX(480);
        isAlive = true;
    }

    @Override
    public void reset()
    {
        speed = 0f;
        health = 100;
        score = 0;
        isAlive = true;
        sprite.setPosition(0, 0);
        sprite.setRotation(0);
    }
}
