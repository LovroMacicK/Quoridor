package si.um.feri.macic_kotnik.Naloga4_2.classes.managers;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.Viewport;

public class HudManager implements Disposable
{
    private float width;
    private float height;

    private Viewport viewport;
    private SpriteBatch spriteBatch;

    private BitmapFont scoreFont;
    private BitmapFont healthFont;
    private ShapeRenderer healthBar;

    public HudManager(int health, Viewport viewport, SpriteBatch spriteBatch)
    {
        this.viewport = viewport;
        this.spriteBatch = spriteBatch;

        scoreFont = new BitmapFont();
        healthFont = new BitmapFont();
        healthBar = new ShapeRenderer();
    }

    public void RenderHealthHud(int health)
    {
        float width = 200 * (health / 100f);

        viewport.apply();
        healthBar.setProjectionMatrix(viewport.getCamera().combined);

        healthBar.begin(ShapeRenderer.ShapeType.Filled);

        healthBar.setColor(Color.RED);
        healthBar.rect(8, 736, width, 25);

        healthBar.end();
    }

    public void RenderText(int health, int score)
    {
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);

        spriteBatch.begin();
        healthFont.getData().setScale(2f);
        healthFont.draw(spriteBatch, "" + health, 8, 761);

        scoreFont.getData().setScale(2f);
        scoreFont.draw(spriteBatch, "Score: " + score, 8, 728);
        spriteBatch.end();
    }

    public void dispose()
    {
        scoreFont.dispose();
        healthFont.dispose();
        healthBar.dispose();
    }
}
