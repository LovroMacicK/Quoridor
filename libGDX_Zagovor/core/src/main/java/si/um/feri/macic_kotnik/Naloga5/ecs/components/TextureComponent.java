package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Pool;

public class TextureComponent implements Component, Pool.Poolable
{
    public TextureRegion texture;
    public float width;
    public float height;

    @Override
    public void reset()
    {
        texture = null;
        width = 0;
        height = 0;
    }
}
