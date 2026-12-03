package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.PlayerComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.VelocityComponent;

public class InputSystem extends IteratingSystem
{

    public InputSystem()
    {
        super(Family.all(
                PlayerComponent.class,
                        VelocityComponent.class)
                .get());
    }

    @Override
    protected void processEntity(Entity entity, float v)
    {

        VelocityComponent velocity = entity.getComponent(VelocityComponent.class);

        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) || Gdx.input.isKeyPressed(Input.Keys.D))
        {
            velocity.speed_X = 500;
        }
        else if (Gdx.input.isKeyPressed(Input.Keys.LEFT) || Gdx.input.isKeyPressed(Input.Keys.A))
        {
            velocity.speed_X = -500;
        }
        else
        {
            velocity.speed_X = 0;

        }
    }
}
