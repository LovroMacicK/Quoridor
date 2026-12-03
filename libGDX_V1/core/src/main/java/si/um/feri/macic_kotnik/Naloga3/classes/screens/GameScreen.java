package si.um.feri.macic_kotnik.Naloga3.classes.screens;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.Pool;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import si.um.feri.macic_kotnik.Naloga3.classes.managers.HudManager;
import si.um.feri.macic_kotnik.Naloga3.classes.managers.SoundManager;
import si.um.feri.macic_kotnik.Naloga3.classes.managers.SpawnManager;
import si.um.feri.macic_kotnik.Naloga3.classes.objects.Boat;
import si.um.feri.macic_kotnik.Naloga3.classes.objects.Collectable;
import si.um.feri.macic_kotnik.Naloga3.classes.objects.GameObject;
import si.um.feri.macic_kotnik.Naloga3.classes.objects.Obstacle;

public class GameScreen implements Disposable
{
    private final int SCREEN_WIDTH = 1024;
    private final int SCREEN_HEIGHT = 768;

    private Viewport viewport;
    private SpriteBatch spriteBatch;

    private Sprite background;
    private Boat boat;

    private SpawnManager spawnManager;
    private float spawnTimer;
    private Array<GameObject> gameObjects;

    private SoundManager soundManager;
    private HudManager hudManager;

    public GameScreen()
    {
        viewport = new ExtendViewport(SCREEN_WIDTH, SCREEN_HEIGHT);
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

    }

    public void render()
    {
        ScreenUtils.clear(Color.BLACK);
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);

        spriteBatch.begin();

        spriteBatch.draw(background, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());

        boat.draw(spriteBatch);

        for (GameObject object : gameObjects)
        {
            object.draw(spriteBatch);
        }
        spriteBatch.end();
        hudManager.RenderHealthHud(boat.getHealth());
        hudManager.RenderText(boat.getHealth(), boat.getScore());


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
