package si.um.feri.macic_kotnik.Naloga4_2.classes.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Collectable extends GameObject
{
    private float speed;
    private int healingAmount;
    private Vector2 colliderOffset;

    public Collectable () { }

    @Override
    public void setUp (Texture texture)
    {
        sprite = new Sprite(texture);
        collider = new Rectangle();

        sprite.setSize(128, 128);
        speed = 200f;
        healingAmount = 10;
    }

    @Override
    public void draw(SpriteBatch batch)
    {
        sprite.draw(batch);
    }

    public void setCollider()
    {
        collider.set(sprite.getX()+40, sprite.getY()+40, sprite.getWidth()-80, sprite.getHeight()-80);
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
    public int getHealingAmount()
    {
     return healingAmount;
    }

    @Override
    public void reset()
    {
        speed = 0f;
        healingAmount = 0;
        sprite.setPosition(0, 0);
        sprite.setRotation(0);
    }


}
