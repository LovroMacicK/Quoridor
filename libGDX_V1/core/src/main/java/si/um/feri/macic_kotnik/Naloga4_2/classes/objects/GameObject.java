package si.um.feri.macic_kotnik.Naloga4_2.classes.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Pool;

public abstract class GameObject implements Pool.Poolable
{
    protected Sprite sprite;
    protected Rectangle collider;

    public abstract void setUp(Texture texture);

    public abstract void draw(SpriteBatch batch);
    public abstract void update (float deltaTime);

    public void setX(float X)
    {
        sprite.setX(X);
    }
    public float getX()
    {
        return sprite.getX();
    }

    public void setY(float Y)
    {
        sprite.setY(Y);
    }
    public float getY()
    {
        return sprite.getY();
    }
    public float getWidth()
    {
        return sprite.getWidth();
    }

    public float getHeight()
    {
        return sprite.getHeight();
    }

    public Rectangle getCollider() {return collider;}

    @Override
    public void reset()
    {
            sprite.setPosition(0, 0);
            sprite.setRotation(0);
            sprite.setScale(1f);
            collider.set(0, 0, 0, 0);
    }
}
