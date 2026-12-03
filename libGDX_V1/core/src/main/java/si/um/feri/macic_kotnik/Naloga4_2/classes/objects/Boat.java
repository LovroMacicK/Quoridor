package si.um.feri.macic_kotnik.Naloga4_2.classes.objects;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

public class Boat extends GameObject
{
    private float speed;
    private int health;
    private int score;
    private Boolean isAlive;
    private float worldWidth = 1024;
    private ParticleEffect waterParticle;
    private ParticleEffect woodParticle;

    public Boat () {}

    @Override
    public void setUp(Texture texture)
    {
        sprite = new Sprite(texture);
        collider = new Rectangle();

        sprite.setSize(128, 128);
        sprite.setX(480);
        sprite.setY(15);
        speed = 500f;
        health = 100;
        score = 0;
        isAlive = true;
        waterParticle = new ParticleEffect();
        waterParticle.load(
            Gdx.files.internal("ship_wake.p"),
            Gdx.files.internal("")
            );
        waterParticle.start();
        woodParticle = new ParticleEffect();
        woodParticle.load(
            Gdx.files.internal("wood_impact.p"),
            Gdx.files.internal("")
        );
    }

    @Override
    public void update(float deltaTime)
    {
        collider.set(sprite.getX()+17, sprite.getY(), sprite.getWidth()-31, sprite.getHeight()-5);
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
        waterParticle.setPosition(
            (sprite.getX() + sprite.getWidth() / 2f)-30f,
            sprite.getY()
        );
    }
    @Override
    public void draw(SpriteBatch batch)
    {
        sprite.draw(batch);
    }

    public void drawParticle(SpriteBatch batch, float delta)
    {
        waterParticle.draw(batch, delta);
        woodParticle.draw(batch, delta);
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

    public void woodHit(GameObject object)
    {
        woodParticle.setPosition(
            object.sprite.getX() + object.sprite.getWidth() / 2f,
            object.sprite.getY() + object.sprite.getHeight() / 2f
        );

        woodParticle.reset();
        woodParticle.start();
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
