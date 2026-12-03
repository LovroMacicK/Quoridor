package si.um.feri.macic_kotnik.ecs.config;

import com.badlogic.ashley.core.ComponentMapper;
import si.um.feri.macic_kotnik.ecs.components.*;
import si.um.feri.macic_kotnik.ecs.components.tag.CellComponent;

public final class Mappers
{
    // Tags
    public static final ComponentMapper<CellComponent> CELL_TAG = ComponentMapper.getFor(CellComponent.class);

    public static final ComponentMapper<DimensionComponent> DIMENSION = ComponentMapper.getFor(DimensionComponent.class);
    public static final ComponentMapper<CollisionComponent> COLLISION = ComponentMapper.getFor(CollisionComponent.class);
    public static final ComponentMapper<PositionComponent> POSITION = ComponentMapper.getFor(PositionComponent.class);
    public static final ComponentMapper<TextureComponent> TEXTURE = ComponentMapper.getFor(TextureComponent.class);
    public static final ComponentMapper<WallHoldingComponent> WALL_HOLDING = ComponentMapper.getFor(WallHoldingComponent.class);
    public static final ComponentMapper<ZOrderComponent> Z_ORDER = ComponentMapper.getFor(ZOrderComponent.class);


    private Mappers()
    {
    }
}
