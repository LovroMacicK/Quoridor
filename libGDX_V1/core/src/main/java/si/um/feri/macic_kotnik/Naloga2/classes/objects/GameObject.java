package si.um.feri.macic_kotnik.Naloga2.classes.objects;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public abstract class GameObject
{
    protected Sprite sprite;
    protected Rectangle collider;

    public void draw(SpriteBatch batch)
    {
        sprite.draw(batch);
    }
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
    public float getSpriteWidth(){ return sprite.getWidth(); }

    public float getHeight()
    {
        return sprite.getHeight();
    }
}
