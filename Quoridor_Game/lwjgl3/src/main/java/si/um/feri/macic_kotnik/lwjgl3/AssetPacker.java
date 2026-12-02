package si.um.feri.macic_kotnik.lwjgl3;

import com.badlogic.gdx.tools.texturepacker.TexturePacker;

public class AssetPacker
{
    public static void main(String[] args)
    {
        TexturePacker.Settings settings = new TexturePacker.Settings();

        settings.maxWidth = 2048;
        settings.maxHeight = 2048;
        settings.pot = true;
        settings.paddingX = 2;
        settings.paddingY = 2;

        TexturePacker.process(
                settings,
                "lwjgl3/assets-raw",
                "assets",
                "game-assets"
        );

    }
}