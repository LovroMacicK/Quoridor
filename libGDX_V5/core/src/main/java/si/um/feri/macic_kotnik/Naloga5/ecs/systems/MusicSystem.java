package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.Gdx;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.MusicComponent;

public class MusicSystem extends EntitySystem
{
    ImmutableArray<Entity> musicEntities;

    @Override
    public void update(float deltaTime)
    {
        for (Entity music : musicEntities)
        {
            if (music.getComponent(MusicComponent.class).music.isLooping() && !music.getComponent(MusicComponent.class).music.isPlaying())
            {
                music.getComponent(MusicComponent.class).music.play();
            }
        }
    }

    public void restart()
    {
        for (Entity music : musicEntities)
        {
            music.getComponent(MusicComponent.class).music.stop();
            music.getComponent(MusicComponent.class).music.play();
        }
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        musicEntities = engine.getEntitiesFor(Family.all(
                MusicComponent.class
        ).get());
    }
}
