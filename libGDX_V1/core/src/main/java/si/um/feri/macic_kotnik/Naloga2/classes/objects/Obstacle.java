package si.um.feri.macic_kotnik.Naloga2.classes.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Rectangle;

public class Obstacle extends GameObject
{
    private float speed;
    private int damageAmount;

    public Obstacle (Texture texture, float speed, int damageAmount)
    {
        sprite = new Sprite(texture);
        collider = new Rectangle();

        sprite.setSize(128, 128);
        this.speed = speed;
        this.damageAmount = damageAmount;
    }

    public void SetCollider()
    {
        collider.set(sprite.getX()+9, sprite.getY(), sprite.getWidth()-9, sprite.getHeight()-5);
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
        SetCollider();
    }
    public int getDamageAmount()
    {
        return damageAmount;
    }
}
