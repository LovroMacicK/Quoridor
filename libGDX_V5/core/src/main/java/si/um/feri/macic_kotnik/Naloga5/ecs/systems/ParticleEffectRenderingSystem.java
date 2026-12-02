package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ParticleEffectComponent;

public class ParticleEffectRenderingSystem extends EntitySystem
{
    ImmutableArray<Entity> particleEffects;
    SpriteBatch batch;

    public ParticleEffectRenderingSystem(SpriteBatch batch)
    {
        super(20);
        this.batch = batch;
    }

    @Override
    public void update(float deltaTime)
    {
        Array<Entity> toRemove = new Array<>();
        batch.begin();
        for (Entity particleEffect : particleEffects)
        {
            particleEffect.getComponent(ParticleEffectComponent.class).particleEffect.draw(batch, deltaTime);
            if (particleEffect.getComponent(ParticleEffectComponent.class).particleEffect.isComplete())
            {
                toRemove.add(particleEffect);
            }
        }
        batch.end();

        for (Entity particleEffect : toRemove)
        {
            getEngine().removeEntity(particleEffect);
        }
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        particleEffects = engine.getEntitiesFor(Family.all(
                ParticleEffectComponent.class
        ).get());
    }
}
