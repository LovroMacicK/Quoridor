package si.um.feri.macic_kotnik.ecs.config;

// Game variables
public class GameConfig
{
    // Engine Systems priority scale
    public static float HIGHEST_PRIORITY = 0;
    public static float ULTRA_HIGH_PRIORITY = 1;
    public static float HIGH_PRIORITY = 2;
    public static float HIGH_MEDIUM_PRIORITY = 3;
    public static float MEDIUM_PRIORITY = 4;
    public static float MEDIUM_LOW_PRIORITY = 5;
    public static float LOW_PRIORITY = 6;
    public static float ULTRA_LOW_PRIORITY = 7;
    public static float LOWEST_PRIORITY = 8;

    public static float WIDTH = 1024;
    public static float HEIGHT = 768;

    public static float CELL_HEIGHT = 48;
    public static float CELL_WIDTH = 48;

    public static float CELL_GAP = 12;
    public static float CELL_GAP_WIDTH = 2*CELL_WIDTH;
    public static float CELL_GAP_HEIGHT = 16;

    public static int CELL_COUNT_X = 9;
    public static int CELL_COUNT_Y = 9;


    private GameConfig() {
    }
}
