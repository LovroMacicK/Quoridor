package si.um.feri.macic_kotnik.Naloga1;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import java.awt.*;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms.
 */

public class LibGDX_V1 extends Game
{
    Texture background;
    Texture boatTexture;
    Texture barrelTexture;
    Texture coinTexture;
    Texture plankTexture;

    SpriteBatch spriteBatch;
    Viewport viewport;

    Sprite boat;

    Array<Sprite> obstacles;
    Array<Sprite> coins;

    float obstaclesSpawnTimer;

    Rectangle boatRectangle;
    Rectangle coinRectangle;
    Rectangle obstacleRectangle;

    int health;
    int score;
    int scoreSecondsPlayed;
    float secondsPlayed;

    float invincibility;
    int invincibilityDisplay;
    Boolean isInvincible;

    BitmapFont healthFont;
    BitmapFont scoreFont;
    BitmapFont scoreSeconds;
    BitmapFont invincibilityCountdown;

    ShapeRenderer healthBar;

    Music backgroundMusic;

    Sound collectCoinSound;
    Sound hitSound;

    ShapeRenderer circle;
    ShapeRenderer invincibilityBackground;


    @Override
    public void create()
    {
        background = new Texture("Background.png");
        invincibilityBackground = new ShapeRenderer();
        boatTexture = new Texture("Boat.png");
        barrelTexture = new Texture("Barrel.png");
        coinTexture = new Texture("Coin.png");
        plankTexture = new Texture("Plank.png");


        spriteBatch = new SpriteBatch();
        viewport = new ExtendViewport(1024, 768);

        boat = new Sprite(boatTexture);
        boat.setSize(128, 128);
        boat.setX(480);

        obstacles = new Array<>();
        coins = new Array<>();

        obstaclesSpawnTimer = 0f;

        boatRectangle = new Rectangle();
        coinRectangle = new Rectangle();
        obstacleRectangle = new Rectangle();
        circle = new ShapeRenderer();

        health = 100;
        score = 0;
        secondsPlayed = 0f;
        scoreSecondsPlayed = 0;

        invincibility = 0f;
        invincibilityDisplay = 3;
        isInvincible = false;

        scoreFont = new BitmapFont();
        healthFont = new BitmapFont();
        scoreSeconds = new BitmapFont();
        invincibilityCountdown = new BitmapFont();

        healthBar = new ShapeRenderer();

        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("background.mp3"));
        backgroundMusic.setLooping(true);
        backgroundMusic.setVolume(0.5f);
        backgroundMusic.play();

        collectCoinSound = Gdx.audio.newSound(Gdx.files.internal("collectgem.mp3"));
        hitSound = Gdx.audio.newSound(Gdx.files.internal("enemy_hit.ogg"));

    }

    @Override
    public void render()
    {
        input();
        logic();
        draw();
        drawHealthBar();
    }

    @Override
    public void resize(int width, int height)
    {
        viewport.update(width, height, true);
    }

    private void input()
    {
        float speed = 500f;
        float deltaTime = Gdx.graphics.getDeltaTime();

        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT) || Gdx.input.isKeyPressed(Input.Keys.D))
        {
            if (boat.getX() < (viewport.getWorldWidth() - boat.getWidth())/2f)
            {
                boat.translateX(speed * deltaTime);
            }
        }

        else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)  || Gdx.input.isKeyPressed(Input.Keys.A))
        {
            if (boat.getX() > 0)
            {
                boat.translateX(-(speed * deltaTime));
            }
        }
    }

    private void logic()
    {
        boatRectangle.set(boat.getX()+9, boat.getY()+5, boat.getWidth()-9, boat.getHeight()-5);
        float speed = 200f;
        float deltaTime = Gdx.graphics.getDeltaTime();

        obstaclesSpawnTimer += deltaTime;
        secondsPlayed += deltaTime;
        if (secondsPlayed >= 1f)
        {
            scoreSecondsPlayed++;
            secondsPlayed = 0f;
        }
        if (isInvincible)
        {
            invincibility += deltaTime;
            if (invincibility >= 1f)
            {
                invincibilityDisplay--;
                invincibility = 0;
            }
            if (invincibilityDisplay <= 0)
            {
                isInvincible = false;
                invincibility = 0f;
                invincibilityDisplay = 3;
            }
        }
        if(obstaclesSpawnTimer > 1)
        {
            int random_obstacle = MathUtils.random(0,2);
            if (random_obstacle == 0) //Plank
            {
                spawn(plankTexture, obstacles);
            }
            else if (random_obstacle == 1) //Barrel
            {
                spawn(barrelTexture, obstacles);
            }
            else if (random_obstacle == 2) //Coin
            {
                spawnCoin(coinTexture, coins);
            }
            obstaclesSpawnTimer = 0f;
        }

        for (Sprite sprite : obstacles)
        {
            sprite.translateY(-(speed * deltaTime));

            obstacleRectangle.set(sprite.getX()+5, sprite.getY(), sprite.getWidth()-6, sprite.getHeight());

            if (obstacleRectangle.overlaps(boatRectangle) && !isInvincible)
            {
                hitSound.play();
                obstacles.removeValue(sprite, true);

                if (health != 0)
                {
                    health -= 25;

                    if(health <= 0)
                    {
                        health = 0;
                        restartGame();
                    }
                }
                isInvincible = true;
            }

            if (sprite.getY() < -sprite.getHeight())
            {
                obstacles.removeValue(sprite, true);
            }
        }

        for (Sprite sprite : coins)
        {
            sprite.translateY(-(speed * deltaTime));

            coinRectangle.set(sprite.getX()+10, sprite.getY()+10, sprite.getWidth()-10, sprite.getHeight()-10);

            if (coinRectangle.overlaps(boatRectangle))
            {
                collectCoinSound.play();
                coins.removeValue(sprite, true);
                score++;
                if (health != 100)
                {
                    health += 5;

                    if(health > 100)
                    {
                        health = 100;
                    }
                }
            }

            if (sprite.getY() < -sprite.getHeight())
            {
                coins.removeValue(sprite, true);
            }
        }
    }

    private void draw()
    {
        ScreenUtils.clear(Color.BLACK);

        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);

        spriteBatch.begin();
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();

        if (isInvincible)
        {
            invincibilityBackground.begin(ShapeRenderer.ShapeType.Filled);
            invincibilityBackground.setColor(Color.BLUE);
            invincibilityBackground.rect(0, 0, worldWidth, worldHeight);
            invincibilityBackground.end();
        }
        else
        {
            spriteBatch.draw(background, 0, 0, worldWidth, worldHeight);
        }

        boat.draw(spriteBatch);

        for (Sprite sprite : obstacles)
        {
            sprite.draw(spriteBatch);
        }
        for (Sprite sprite : coins)
        {
            sprite.draw(spriteBatch);
        }

        scoreFont.getData().setScale(2f);
        scoreFont.draw(spriteBatch, "Score: " + score, 32, 728);

        scoreSeconds.getData().setScale(2f);
        scoreSeconds.draw(spriteBatch, "Seconds played: " + scoreSecondsPlayed, viewport.getWorldWidth()-350, 728-50);

        if (isInvincible)
        {
            invincibilityCountdown.getData().setScale(2f);
            invincibilityCountdown.draw(spriteBatch, "" + invincibilityDisplay, viewport.getWorldWidth() / 2f, viewport.getWorldHeight() / 2f);
        }


        spriteBatch.end();

    }

    private void spawn(Texture texture, Array<Sprite> sprites)
    {
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();

        Sprite sprite = new Sprite(texture);
        sprite.setSize(MathUtils.random(30, 80), MathUtils.random(30, 80));

        sprite.setX(MathUtils.random(0f, (worldWidth - sprite.getWidth())));
        sprite.setY(worldHeight);
        sprites.add(sprite);
    }

    private void spawnCoin(Texture texture, Array<Sprite> sprites)
    {
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();

        Sprite sprite = new Sprite(texture);
        sprite.setSize(128, 128);

        sprite.setX(MathUtils.random(0f, (worldWidth - sprite.getWidth())));
        sprite.setY(worldHeight);
        sprites.add(sprite);
    }


    private void drawHealthBar()
    {
        float width = 200 * (health / 100f);

        viewport.apply();
        healthBar.setProjectionMatrix(viewport.getCamera().combined);

        healthBar.begin(ShapeRenderer.ShapeType.Filled);

        healthBar.setColor(Color.RED);
        healthBar.rect(8, 736, width, 25);


        healthBar.end();

        spriteBatch.begin();

        scoreFont.getData().setScale(2f);
        scoreFont.draw(spriteBatch, "" + health, 8, 761);


        spriteBatch.end();

        circle.begin(ShapeRenderer.ShapeType.Filled);
        circle.setColor(Color.RED);
        circle.circle((viewport.getWorldWidth() - 50), (viewport.getWorldHeight() - 50),50);
        circle.end();
    }

    private void restartGame()
    {
        backgroundMusic.stop();
        backgroundMusic.play();
        health = 100;
        score = 0;
        scoreSecondsPlayed = 0;
        obstaclesSpawnTimer = 0f;

        obstacles.clear();
        coins.clear();

        boat.setX(480);
    }

    @Override
    public void dispose ()
    {
        background.dispose();
        boatTexture.dispose();
        barrelTexture.dispose();
        coinTexture.dispose();
        plankTexture.dispose();

        spriteBatch.dispose();
        healthBar.dispose();

        healthFont.dispose();
        scoreFont.dispose();

        backgroundMusic.dispose();
        collectCoinSound.dispose();
        hitSound.dispose();
    }
}
