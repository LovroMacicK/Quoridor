package si.um.feri.macic_kotnik.Naloga5.main;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.Family;
import com.badlogic.ashley.core.PooledEngine;
import com.badlogic.gdx.*;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.loaders.ParticleEffectLoader;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import si.um.feri.macic_kotnik.Naloga5.assets.AssetDescriptors;
import si.um.feri.macic_kotnik.Naloga5.assets.AssetPaths;
import si.um.feri.macic_kotnik.Naloga5.ecs.debug.DebugCameraController;
import si.um.feri.macic_kotnik.Naloga5.ecs.EntityFactory;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.CollisionComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.debug.DebugCameraInfo;
import si.um.feri.macic_kotnik.Naloga5.ecs.debug.MemoryInfo;
import si.um.feri.macic_kotnik.Naloga5.ecs.debug.ViewportUtils;
import si.um.feri.macic_kotnik.Naloga5.ecs.systems.*;

public class GameScreen implements Screen
{

    private PooledEngine engine;
    private SpriteBatch batch;
    private FitViewport viewport;
    private EntityFactory entityFactory;
    private OrthographicCamera camera;
    private AssetManager assetManager;
    private BitmapFont font;

    //Debug
    private DebugCameraController debugCameraController;
    private DebugCameraInfo debugCameraInfo;
    private MemoryInfo memoryInfo;
    private ViewportUtils viewportUtils;
    private Boolean debug = false;
    public BitmapFont debugFont;
    private ShapeRenderer shapeRenderer;

    public GameScreen()
    {
        batch = new SpriteBatch();
        engine = new PooledEngine();
        font = new BitmapFont();
        assetManager = new AssetManager();

        assetManager.load(AssetDescriptors.GAME_ATLAS);
        assetManager.load(AssetDescriptors.ENEMY_HIT);
        assetManager.load(AssetDescriptors.COLLECT_GEM);
        assetManager.load(AssetDescriptors.BACKGROUND_MUSIC);

        ParticleEffectLoader.ParticleEffectParameter params = new ParticleEffectLoader.ParticleEffectParameter();

        params.atlasFile = AssetPaths.GAME_ATLAS;

        assetManager.load(
                AssetPaths.SHIP_WAKE,
                ParticleEffect.class,
                params
        );

        assetManager.load(
                AssetPaths.WOOD_IMPACT,
                ParticleEffect.class,
                params
        );

        assetManager.finishLoading();

        entityFactory = new EntityFactory(engine, assetManager, font);
        viewport = new FitViewport(1024, 768);
        camera = new OrthographicCamera();
        GameManagingSystem gameManagingSystem = new GameManagingSystem(engine, viewport, entityFactory, batch);
        viewport.apply();
        gameManagingSystem.start();
        engine.addSystem(gameManagingSystem);

        //Debug
        debugCameraController = new DebugCameraController();
        debugCameraController.setStartPosition(viewport.getWorldWidth() / 2f, viewport.getWorldHeight() / 2f);
        debugCameraController.applyTo(camera);
        memoryInfo = new MemoryInfo(500);
        debugFont = new BitmapFont();
        shapeRenderer = new ShapeRenderer();

    }

    /**
     * Called when this screen becomes the current screen for a {@link ApplicationAdapter}.
     */
    @Override
    public void show()
    {

    }

    @Override
    public void render(float delta)
    {
        ScreenUtils.clear(Color.BLACK);
        if (Gdx.input.isKeyJustPressed(Input.Keys.F1)) debug = !debug;

        if (debug)
        {
            debugCameraController.handleDebugInput(Gdx.graphics.getDeltaTime());
            memoryInfo.update();
        }

        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        debugCameraController.applyTo((OrthographicCamera) viewport.getCamera());

        engine.update(delta);
        if (debug)
        {
            debugFont.getData().setScale(2f);
            batch.begin();
            {
                // the average number of frames per second
                GlyphLayout layout = new GlyphLayout(debugFont, "FPS:" + Gdx.graphics.getFramesPerSecond());
                debugFont.setColor(Color.YELLOW);
                debugFont.draw(batch, layout, Gdx.graphics.getWidth() - layout.width, Gdx.graphics.getHeight() - 50);

                // number of rendering calls, ever; will not be reset unless set manually
                debugFont.setColor(Color.YELLOW);
                debugFont.draw(batch, "RC:" + batch.totalRenderCalls, Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() - 20);

                memoryInfo.render(batch, debugFont);
            }
            batch.end();

            batch.totalRenderCalls = 0;
            ViewportUtils.drawGrid(viewport, shapeRenderer, 50);

            // print rectangles
            shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);
            // https://libgdx.badlogicgames.com/ci/nightlies/docs/api/com/badlogic/gdx/graphics/glutils/ShapeRenderer.html
            shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
            {
                shapeRenderer.setColor(1, 1, 1, 1);
                for (Entity entity : engine.getEntitiesFor(Family.all(CollisionComponent.class).get()))
                {
                    if (entity.getComponent(CollisionComponent.class) != null)
                    {
                        CollisionComponent collider = entity.getComponent(CollisionComponent.class);
                        shapeRenderer.rect(collider.collider.x + collider.offset_x, collider.collider.y + collider.offset_y, collider.collider.width + collider.offset_width, collider.collider.height + collider.offset_height);
                    }
                }
            }
            shapeRenderer.end();
        }
    }

    /**
     * @param width
     * @param height
     * @see ApplicationListener#resize(int, int)
     */
    @Override
    public void resize(int width, int height)
    {
        viewport.update(width, height, true);
    }

    /**
     * @see ApplicationListener#pause()
     */
    @Override
    public void pause()
    {

    }

    /**
     * @see ApplicationListener#resume()
     */
    @Override
    public void resume()
    {

    }

    /**
     * Called when this screen is no longer the current screen for a {@link ApplicationAdapter}.
     */
    @Override
    public void hide()
    {

    }

    /**
     * Called when this screen should release all resources.
     */
    @Override
    public void dispose()
    {
        engine.removeAllEntities();

        batch.dispose();
        shapeRenderer.dispose();
        font.dispose();

        assetManager.dispose();
    }
}
