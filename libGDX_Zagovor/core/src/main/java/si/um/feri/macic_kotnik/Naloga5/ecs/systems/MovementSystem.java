package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.systems.IteratingSystem;
import com.badlogic.gdx.math.MathUtils;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.CollisionComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.PositionComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.TextureComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.VelocityComponent;

public class MovementSystem extends IteratingSystem
{
    private float screenWidth;
    private float screenHeight;

    public MovementSystem(float screenWidth, float screenHeight)
    {
        super(Family.all(VelocityComponent.class,
                PositionComponent.class,
                CollisionComponent.class
        ).get(), 1);
        this.screenHeight = screenHeight;
        this.screenWidth = screenWidth;
    }

    @Override
    protected void processEntity(Entity entity, float deltaTime)
    {
        PositionComponent position = entity.getComponent(PositionComponent.class);
        VelocityComponent velocity = entity.getComponent(VelocityComponent.class);
        CollisionComponent collider = entity.getComponent(CollisionComponent.class);
        TextureComponent texture = entity.getComponent(TextureComponent.class);

        position.x += velocity.speed_X * deltaTime;
        position.x = MathUtils.clamp(position.x, 0, screenWidth - texture.width);

        position.y += velocity.speed_Y * deltaTime;
        position.y = MathUtils.clamp(position.y, 0 - texture.height, screenHeight + texture.height);

        collider.collider.setPosition(position.x+ collider.offset_x, position.y+collider.offset_y);
    }
}
