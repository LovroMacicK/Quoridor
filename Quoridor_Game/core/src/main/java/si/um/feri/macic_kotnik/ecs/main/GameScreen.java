package si.um.feri.macic_kotnik.ecs.main;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.core.PooledEngine;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import si.um.feri.macic_kotnik.ecs.assets.AssetDescriptors;
import si.um.feri.macic_kotnik.ecs.components.CollisionComponent;
import si.um.feri.macic_kotnik.ecs.config.GameConfig;
import si.um.feri.macic_kotnik.ecs.systems.CellClickDetectionSystem;
import si.um.feri.macic_kotnik.ecs.systems.GridSystem;
import si.um.feri.macic_kotnik.ecs.systems.RenderingSystem;

public class GameScreen implements Screen
{
    private PooledEngine engine;
    private SpriteBatch batch;
    private Viewport viewport;
    private AssetManager assetManager;

    private EntityFactory factory;

    private ShapeRenderer debug;

    public GameScreen()
    {
        engine = new PooledEngine();
        batch = new SpriteBatch();
        viewport = new FitViewport(GameConfig.WIDTH, GameConfig.HEIGHT);

        assetManager = new AssetManager();

        // TextureAtlas
        assetManager.load(AssetDescriptors.GAME_ATLAS);

        // Font
        assetManager.load(AssetDescriptors.FONT);

        // Glasba
        assetManager.load(AssetDescriptors.BACKGROUND_MUSIC);

        // Zvočni efekti
        assetManager.load(AssetDescriptors.CLICK);
        assetManager.load(AssetDescriptors.FIGURE_DRAG);
        assetManager.load(AssetDescriptors.LOSE);
        assetManager.load(AssetDescriptors.PLACE_WALL);
        assetManager.load(AssetDescriptors.VICTORY);
        assetManager.load(AssetDescriptors.WOOD_1);
        assetManager.load(AssetDescriptors.WOOD_2);
        assetManager.load(AssetDescriptors.WOOD_3);
        assetManager.load(AssetDescriptors.WOOD_4);

        // Particle efekti
        assetManager.load(AssetDescriptors.WOOD_PLACE_PARTICLE);

        assetManager.finishLoading();

        factory = new EntityFactory(engine, assetManager);

        debug = new ShapeRenderer();

        engine.addSystem(new RenderingSystem(batch));
        engine.addSystem(new GridSystem(engine,GameConfig.WIDTH/4.5f, GameConfig.HEIGHT/9f, factory));
        engine.addSystem(new CellClickDetectionSystem(viewport, factory, engine));
    }

    @Override
    public void show()
    {

    }

    @Override
    public void render(float delta)
    {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        engine.update(delta);

        debug.setProjectionMatrix(viewport.getCamera().combined);
        // https://libgdx.badlogicgames.com/ci/nightlies/docs/api/com/badlogic/gdx/graphics/glutils/ShapeRenderer.html
        debug.begin(ShapeRenderer.ShapeType.Line);
        {
            debug.setColor(Color.BLACK);
            for (Entity entity : engine.getEntitiesFor(Family.all(CollisionComponent.class).get()))
            {
                if (entity.getComponent(CollisionComponent.class) != null)
                {
                    CollisionComponent collider = entity.getComponent(CollisionComponent.class);
                    debug.rect(collider.collider.x, collider.collider.y, collider.collider.width, collider.collider.height);
                }
            }
        }
        debug.end();

    }

    @Override
    public void resize(int width, int height)
    {
        viewport.update(width, height, true);
    }

    @Override
    public void pause()
    {

    }

    @Override
    public void resume()
    {

    }

    @Override
    public void hide()
    {

    }

    @Override
    public void dispose()
    {
        engine.removeAllEntities();
        batch.dispose();
        assetManager.dispose();
    }
}
