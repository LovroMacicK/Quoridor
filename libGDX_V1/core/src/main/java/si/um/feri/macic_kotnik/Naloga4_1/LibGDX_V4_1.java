package si.um.feri.macic_kotnik.Naloga4_1;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.ApplicationAdapter;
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
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms.
 */

public class LibGDX_V4_1 extends ApplicationAdapter
{
    Texture background;
    Texture boatTexture;
    Texture barrelTexture;
    Texture coinTexture;
    Texture plankTexture;

    SpriteBatch spriteBatch;
    Viewport fitViewport;

    Sprite boat;

    Array<Sprite> obstacles;
    Array<Sprite> coins;

    float obstaclesSpawnTimer;

    Rectangle boatRectangle;
    Rectangle coinRectangle;
    Rectangle obstacleRectangle;

    int health;
    int score;

    BitmapFont healthFont;
    BitmapFont scoreFont;

    ShapeRenderer healthBar;

    Music backgroundMusic;

    Sound collectCoinSound;
    Sound hitSound;


    @Override
    public void create()
    {
        background = new Texture("Background.png");
        boatTexture = new Texture("Boat.png");
        barrelTexture = new Texture("Barrel.png");
        coinTexture = new Texture("Coin.png");
        plankTexture = new Texture("Plank.png");


        spriteBatch = new SpriteBatch();
        fitViewport = new FitViewport(128, 96);

        boat = new Sprite(boatTexture);
        boat.setSize(16, 16);
        boat.setX(56);

        obstacles = new Array<>();
        coins = new Array<>();

        obstaclesSpawnTimer = 0f;

        boatRectangle = new Rectangle();
        coinRectangle = new Rectangle();
        obstacleRectangle = new Rectangle();

        health = 100;
        score = 0;

        scoreFont = new BitmapFont();
        healthFont = new BitmapFont();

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
        fitViewport.update(width, height, true);
    }

    private void input()
    {
        float speed = 62.5f;
        float deltaTime = Gdx.graphics.getDeltaTime();

        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT) || Gdx.input.isKeyPressed(Input.Keys.D))
        {
            boat.translateX(speed * deltaTime);
        }

        else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)  || Gdx.input.isKeyPressed(Input.Keys.A))
        {
            boat.translateX(-(speed * deltaTime));
        }
        boat.setX(MathUtils.clamp(boat.getX(),-2f, (fitViewport.getWorldWidth() - boat.getWidth()+2f)));
    }

    private void logic()
    {
        boatRectangle.set(boat.getX()+1.265625f, boat.getY()+0.625f, boat.getWidth()-1.265625f, boat.getHeight()-0.625f);
        float speed = 25f;
        float deltaTime = Gdx.graphics.getDeltaTime();

        obstaclesSpawnTimer += deltaTime;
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
                spawn(coinTexture, coins);
            }
            obstaclesSpawnTimer = 0f;
        }

        for (Sprite sprite : obstacles)
        {
            sprite.translateY(-(speed * deltaTime));

            obstacleRectangle.set(sprite.getX()+0.625f, sprite.getY(), sprite.getWidth()-0.75f, sprite.getHeight());

            if (obstacleRectangle.overlaps(boatRectangle))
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
            }

            if (sprite.getY() < -sprite.getHeight())
            {
                obstacles.removeValue(sprite, true);
            }
        }

        for (Sprite sprite : coins)
        {
            sprite.translateY(-(speed * deltaTime));

            coinRectangle.set(sprite.getX()+1.25f, sprite.getY()+1.25f, sprite.getWidth()-1.25f, sprite.getHeight()-1.25f);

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

        fitViewport.apply();
        spriteBatch.setProjectionMatrix(fitViewport.getCamera().combined);

        spriteBatch.begin();
        float worldWidth = fitViewport.getWorldWidth();
        float worldHeight = fitViewport.getWorldHeight();

        spriteBatch.draw(background, 0, 0, worldWidth, worldHeight);

        boat.draw(spriteBatch);

        for (Sprite sprite : obstacles)
        {
            sprite.draw(spriteBatch);
        }
        for (Sprite sprite : coins)
        {
            sprite.draw(spriteBatch);
        }

        scoreFont.getData().setScale(0.3f);
        scoreFont.draw(spriteBatch, "Score: " + score, 4, 91);

        spriteBatch.end();

    }

    private void spawn(Texture texture, Array<Sprite> sprites)
    {
        float worldWidth = fitViewport.getWorldWidth();
        float worldHeight = fitViewport.getWorldHeight();

        Sprite sprite = new Sprite(texture);
        sprite.setSize(16, 16);

        sprite.setX(MathUtils.random(0f, (worldWidth - sprite.getWidth())));
        sprite.setY(worldHeight);
        sprites.add(sprite);
    }

    private void drawHealthBar()
    {
        float width = 25 * (health / 100f);

        fitViewport.apply();
        healthBar.setProjectionMatrix(fitViewport.getCamera().combined);

        healthBar.begin(ShapeRenderer.ShapeType.Filled);

        healthBar.setColor(Color.RED);
        healthBar.rect(1, 92, width, 3.5f);

        healthBar.end();

        spriteBatch.begin();

        scoreFont.getData().setScale(0.3f);
        scoreFont.draw(spriteBatch, "" + health, 1, 95.125f);

        spriteBatch.end();
    }

    private void restartGame()
    {
        backgroundMusic.stop();
        backgroundMusic.play();
        health = 100;
        score = 0;
        obstaclesSpawnTimer = 0f;

        obstacles.clear();
        coins.clear();

        boat.setX(56);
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
