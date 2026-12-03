package si.um.feri.macic_kotnik.Naloga5.ecs.components.ui;

import com.badlogic.ashley.core.Component;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import si.um.feri.macic_kotnik.Naloga5.ecs.enums.DataValueEnum.DataValue;

public class TextComponent implements Component {
    public BitmapFont text;
    public String valueBefore;
    public String valueAfter;
    public DataValue dataValue;
}
