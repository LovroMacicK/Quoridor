package si.um.feri.macic_kotnik.ecs.assets;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.assets.loaders.ParticleEffectLoader;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;

public final class AssetDescriptors
{

    public static final AssetDescriptor<TextureAtlas> GAME_ATLAS = new AssetDescriptor<>(AssetPaths.GAME_ATLAS, TextureAtlas.class);

    public static final AssetDescriptor<ParticleEffect> WOOD_PLACE_PARTICLE = new AssetDescriptor<>(AssetPaths.WOOD_PLACE_PARTICLE, ParticleEffect.class, createParticleParameters());
    private static ParticleEffectLoader.ParticleEffectParameter createParticleParameters()
    {
        ParticleEffectLoader.ParticleEffectParameter params = new ParticleEffectLoader.ParticleEffectParameter();
        params.atlasFile = AssetPaths.GAME_ATLAS;
        return params;
    }
    public static final AssetDescriptor<BitmapFont> FONT = new AssetDescriptor<>(AssetPaths.FONT, BitmapFont.class);

    public static final AssetDescriptor<Music> BACKGROUND_MUSIC = new AssetDescriptor<>(AssetPaths.BACKGROUND_MUSIC, Music.class);

    public static final AssetDescriptor<Sound> CLICK = new AssetDescriptor<>(AssetPaths.CLICK, Sound.class);

    public static final AssetDescriptor<Sound> FIGURE_DRAG = new AssetDescriptor<>(AssetPaths.FIGURE_DRAG, Sound.class);

    public static final AssetDescriptor<Sound> LOSE = new AssetDescriptor<>(AssetPaths.LOSE, Sound.class);

    public static final AssetDescriptor<Sound> PLACE_WALL = new AssetDescriptor<>(AssetPaths.PLACE_WALL, Sound.class);

    public static final AssetDescriptor<Sound> VICTORY = new AssetDescriptor<>(AssetPaths.VICTORY, Sound.class);

    public static final AssetDescriptor<Sound> WOOD_1 = new AssetDescriptor<>(AssetPaths.WOOD_1, Sound.class);

    public static final AssetDescriptor<Sound> WOOD_2 = new AssetDescriptor<>(AssetPaths.WOOD_2, Sound.class);

    public static final AssetDescriptor<Sound> WOOD_3 = new AssetDescriptor<>(AssetPaths.WOOD_3, Sound.class);

    public static final AssetDescriptor<Sound> WOOD_4 = new AssetDescriptor<>(AssetPaths.WOOD_4, Sound.class);

    private AssetDescriptors()
    {
    }
}
