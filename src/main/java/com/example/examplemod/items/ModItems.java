package com.example.examplemod.items;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.data.ModDataComponents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Optional;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(ExampleMod.MODID);

    public static final DeferredItem<Item> FLASK_POISON;
    public static final DeferredItem<Item> FLASK_REGEN;
    public static final DeferredItem<Item> FLASK_STRENGTH;
    public static final DeferredItem<Item> FLASK_WEAK;
    public static final DeferredItem<Item> FLASK_SLOW;
    public static final DeferredItem<Item> FLASK_SPEED;
    public static final DeferredItem<Item> FLASK_WATER;
    public static final DeferredItem<Item> FLASK_FALL;
    public static final DeferredItem<Item> FLASK_WIND;
    public static final DeferredItem<Item> FLASK_VISION;
    public static final DeferredItem<Item> FLASK_BLIND;
    public static final DeferredItem<Item> FLASK_JUMP;
    public static final DeferredItem<Item> FLASK_LEVI;
    public static final DeferredItem<Item> FLASK_INVIS;
    public static final DeferredItem<Item> FLASK_FIRERES;
    public static final DeferredItem<Item> FLASK_WITHER;
    public static final DeferredItem<Item> FLASK_INSTAHEAL;
    public static final DeferredItem<Item> FLASK_INSTADMG;

    public static final DeferredItem<Item> SFLASK_POISON;
    public static final DeferredItem<Item> SFLASK_REGEN;
    public static final DeferredItem<Item> SFLASK_STRENGTH;
    public static final DeferredItem<Item> SFLASK_WEAK;
    public static final DeferredItem<Item> SFLASK_SLOW;
    public static final DeferredItem<Item> SFLASK_SPEED;
    public static final DeferredItem<Item> SFLASK_WATER;
    public static final DeferredItem<Item> SFLASK_FALL;
    public static final DeferredItem<Item> SFLASK_WIND;
    public static final DeferredItem<Item> SFLASK_VISION;
    public static final DeferredItem<Item> SFLASK_BLIND;
    public static final DeferredItem<Item> SFLASK_JUMP;
    public static final DeferredItem<Item> SFLASK_LEVI;
    public static final DeferredItem<Item> SFLASK_INVIS;
    public static final DeferredItem<Item> SFLASK_FIRERES;
    public static final DeferredItem<Item> SFLASK_WITHER;
    public static final DeferredItem<Item> SFLASK_INSTAHEAL;
    public static final DeferredItem<Item> SFLASK_INSTADMG;

    public static final DeferredItem<Item> MAGIC_SKILL;
    public static final DeferredItem<Item> SWORD_SKILL;
    public static final DeferredItem<Item> SHIELD_SKILL;
    public static final DeferredItem<Item> BOW_SKILL;
    public static final DeferredItem<Item> CROSSBOW_SKILL;
    public static final DeferredItem<Item> DUEL_SWORDS;
    public static final DeferredItem<Item> TRIPLE_BOW;
    public static final DeferredItem<Item> MELEE_SKILL;
    public static final DeferredItem<Item> POTION_SKILL;
    public static final DeferredItem<Item> SHIELD_SPEAR;
    public static final DeferredItem<Item> MACE_SKILL;

    static {

        MAGIC_SKILL = ITEMS.registerItem("magic_skill", Item::new, props -> props);
        SWORD_SKILL = ITEMS.registerItem("sword_skill", Item::new, props -> props);
        SHIELD_SKILL = ITEMS.registerItem("shield_skill", Item::new, props -> props);
        BOW_SKILL = ITEMS.registerItem("bow_skill", Item::new, props -> props);
        CROSSBOW_SKILL = ITEMS.registerItem("crossbow_skill", Item::new, props -> props);
        DUEL_SWORDS = ITEMS.registerItem("duel_swords", Item::new, props -> props);
        TRIPLE_BOW = ITEMS.registerItem("triple_bow", Item::new, props -> props);
        MELEE_SKILL = ITEMS.registerItem("melee_skill", Item::new, props -> props);
        POTION_SKILL = ITEMS.registerItem("potion_skill", Item::new, props -> props);
        SHIELD_SPEAR = ITEMS.registerItem("shield_spear", Item::new, props -> props);
        MACE_SKILL = ITEMS.registerItem("mace_skill", Item::new, props -> props);

        FLASK_POISON = ITEMS.registerItem("flaskpoison", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Poison")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 600)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.POISON);
                });
        FLASK_REGEN = ITEMS.registerItem("flaskregeneration", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Regeneration")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 600)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.REGENERATION);
                });
        FLASK_STRENGTH = ITEMS.registerItem("flaskstrength", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Strength")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.STRENGTH);
                });
        FLASK_WEAK = ITEMS.registerItem("flaskweakness", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Weakness")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 1200)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.WEAKNESS);
                });
        FLASK_SLOW = ITEMS.registerItem("flaskslowness", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Slowness")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 1200)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.SLOWNESS);
                });
        FLASK_SPEED = ITEMS.registerItem("flaskspeed", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Swiftness")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.SPEED);
                });

        FLASK_WATER = ITEMS.registerItem("flaskwaterbreathing", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Water Breathing")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.WATER_BREATHING);
                });

        FLASK_FALL = ITEMS.registerItem("flaskslowfalling", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Slow Falling")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.SLOW_FALLING);
                });

        FLASK_WIND = ITEMS.registerItem("flaskwindcharged", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Wind Charging")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 3000)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.WIND_CHARGED);
                });
        FLASK_VISION = ITEMS.registerItem("flasknightvision", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Night Vision")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.NIGHT_VISION);
                });

        FLASK_BLIND = ITEMS.registerItem("flaskblindness", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Blindness")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 1200)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.BLINDNESS);
                });

        FLASK_JUMP = ITEMS.registerItem("flaskjumpboost", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Leaping")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.JUMP_BOOST);
                });

        FLASK_LEVI = ITEMS.registerItem("flasklevitation", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Levitating")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 150)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.LEVITATION);
                });

        FLASK_INVIS = ITEMS.registerItem("flaskinvisibility", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Invisibility")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.INVISIBILITY);
                });

        FLASK_FIRERES = ITEMS.registerItem("flaskfireresistance", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Fire Resistance")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.FIRE_RESISTANCE);
                });

        FLASK_WITHER = ITEMS.registerItem("flaskwither", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Withering")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 300)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.WITHER);
                });

        FLASK_INSTADMG = ITEMS.registerItem("harming_flask", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Harming")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 1)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.INSTANT_DAMAGE);
                });

        FLASK_INSTAHEAL = ITEMS.registerItem("health_flask", FlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Flask of Healing")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 1)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(ModDataComponents.EFFECT.get(), MobEffects.INSTANT_HEALTH);
                });

        SFLASK_POISON = ITEMS.registerItem("splashflaskpoison", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Poison")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 600)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.POISON));
                });
        SFLASK_REGEN = ITEMS.registerItem("splashflaskregeneration", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Regeneration")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 600)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.REGENERATION));
                });
        SFLASK_STRENGTH = ITEMS.registerItem("splashflaskstrength", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Strength")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.STRENGTH));
                });
        SFLASK_WEAK = ITEMS.registerItem("splashflaskweakness", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Weakness")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 1200)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.WEAKNESS));
                });
        SFLASK_SLOW = ITEMS.registerItem("splashflaskslowness", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Slowness")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 1200)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.SLOWNESS));
                });
        SFLASK_SPEED = ITEMS.registerItem("splashflaskspeed", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Swiftness")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.SWIFTNESS));
                });

        SFLASK_WATER = ITEMS.registerItem("splashflaskwaterbreathing", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Water Breathing")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.WATER_BREATHING));
                });

        SFLASK_FALL = ITEMS.registerItem("splashflaskslowfalling", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Slow Falling")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.SLOW_FALLING));
                });

        SFLASK_WIND = ITEMS.registerItem("splashflaskwindcharged", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Wind Charging")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 3000)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.WIND_CHARGED));
                });
        SFLASK_VISION = ITEMS.registerItem("splashflasknightvision", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Night Vision")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.NIGHT_VISION));
                });

        SFLASK_BLIND = ITEMS.registerItem("splashflaskblindness", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Blindness")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 1200)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(
                                    Optional.empty(),   // no base potion
                                    Optional.of(0x1F1F23), // optional custom color (ARGB/RGB int)
                                    List.of(new MobEffectInstance(MobEffects.BLINDNESS, 1200)),
                                    Optional.empty()    // custom name (1.21.2+; omit on 1.21.0/1.21.1)
                            ));
                });

        SFLASK_JUMP = ITEMS.registerItem("splashflaskjumpboost", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Leaping")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 1200)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.LEAPING));
                });

        SFLASK_LEVI = ITEMS.registerItem("splashflasklevitation", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Levitating")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 150)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(
                                    Optional.empty(),   // no base potion
                                    Optional.of(0xCEFFFF), // optional custom color (ARGB/RGB int)
                                    List.of(new MobEffectInstance(MobEffects.LEVITATION, 150)),
                                    Optional.empty()    // custom name (1.21.2+; omit on 1.21.0/1.21.1)
                            ));
                });

        SFLASK_INVIS = ITEMS.registerItem("splashflaskinvisibility", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Invisibility")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.INVISIBILITY));
                });

        SFLASK_FIRERES = ITEMS.registerItem("splashflaskfireresistance", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Fire Resistance")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 2400)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.FIRE_RESISTANCE));
                });

        SFLASK_WITHER = ITEMS.registerItem("splashflaskwither", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Withering")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 300)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(
                                    Optional.empty(),
                                    Optional.of(0x736156),
                                    List.of(new MobEffectInstance(MobEffects.WITHER, 300)),
                                    Optional.empty() ));
                });

        SFLASK_INSTADMG = ITEMS.registerItem("splashflaskharming", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Harming")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 1)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.HARMING));
                });

        SFLASK_INSTAHEAL = ITEMS.registerItem("splashflaskhealing", SplashFlaskItem::new,
                props -> {
                    return props
                            .overrideDescription("Splash Flask of Healing")
                            .stacksTo(1)
                            .component(ModDataComponents.CHARGES.get(), 5)
                            .component(ModDataComponents.DURATION.get(), 1)
                            .component(ModDataComponents.MAX_CHARGES.get(), 5)
                            .component(DataComponents.POTION_CONTENTS, new PotionContents(Potions.HEALING));
                });
    }


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}