package si.um.feri.macic_kotnik.Naloga5.ecs.components;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.ParticleEffectPool;
import com.badlogic.gdx.utils.Pool;
import si.um.feri.macic_kotnik.Naloga5.ecs.enums.ParticlePositionEnum.ParticlePosition;

public class ParticleEffectComponent implements Component, Pool.Poolable
{
    public ParticleEffectPool.PooledEffect particleEffect;
    public ParticlePosition particlePositionEnum;

    @Override
    public void reset()
    {
        if (particleEffect != null)
        {
            particleEffect.free();
            particleEffect = null;
        }

        particlePositionEnum = ParticlePosition.UNDEFINED;
    }
}
