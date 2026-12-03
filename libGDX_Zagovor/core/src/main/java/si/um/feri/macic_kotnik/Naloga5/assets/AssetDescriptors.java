package si.um.feri.macic_kotnik.Naloga5.assets;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import si.um.feri.macic_kotnik.Naloga5.assets.AssetPaths;

public class AssetDescriptors
{
    public static final AssetDescriptor<TextureAtlas> GAME_ATLAS =
            new AssetDescriptor<>(
                    AssetPaths.GAME_ATLAS,
                    TextureAtlas.class
            );

    public static final AssetDescriptor<Sound> ENEMY_HIT =
            new AssetDescriptor<>(
                    AssetPaths.ENEMY_HIT,
                    Sound.class
            );

    public static final AssetDescriptor<Sound> COLLECT_GEM =
            new AssetDescriptor<>(
                    AssetPaths.COLLECT_GEM,
                    Sound.class
            );

    public static final AssetDescriptor<Music> BACKGROUND_MUSIC =
            new AssetDescriptor<>(
                    AssetPaths.BACKGROUND_MUSIC,
                    Music.class
            );

    public static final AssetDescriptor<ParticleEffect> SHIP_WAKE =
            new AssetDescriptor<>(AssetPaths.SHIP_WAKE, ParticleEffect.class);

    public static final AssetDescriptor<ParticleEffect> WOOD_IMPACT =
            new AssetDescriptor<>(AssetPaths.WOOD_IMPACT, ParticleEffect.class);
}