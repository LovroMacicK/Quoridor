package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.audio.Sound;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.PendingDamageComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.PendingSoundEffectComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.SoundEffectComponent;

public class SoundEffectSystem extends EntitySystem
{
    ImmutableArray<Entity> soundEffectEntities;

    public SoundEffectSystem ()
    {
        super(4);
    }

    @Override
    public void update(float deltaTime)
    {
        for (Entity entity : soundEffectEntities)
        {
            if (entity.getComponent(PendingSoundEffectComponent.class).soundsToPlay.size != 0)
            {
                for (Sound sound : entity.getComponent(PendingSoundEffectComponent.class).soundsToPlay)
                {
                    sound.play();
                }
                entity.getComponent(PendingSoundEffectComponent.class).soundsToPlay.clear();
            }
        }
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        soundEffectEntities = engine.getEntitiesFor(Family.all(
                PendingSoundEffectComponent.class
        ).get());
    }
}
