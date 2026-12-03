package si.um.feri.macic_kotnik.Naloga5.ecs;

import com.badlogic.ashley.core.Engine;
import com.badlogic.ashley.core.Entity;
import com.badlogic.ashley.core.EntitySystem;
import com.badlogic.ashley.core.PooledEngine;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.ParticleEffectPool;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import si.um.feri.macic_kotnik.Naloga5.assets.AssetDescriptors;
import si.um.feri.macic_kotnik.Naloga5.assets.RegionNames;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.*;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.tags.*;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ui.ScoreComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ui.ShapeComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.components.ui.TextComponent;
import si.um.feri.macic_kotnik.Naloga5.ecs.enums.DataValueEnum;
import si.um.feri.macic_kotnik.Naloga5.ecs.enums.ParticlePositionEnum;
import si.um.feri.macic_kotnik.Naloga5.ecs.systems.ParticleEffectPositionSystem;

public class EntityFactory extends EntitySystem
{
    PooledEngine engine;
    AssetManager assetManager;
    TextureAtlas textureAtlas;

    // Viri
    Music backgroundMusic;
    Sound obstacleHitSound;
    Sound coinCollectSound;

    // Particle Effects
    ParticleEffectPool shipPool;
    ParticleEffectPool woodPool;

    // Text
    BitmapFont font;

    public EntityFactory (PooledEngine engine, AssetManager assetManager, BitmapFont font)
    {
        this.engine = engine;
        this.textureAtlas = assetManager.get(AssetDescriptors.GAME_ATLAS);

        backgroundMusic = assetManager.get(AssetDescriptors.BACKGROUND_MUSIC);
        obstacleHitSound = assetManager.get(AssetDescriptors.ENEMY_HIT);
        coinCollectSound = assetManager.get(AssetDescriptors.COLLECT_GEM);

        shipPool = new ParticleEffectPool(assetManager.get(AssetDescriptors.SHIP_WAKE), 1, 5);
        woodPool = new ParticleEffectPool(assetManager.get(AssetDescriptors.WOOD_IMPACT), 5, 20);

        this.font = font;
    }

    public Entity createBoat()
    {
        Entity entity = engine.createEntity();

        TextureComponent textureComponent = new TextureComponent();
        textureComponent.texture = textureAtlas.findRegion(RegionNames.BOAT);
        textureComponent.width = 128;
        textureComponent.height = 128;
        entity.add(textureComponent);

        HealthComponent healthComponent = new HealthComponent();
        healthComponent.health = 100;
        healthComponent.maxHealth = 100;
        healthComponent.isAlive = true;
        entity.add(healthComponent);

        PositionComponent positionComponent = new PositionComponent();
        positionComponent.x = 448;
        positionComponent.y = 15;
        entity.add(positionComponent);

        CollisionComponent collisionComponent = new CollisionComponent();
        collisionComponent.collider = new Rectangle();
        collisionComponent.offset_x = 16;
        collisionComponent.offset_y = -10;
        collisionComponent.offset_width = -32;
        collisionComponent.offset_height = 5;
        collisionComponent.collider.set(positionComponent.x+collisionComponent.offset_x, positionComponent.y+collisionComponent.offset_y, textureComponent.width+collisionComponent.offset_width, textureComponent.height+collisionComponent.offset_height);
        entity.add(collisionComponent);

        VelocityComponent velocityComponent = new VelocityComponent();
        entity.add(velocityComponent);

        ZOrderComponent zOrderComponent = new ZOrderComponent();
        zOrderComponent.order = 2;
        entity.add(zOrderComponent);

        PendingDamageComponent pendingDamageComponent = new PendingDamageComponent();
        pendingDamageComponent.damageToTake = new Array<>();
        entity.add(pendingDamageComponent);

        PendingHealComponent pendingHealComponent = new PendingHealComponent();
        pendingHealComponent.healthToTake = new Array<>();
        entity.add(pendingHealComponent);

        PendingSoundEffectComponent pendingSoundEffectComponent = new PendingSoundEffectComponent();
        pendingSoundEffectComponent.soundsToPlay = new Array<>();
        entity.add(pendingSoundEffectComponent);

        ScoreComponent scoreComponent = new ScoreComponent();
        scoreComponent.score = 0;
        entity.add(scoreComponent);

        ParticleEffectComponent particleEffectComponent = engine.createComponent(ParticleEffectComponent.class);;
        particleEffectComponent.particleEffect = shipPool.obtain();
        particleEffectComponent.particlePositionEnum = ParticlePositionEnum.ParticlePosition.PLAYER;
        particleEffectComponent.particleEffect.start();
        entity.add(particleEffectComponent);

        entity.add(new PlayerComponent());

        return entity;
    }

    public Entity createBackground(float screenWidth, float screenHeight)
    {
        Entity entity = engine.createEntity();

        TextureComponent textureComponent = new TextureComponent();
        textureComponent.texture = textureAtlas.findRegion(RegionNames.BACKGROUND);
        textureComponent.width = screenWidth;
        textureComponent.height = screenHeight;
        entity.add(textureComponent);

        PositionComponent positionComponent = new PositionComponent();
        positionComponent.x = 0;
        positionComponent.y = 0;
        entity.add(positionComponent);

        MusicComponent musicComponent = new MusicComponent();
        musicComponent.music = backgroundMusic;
        musicComponent.music.setLooping(true);
        musicComponent.music.setVolume(0.5f);
        entity.add(musicComponent);

        ZOrderComponent zOrderComponent = new ZOrderComponent();
        zOrderComponent.order = 0;
        entity.add(zOrderComponent);

        return entity;
    }

    public Entity plankObstacle(float screenHeight, float x)
    {
        Entity entity = engine.createEntity();

        TextureComponent textureComponent = new TextureComponent();
        textureComponent.texture = textureAtlas.findRegion(RegionNames.PLANK);
        textureComponent.width = 128;
        textureComponent.height = 128;
        entity.add(textureComponent);

        PositionComponent positionComponent = new PositionComponent();
        positionComponent.x = x;
        positionComponent.y = screenHeight;
        entity.add(positionComponent);

        CollisionComponent collisionComponent = new CollisionComponent();
        collisionComponent.collider = new Rectangle();
        collisionComponent.offset_x = 10;
        collisionComponent.offset_y = 21;
        collisionComponent.offset_width = -20;
        collisionComponent.offset_height = -42;
        collisionComponent.collider.set(positionComponent.x+collisionComponent.offset_x, positionComponent.y+collisionComponent.offset_y, textureComponent.width+collisionComponent.offset_width, textureComponent.height+collisionComponent.offset_height);
        entity.add(collisionComponent);
        entity.add(collisionComponent);

        VelocityComponent velocityComponent = new VelocityComponent();
        velocityComponent.speed_X = 0;
        velocityComponent.speed_Y = -200;
        entity.add(velocityComponent);

        DamageComponent damageComponent = new DamageComponent();
        damageComponent.damage = 25;
        entity.add(damageComponent);

        ZOrderComponent zOrderComponent = new ZOrderComponent();
        zOrderComponent.order = 1;
        entity.add(zOrderComponent);

        SoundEffectComponent soundEffectComponent = new SoundEffectComponent();
        soundEffectComponent.sound = obstacleHitSound;
        entity.add(soundEffectComponent);

        PendingSoundEffectComponent pendingSoundEffectComponent = new PendingSoundEffectComponent();
        pendingSoundEffectComponent.soundsToPlay = new Array<>();
        entity.add(pendingSoundEffectComponent);

        DespawnComponent despawnComponent = new DespawnComponent();
        despawnComponent.getDespawnPosition_y = -128;
        despawnComponent.getDespawnPosition_y = -128;
        entity.add(despawnComponent);

        //Tag
        entity.add(new PlankComponent());

        return entity;
    }

    public Entity barrelObstacle(float screenHeight, float x)
    {
        Entity entity = engine.createEntity();

        TextureComponent textureComponent = new TextureComponent();
        textureComponent.texture = textureAtlas.findRegion(RegionNames.BARREL);
        textureComponent.width = 128;
        textureComponent.height = 128;
        entity.add(textureComponent);

        PositionComponent positionComponent = new PositionComponent();
        positionComponent.x = x;
        positionComponent.y = screenHeight;
        entity.add(positionComponent);

        CollisionComponent collisionComponent = new CollisionComponent();
        collisionComponent.collider = new Rectangle();
        collisionComponent.offset_x = 21;
        collisionComponent.offset_y = 21;
        collisionComponent.offset_width = -42;
        collisionComponent.offset_height = -42;
        collisionComponent.collider.set(positionComponent.x+collisionComponent.offset_x, positionComponent.y+collisionComponent.offset_y, textureComponent.width+collisionComponent.offset_width, textureComponent.height+collisionComponent.offset_height);
        entity.add(collisionComponent);

        VelocityComponent velocityComponent = new VelocityComponent();
        velocityComponent.speed_X = 0;
        velocityComponent.speed_Y = -150;
        entity.add(velocityComponent);

        DamageComponent damageComponent = new DamageComponent();
        damageComponent.damage = 30;
        entity.add(damageComponent);

        ZOrderComponent zOrderComponent = new ZOrderComponent();
        zOrderComponent.order = 1;
        entity.add(zOrderComponent);

        SoundEffectComponent soundEffectComponent = new SoundEffectComponent();
        soundEffectComponent.sound = obstacleHitSound;
        entity.add(soundEffectComponent);

        PendingSoundEffectComponent pendingSoundEffectComponent = new PendingSoundEffectComponent();
        pendingSoundEffectComponent.soundsToPlay = new Array<>();
        entity.add(pendingSoundEffectComponent);

        DespawnComponent despawnComponent = new DespawnComponent();
        despawnComponent.getDespawnPosition_y = -128;
        despawnComponent.getDespawnPosition_y = -128;
        entity.add(despawnComponent);


        entity.add(new BarrelComponent());

        return entity;
    }

    public Entity coinCollectable(float screenHeight, float x)
    {
        Entity entity = engine.createEntity();

        TextureComponent textureComponent = new TextureComponent();
        textureComponent.texture = textureAtlas.findRegion(RegionNames.COIN);
        textureComponent.width = 128;
        textureComponent.height = 128;
        entity.add(textureComponent);

        PositionComponent positionComponent = new PositionComponent();
        positionComponent.x = x;
        positionComponent.y = screenHeight;
        entity.add(positionComponent);

        CollisionComponent collisionComponent = new CollisionComponent();
        collisionComponent.collider = new Rectangle();
        collisionComponent.offset_x = 20;
        collisionComponent.offset_y = 20;
        collisionComponent.offset_width = -40;
        collisionComponent.offset_height = -40;
        collisionComponent.collider.set(positionComponent.x+collisionComponent.offset_x, positionComponent.y+collisionComponent.offset_y, textureComponent.width+collisionComponent.offset_width, textureComponent.height+collisionComponent.offset_height);
        entity.add(collisionComponent);

        CollectableComponent collectableComponent = new CollectableComponent();
        collectableComponent.heal = 30;
        entity.add(collectableComponent);

        VelocityComponent velocityComponent = new VelocityComponent();
        velocityComponent.speed_X = 0;
        velocityComponent.speed_Y = -150;
        entity.add(velocityComponent);

        HealingComponent healingComponent = new HealingComponent();
        healingComponent.healing = 30;
        entity.add(healingComponent);

        ZOrderComponent zOrderComponent = new ZOrderComponent();
        zOrderComponent.order = 1;
        entity.add(zOrderComponent);

        SoundEffectComponent soundEffectComponent = new SoundEffectComponent();
        soundEffectComponent.sound = coinCollectSound;
        entity.add(soundEffectComponent);

        PendingSoundEffectComponent pendingSoundEffectComponent = new PendingSoundEffectComponent();
        pendingSoundEffectComponent.soundsToPlay = new Array<>();
        entity.add(pendingSoundEffectComponent);

        DespawnComponent despawnComponent = new DespawnComponent();
        despawnComponent.getDespawnPosition_y = -128;
        despawnComponent.getDespawnPosition_y = -128;
        entity.add(despawnComponent);

        return entity;
    }

    public Entity healthBar()
    {
        Entity entity = engine.createEntity();

        PositionComponent positionComponent = new PositionComponent();
        positionComponent.x = 8;
        positionComponent.y = 736;
        entity.add(positionComponent);

        DimensionsComponent dimensionsComponent = new DimensionsComponent();
        dimensionsComponent.height = 25;
        entity.add(dimensionsComponent);

        ShapeComponent shapeComponent = new ShapeComponent();
        shapeComponent.shape = new ShapeRenderer();
        entity.add(shapeComponent);

        UIElementComponent uiElementComponent = new UIElementComponent();
        entity.add(uiElementComponent);

        return entity;
    }

    public Entity healthFont()
    {
        Entity entity = engine.createEntity();

        PositionComponent positionComponent = new PositionComponent();
        positionComponent.x = 8;
        positionComponent.y = 761;
        entity.add(positionComponent);

        TextComponent textComponent = new TextComponent();
        textComponent.text = font;
        textComponent.text.getData().setScale(2f);
        textComponent.valueBefore = "";
        textComponent.dataValue = DataValueEnum.DataValue.HEALTH;
        entity.add(textComponent);

        UIElementComponent uiElementComponent = new UIElementComponent();
        entity.add(uiElementComponent);

        return entity;
    }

    public Entity scoreFont()
    {
        Entity entity = engine.createEntity();

        PositionComponent positionComponent = new PositionComponent();
        positionComponent.x = 8;
        positionComponent.y = 728;
        entity.add(positionComponent);

        TextComponent textComponent = new TextComponent();
        textComponent.text = font;
        textComponent.text.getData().setScale(2f);
        textComponent.valueBefore = "Score: ";
        textComponent.dataValue = DataValueEnum.DataValue.SCORE;
        entity.add(textComponent);

        UIElementComponent uiElementComponent = new UIElementComponent();
        entity.add(uiElementComponent);

        return entity;
    }
    public Entity woodParticleEffect (float x, float y, float width, float height)
    {
        Entity entity = engine.createEntity();
        ParticleEffectComponent particleEffectComponent = engine.createComponent(ParticleEffectComponent.class);
        particleEffectComponent.particleEffect = woodPool.obtain();
        particleEffectComponent.particleEffect.setPosition((x + width / 2f), (y + height / 2f));
        particleEffectComponent.particleEffect.reset();
        particleEffectComponent.particleEffect.start();
        particleEffectComponent.particlePositionEnum = ParticlePositionEnum.ParticlePosition.UNDEFINED;
        entity.add(particleEffectComponent);

        return entity;
    }

}
