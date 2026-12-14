package com.example.examplemod.skilltree;

import com.example.examplemod.items.ModItems;
import com.example.examplemod.skilltree.records.SkillNode;
import net.minecraft.world.item.Items;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SkillRegistry {
    public static final Map<String, SkillNode> NODES = new LinkedHashMap<>();

    static {
        double spacer = 80;

        // T0 the beginning -----------------------------------------

        add(new SkillNode(
                "The Beginning",
                0, 0,
                Items.GRASS_BLOCK,
                List.of(),
                1,
                "Unlock the skill tree!",
                "Every grand adventure begins with a single step."
        ));

        // T1 base categories -----------------------------------------

        add(new SkillNode(
                "Magic",
                spacer, 0,
                ModItems.MAGIC_SKILL.get(),
                List.of("The Beginning"),
                5,
                "Gain a 5% chance to boost experience picked up.",
                "A glimpse into the mysteries of the arcane."
        ));
        add(new SkillNode(
                "Heavy Melee",
                -spacer, 0,
                ModItems.SHIELD_SKILL.get(),
                List.of("The Beginning"),
                5,
                "Critical strikes have a 5% chance to deal more damage.",
                "Well placed strikes can fell even the strongest of foes."
        ));
        add(new SkillNode(
                "Light Melee",
                0, -spacer,
                ModItems.SWORD_SKILL.get(),
                List.of("The Beginning"),
                5,
                "Gain a 5% chance to dodge incoming damage.",
                "\"All the world will be your enemy, and whenever they catch you, they will kill you. But first they must catch you.\""
        ));
        add(new SkillNode(
                "Ranged Weaponry",
                0, spacer,
                ModItems.BOW_SKILL.get(),
                List.of("The Beginning"),
                5,
                "Gain a 5% chance to not consume ammo when firing a bow or crossbow.",
                "Steady yourself, take aim, and fire without hesitation."
        ));

        // T2 Magic ---------------------------------------------------

        add(new SkillNode(
                "Basic Enchanting",
                2 * spacer, -spacer,
                Items.LECTERN,
                List.of("Magic"),
                7,
                "Gain the ability to enchant with a lectern.",
                "To most, the arcane texts are indecipherable."
        ));
        add(new SkillNode(
                "Basic Brewing",
                2 * spacer, spacer,
                ModItems.POTION_SKILL.get(),
                List.of("Magic"),
                7,
                "Gain the ability to brew with a cauldron.",
                "\"A pinch of mushrooms, a touch of nectar, and voila! your pain melts away.\""
        ));

        // T3 Magic ---------------------------------------------------

        add(new SkillNode(
                "Intermediate Enchanting",
                3 * spacer, -spacer,
                Items.ENCHANTED_BOOK,
                List.of("Basic Enchanting"),
                10,
                "Chance to improve enchantment level.",
                "But with practice, the secrets hidden within may reveal themselves to you."
        ));

        add(new SkillNode(
                "Intermediate Brewing",
                3 * spacer, spacer,
                ModItems.FLASK_INSTAHEAL.get(),
                List.of("Basic Brewing"),
                10,
                "Chance not to consume a charge of a flask.",
                "A clever alchemist makes the most out of every drop."
        ));

        // T2 Light Melee ---------------------------------------------------
        add(new SkillNode(
                "Frenzy",
                spacer, -2 * spacer,
                Items.COPPER_SWORD,
                List.of("Light Melee"),
                7,
                "Swing your sword 20% faster.",
                "Death by a thousand cuts."
                ));

        add(new SkillNode(
                "Fleet-footed",
                -spacer, -2 * spacer,
                Items.COPPER_SPEAR,
                List.of("Light Melee"),
                7,
                "Move 20% faster while holding a spear.",
                "Chase your prey to the ends of the earth..."
        ));

        // T3 Light Melee --------------------------------------------------
        add(new SkillNode(
                "Dual Wielding",
                spacer, -3 * spacer,
                ModItems.DUEL_SWORDS.get(),
                List.of("Frenzy"),
                10,
                "Gain the ability to use a sword in your offhand.",
                "Rip and tear until it is done."
        ));
        add(new SkillNode(
                "Lunging",
                -spacer, -3 * spacer,
                ModItems.MELEE_SKILL.get(),
                List.of("Fleet-footed"),
                10,
                "Spears have an innate weak lunge effect",
                "...and when they can run no more, strike the killing blow."
        ));

        // T2 Heavy Melee ---------------------------------------------------
        add(new SkillNode(
                "Crushing",
                -2 * spacer, -spacer,
                Items.COPPER_AXE,
                List.of("Heavy Melee"),
                7,
                "Critical hits do 175% total damage.",
                "Shake their very being to its core."
        ));

        add(new SkillNode(
                "Indomitable",
                -2 * spacer, spacer,
                Items.SHIELD,
                List.of("Heavy Melee"),
                7,
                "While holding a shield, you gain extra armor.",
                "Stand unshaken before all who oppose you."
        ));

        // T3 Heavy Melee ---------------------------------------------------
        add(new SkillNode(
                "Cleaving",
                -3 * spacer, -spacer,
                ModItems.MACE_SKILL.get(),
                List.of("Crushing"),
                10,
                "Strikes with axes deal more damage the farther you fall. Negate some fall damage when striking this way.",
                "A single, decisive blow."
        ));
        add(new SkillNode(
                "Parry",
                -3 * spacer, spacer,
                ModItems.SHIELD_SPEAR.get(),
                List.of("Indomitable"),
                10,
                "Gain the ability to parry with your shield.",
                "The best defense..."
        ));

        // T2 Ranged Weaponry ---------------------------------------------------
        add(new SkillNode(
                "Quick Draw",
                -spacer, 2 * spacer,
                Items.BOW,
                List.of("Ranged Weaponry"),
                7,
                "Speed of drawing a bow is increased",
                "An archer's draw must be quick..."
        ));

        add(new SkillNode(
                "Heavy Draw",
                spacer, 2 * spacer,
                Items.CROSSBOW,
                List.of("Ranged Weaponry"),
                7,
                "Crossbow bolts are faster and stronger.",
                "If shooting them doesn't work, shoot them harder."
        ));

        // T3 Ranged Weaponry ---------------------------------------------------
        add(new SkillNode(
                "Bow Fluency",
                -spacer, 3 * spacer,
                ModItems.TRIPLE_BOW.get(),
                List.of("Quick Draw"),
                10,
                "Gain the ability to move at normal speed while drawing a bow.",
                "...and their reflexes even quicker."
        ));
        add(new SkillNode(
                "Crossbow Fluency",
                spacer, 3 * spacer,
                ModItems.CROSSBOW_SKILL.get(),
                List.of("Heavy Draw"),
                10,
                "Crossbows deal more damage on headshots.",
                "A marksman's hand must be steady."
        ));
    }

    private static void add(SkillNode node) {
        NODES.put(node.id(), node);
    }
}
