package si.um.feri.macic_kotnik.Naloga4_2.classes.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import si.um.feri.macic_kotnik.Naloga4_2.classes.managers.HudManager;
import si.um.feri.macic_kotnik.Naloga4_2.classes.managers.SoundManager;
import si.um.feri.macic_kotnik.Naloga4_2.classes.managers.SpawnManager;
import si.um.feri.macic_kotnik.Naloga4_2.classes.objects.Boat;
import si.um.feri.macic_kotnik.Naloga4_2.classes.objects.Collectable;
import si.um.feri.macic_kotnik.Naloga4_2.classes.objects.GameObject;
import si.um.feri.macic_kotnik.Naloga4_2.classes.objects.Obstacle;
import si.um.feri.macic_kotnik.Naloga4_2.debug.DebugCameraController;
import si.um.feri.macic_kotnik.Naloga4_2.debug.DebugCameraInfo;
import si.um.feri.macic_kotnik.Naloga4_2.debug.MemoryInfo;
import si.um.feri.macic_kotnik.Naloga4_2.debug.ViewportUtils;

public class GameScreen implements Disposable
{
    private final int SCREEN_WIDTH = 1024;
    private final int SCREEN_HEIGHT = 768;

    private Viewport viewport;
    private OrthographicCamera camera;
    private SpriteBatch spriteBatch;

    private Sprite background;
    private Boat boat;

    private SpawnManager spawnManager;
    private float spawnTimer;
    private Array<GameObject> gameObjects;

    private SoundManager soundManager;
    private HudManager hudManager;

    private DebugCameraController debugCameraController;
    private DebugCameraInfo debugCameraInfo;
    private MemoryInfo memoryInfo;
    private ViewportUtils viewportUtils;
    private Boolean debug = false;
    public BitmapFont font;
    private ShapeRenderer shapeRenderer;

    public GameScreen()
    {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCREEN_WIDTH, SCREEN_HEIGHT);
        viewport = new FitViewport(SCREEN_WIDTH, SCREEN_HEIGHT, camera);
        camera.position.set(SCREEN_WIDTH/2f, SCREEN_HEIGHT/2f, 0);
        spriteBatch = new SpriteBatch();

        background = new Sprite(new Texture("Background.png"));
        boat = new Boat();
        boat.setUp(new Texture("Boat.png"));

        spawnManager = new SpawnManager();
        spawnTimer = 0f;
        gameObjects = new Array<GameObject>();

        soundManager = new SoundManager("background.mp3", "collectgem.mp3", "enemy_hit.ogg");
        soundManager.playBackgroundMusic();

        hudManager = new HudManager(boat.getHealth(), viewport, spriteBatch);

        debugCameraController = new DebugCameraController();
        debugCameraController.setStartPosition(viewport.getWorldWidth() / 2f, viewport.getWorldHeight() / 2f);
        debugCameraController.applyTo(camera);
        memoryInfo = new MemoryInfo(500);
        font = new BitmapFont();
        shapeRenderer = new ShapeRenderer();

    }

    public void render()
    {
        ScreenUtils.clear(Color.BLACK);
        if (Gdx.input.isKeyJustPressed(Input.Keys.F1)) debug = !debug;

        if (debug) {
            debugCameraController.handleDebugInput(Gdx.graphics.getDeltaTime());
            memoryInfo.update();
        }
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);
        debugCameraController.applyTo(camera);

        spriteBatch.begin();

        spriteBatch.draw(background, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());

        boat.draw(spriteBatch);
        boat.drawParticle(spriteBatch, Gdx.graphics.getDeltaTime());

        for (GameObject object : gameObjects)
        {
            object.draw(spriteBatch);
        }
        spriteBatch.end();

        hudManager.RenderHealthHud(boat.getHealth());
        hudManager.RenderText(boat.getHealth(), boat.getScore());

        if (debug)
        {
            font.getData().setScale(2f);
            spriteBatch.begin();
            {
                // the average number of frames per second
                GlyphLayout layout = new GlyphLayout(font, "FPS:" + Gdx.graphics.getFramesPerSecond());
                font.setColor(Color.YELLOW);
                font.draw(spriteBatch, layout, Gdx.graphics.getWidth() - layout.width, Gdx.graphics.getHeight() - 50);

                // number of rendering calls, ever; will not be reset unless set manually
                font.setColor(Color.YELLOW);
                font.draw(spriteBatch, "RC:" + spriteBatch.totalRenderCalls, Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() - 20);

                memoryInfo.render(spriteBatch, font);
            }
            spriteBatch.end();

            spriteBatch.totalRenderCalls = 0;
            ViewportUtils.drawGrid(viewport, shapeRenderer, 50);

            // print rectangles
            shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);
            // https://libgdx.badlogicgames.com/ci/nightlies/docs/api/com/badlogic/gdx/graphics/glutils/ShapeRenderer.html
            shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
            {
                shapeRenderer.setColor(1, 1, 0, 1);
                for (GameObject objects : gameObjects) {
                    shapeRenderer.rect(objects.getCollider().getX(), objects.getCollider().getY(), objects.getCollider().getWidth(), objects.getCollider().getHeight());
                }
                shapeRenderer.rect(boat.getCollider().getX(), boat.getCollider().getY(), boat.getCollider().getWidth(), boat.getCollider().getHeight());
            }
            shapeRenderer.end();
        }
    }

    public void update(float deltaTime)
    {
        if(boat.getIsAlive())
        {
            spawnTimer += deltaTime;
            boat.update(deltaTime);
            if (spawnTimer > 1)
            {
                gameObjects.add(spawnManager.spawn(viewport.getWorldWidth(), viewport.getWorldHeight()));
                spawnTimer = 0f;
            }
            for (GameObject object : gameObjects)
            {
                object.update(deltaTime);
                if (boat.CheckCollision(object))
                {
                    if (object instanceof Collectable)
                    {
                        boat.heal(((Collectable) object).getHealingAmount());
                        boat.addScore(1);
                        soundManager.playCoinCollectSound();
                    }
                    else if (object instanceof Obstacle)
                    {
                        boat.takeHit(((Obstacle) object).getDamageAmount());
                        soundManager.playHitSound();
                        boat.woodHit(object);
                    }
                }
                if (object.getY() < -object.getHeight() || boat.CheckCollision(object))
                {
                    spawnManager.free(object);
                    gameObjects.removeValue(object, true);
                }
            }
        }
        else
        {
            restartGame();
        }
    }

    public void resize(int width, int height)
    {
        viewport.update(width, height, true);
    }

    public void restartGame()
    {
        spawnTimer = 0f;

        for (GameObject object : gameObjects)
        {
            spawnManager.free(object);
        }
        gameObjects.clear();

        soundManager.restart();
        boat.restart();
    }

    public void dispose()
    {
        soundManager.dispose();
        hudManager.dispose();
        spriteBatch.dispose();
    }
}
