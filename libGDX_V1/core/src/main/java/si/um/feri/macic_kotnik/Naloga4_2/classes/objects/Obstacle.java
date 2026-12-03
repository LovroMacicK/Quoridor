package si.um.feri.macic_kotnik.Naloga4_2.classes.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Obstacle extends GameObject
{
    private float speed;
    private int damageAmount;
    private Vector2 colliderOffset;

    public Obstacle() { }

    @Override
    public void setUp (Texture texture)
    {
        sprite = new Sprite(texture);
        collider = new Rectangle();

        sprite.setSize(128, 128);
        this.speed = 250f;
        this.damageAmount = 25;
    }

    public void setCollider()
    {
        collider.set(sprite.getX()+40, sprite.getY()+40, sprite.getWidth()-80, sprite.getHeight()-80);
    }

    public void changeSpeed(float speed)
    {
        this.speed = speed;
    }

    public void setX(float X)
    {
        sprite.setX(X);
    }

    public void setY(float Y)
    {
        sprite.setY(Y);
    }

    @Override
    public void update(float deltaTime)
    {
        sprite.translateY(-(speed * deltaTime));
        setCollider();
    }

    @Override
    public void draw(SpriteBatch batch)
    {
        sprite.draw(batch);
    }
    public int getDamageAmount()
    {
        return damageAmount;
    }

    @Override
    public void reset()
    {
        speed = 0f;
        damageAmount = 0;
        sprite.setPosition(0, 0);
        sprite.setRotation(0);
    }
}
