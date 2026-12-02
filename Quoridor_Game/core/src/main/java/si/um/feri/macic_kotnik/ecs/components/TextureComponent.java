package si.um.feri.macic_kotnik.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Pool;

public class TextureComponent implements Component, Pool.Poolable
{
    public TextureRegion texture;

    @Override
    public void reset()
    {
        texture = null;
    }
}
