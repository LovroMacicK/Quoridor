package si.um.feri.macic_kotnik.Naloga2.classes.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Rectangle;

public class Collectable extends GameObject
{
    private float speed;
    private int healingAmount;

    public Collectable (Texture texture)
    {
        sprite = new Sprite(texture);
        collider = new Rectangle();

        sprite.setSize(128, 128);
        speed = 200f;
        healingAmount = 10;
    }

    public void SetCollider()
    {
        collider.set(sprite.getX()+10, sprite.getY()+10, sprite.getWidth()-10, sprite.getHeight()-10);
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
        SetCollider();
        sprite.translateY(-(speed * deltaTime));
    }
    public int getHealingAmount()
    {
     return healingAmount;
    }


}
