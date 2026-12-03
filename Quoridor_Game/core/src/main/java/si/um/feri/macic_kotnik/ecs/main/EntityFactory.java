package si.um.feri.macic_kotnik.ecs.main;

import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.PooledEngine;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.Rectangle;
import si.um.feri.macic_kotnik.ecs.assets.AssetDescriptors;
import si.um.feri.macic_kotnik.ecs.assets.RegionNames;
import si.um.feri.macic_kotnik.ecs.components.*;
import si.um.feri.macic_kotnik.ecs.components.tag.GapComponent;
import si.um.feri.macic_kotnik.ecs.config.GameConfig;

public class EntityFactory
{
    private final PooledEngine engine;
    private final TextureAtlas textureAtlas;
    private final BitmapFont font;

    public EntityFactory(PooledEngine engine, AssetManager assetManager)
    {
        this.engine = engine;

        font = assetManager.get(AssetDescriptors.FONT);
        textureAtlas = assetManager.get(AssetDescriptors.GAME_ATLAS);
    }
    public Entity createBackground()
    {
        TextureComponent texture = engine.createComponent(TextureComponent.class);
        texture.texture = textureAtlas.findRegion(RegionNames.BACKGROUND);

        DimensionComponent dimension = engine.createComponent(DimensionComponent.class);
        dimension.height = GameConfig.HEIGHT * 0.8f;
        dimension.width = GameConfig.WIDTH * 0.7f;

        PositionComponent position = engine.createComponent(PositionComponent.class);
        position.x = GameConfig.WIDTH/2f-dimension.width/2f;
        position.y = GameConfig.HEIGHT/2f-dimension.height/2f;

        ZOrderComponent zOrder = engine.createComponent(ZOrderComponent.class);
        zOrder.order = 0;

        Entity entity = new Entity();
        entity.add(texture);
        entity.add(position);
        entity.add(dimension);
        entity.add(zOrder);
        return entity;
    }

    public Entity createCell(float x, float y)
    {
        TextureComponent texture = engine.createComponent(TextureComponent.class);
        texture.texture = textureAtlas.findRegion(RegionNames.CELL);

        DimensionComponent dimension = engine.createComponent(DimensionComponent.class);
        dimension.height = GameConfig.CELL_HEIGHT;
        dimension.width = GameConfig.CELL_WIDTH;

        PositionComponent position = engine.createComponent(PositionComponent.class);
        position.x = x;
        position.y = y;

        CollisionComponent collider = engine.createComponent(CollisionComponent.class);
        collider.collider = new Rectangle();
        collider.collider.set(position.x, position.y, dimension.width, dimension.height);

        ZOrderComponent zOrder = engine.createComponent(ZOrderComponent.class);
        zOrder.order = 0;

        Entity entity = new Entity();
        entity.add(texture);
        entity.add(position);
        entity.add(collider);
        entity.add(dimension);
        entity.add(zOrder);
        return entity;
    }

    public Entity createCellGap(float x, float y, float width, float height)
    {
        DimensionComponent dimension = engine.createComponent(DimensionComponent.class);
        dimension.height = height;
        dimension.width = width;

        PositionComponent position = engine.createComponent(PositionComponent.class);
        position.x = x;
        position.y = y;

        CollisionComponent collider = engine.createComponent(CollisionComponent.class);
        collider.collider = new Rectangle();
        collider.collider.set(position.x, position.y, dimension.width, dimension.height);

        WallHoldingComponent wall = engine.createComponent(WallHoldingComponent.class);
        wall.wall = new Entity();

        ZOrderComponent zOrder = engine.createComponent(ZOrderComponent.class);
        zOrder.order = 0;

        GapComponent gap = engine.createComponent(GapComponent.class);

        Entity entity = new Entity();
        entity.add(position);
        entity.add(collider);
        entity.add(dimension);
        entity.add(wall);
        entity.add(zOrder);
        entity.add(gap);
        return entity;
    }

    public Entity createWallHorizontal(float x, float y, float width, float height)
    {
        TextureComponent texture = engine.createComponent(TextureComponent.class);
        texture.texture = textureAtlas.findRegion(RegionNames.SLOT);

        DimensionComponent dimension = engine.createComponent(DimensionComponent.class);
        dimension.height = height;
        dimension.width = width;

        PositionComponent position = engine.createComponent(PositionComponent.class);
        position.x = x;
        position.y = y;

        CollisionComponent collider = engine.createComponent(CollisionComponent.class);
        collider.collider = new Rectangle();
        collider.collider.set(position.x, position.y, dimension.width, dimension.height);

        ZOrderComponent zOrder = engine.createComponent(ZOrderComponent.class);
        zOrder.order = 10;

        GapComponent gap = engine.createComponent(GapComponent.class);

        Entity entity = new Entity();
        entity.add(position);
        entity.add(collider);
        entity.add(dimension);
        entity.add(zOrder);
        entity.add(gap);
        return entity;
    }
}
