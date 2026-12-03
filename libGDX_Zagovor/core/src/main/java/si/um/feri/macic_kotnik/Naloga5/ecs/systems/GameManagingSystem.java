package si.um.feri.macic_kotnik.Naloga5.ecs.systems;

import com.badlogic.ashley.core.*;
import com.badlogic.ashley.utils.ImmutableArray;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;
import si.um.feri.macic_kotnik.Naloga5.assets.AssetDescriptors;
import si.um.feri.macic_kotnik.Naloga5.ecs.EntityFactory;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.HealthComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.PlayerComponent;

public class GameManagingSystem extends EntitySystem
{
    ImmutableArray<Entity> players;
    PooledEngine engine;
    Viewport viewport;
    EntityFactory entityFactory;
    SpriteBatch batch;


    public GameManagingSystem(PooledEngine engine, Viewport viewport, EntityFactory entityFactory, SpriteBatch batch)
    {
        this.engine = engine;
        this.viewport = viewport;
        this.entityFactory = entityFactory;
        this.batch = batch;
    }

    @Override
    public void update(float deltaTime)
    {
        for (Entity player : players)
        {
            if (!player.getComponent(HealthComponent.class).isAlive)
            {
                restart();
                player.getComponent(HealthComponent.class).isAlive = true;
            }
        }
    }

    public void start()
    {
        systems();
        entities();
    }

    public void systems()
    {
        engine.addSystem(new InputSystem());
        engine.addSystem(new SpawnSystem(entityFactory, viewport.getWorldHeight(), viewport.getWorldWidth()));
        engine.addSystem(new MovementSystem(viewport.getWorldWidth(), viewport.getWorldHeight()));
        engine.addSystem(new CollisionSystem(entityFactory));
        engine.addSystem(new DamageSystem());
        engine.addSystem(new HealingSystem());
        engine.addSystem(new MusicSystem());
        engine.addSystem(new SoundEffectSystem());
        engine.addSystem(new HealthBarRenderingSystem(viewport));
        engine.addSystem(new TextRenderingSystem(viewport, batch));
        engine.addSystem(new TextValueSystem());
        engine.addSystem(new DespawnSystem());
        engine.addSystem(new ParticleEffectPositionSystem());
        engine.addSystem(new ParticleEffectRenderingSystem(batch));
        engine.addSystem(new RenderingSystem(batch));
    }

    public void entities()
    {
        engine.addEntity(entityFactory.createBoat());
        engine.addEntity(entityFactory.createBackground(viewport.getWorldWidth(), viewport.getWorldHeight()));
        engine.addEntity(entityFactory.healthBar());
        engine.addEntity(entityFactory.healthFont());
        engine.addEntity(entityFactory.scoreFont());
    }

    public void restart()
    {
        engine.removeAllEntities();
        engine.getSystem(MusicSystem.class).restart();
        entities();
    }

    @Override
    public void addedToEngine(Engine engine)
    {
        players = engine.getEntitiesFor(Family.all(
                PlayerComponent.class
        ).get());
    }
}
