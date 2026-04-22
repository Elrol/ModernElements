package dev.elrol.arrow.modernelements.registries;

import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.ModernElements;
import dev.elrol.arrow.modernelements.api.events.CompoundRegistryEvent;
import dev.elrol.arrow.modernelements.api.registries.ICompoundRegistry;
import dev.elrol.arrow.modernelements.data.*;
import dev.elrol.arrow.modernelements.items.CompoundItem;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Stream;

import static dev.elrol.arrow.modernelements.libs.MEConstants.ROOM_TEMPERATURE;

public class CompoundRegistry implements ICompoundRegistry {
    private final Logger LOGGER = LogUtils.getLogger();
    public final Map<String, RegistrySupplier<Item>> NAME_TO_SUPPLIER = new HashMap<>();

    public final DeferredRegister<Item> COMPOUND_ITEMS = DeferredRegister.create(MEConstants.MOD_ID, Registries.ITEM);
    public final EnumMap<CompoundType, List<RegistrySupplier<Item>>> COMPOUNDS = new EnumMap<>(CompoundType.class);

    public void init(ModRegistrar registrar) {
    // --- IONS & BUILDING BLOCKS ---
        register(new CompoundDefinition("acetate", "FDFEFE", CompoundType.ION, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 2).chem("hydrogen", 3).chem("oxygen", 2).build(), 0, 0, 0));
        register(new CompoundDefinition("aluminate", "E5E8E8", CompoundType.ION, MatterState.SOLID, false, new Formula.Builder().chem("aluminum", 1).chem("oxygen", 2).build(), 0, 0, 0));
        register(new CompoundDefinition("ammonium", "F0F8FF", CompoundType.ION, MatterState.SOLID, false, new Formula.Builder().chem("nitrogen", 1).chem("hydrogen", 4).build(), 0, 0, 0));
        register(new CompoundDefinition("arsenide", "566573", CompoundType.ION, MatterState.SOLID, true, new Formula.Builder().chem("arsenic", 1).build(), 0, 0, 0));
        register(new CompoundDefinition("carbonate", "FDFEFE", CompoundType.ION, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 1).chem("oxygen", 3).build(), 0, 0, 0));
        register(new CompoundDefinition("chromate", "F4D03F", CompoundType.ION, MatterState.SOLID, true, new Formula.Builder().chem("chromium", 1).chem("oxygen", 4).build(), 0, 0, 0));
        register(new CompoundDefinition("hydroxide", "FEFEFE", CompoundType.ION, MatterState.SOLID, false, new Formula.Builder().chem("oxygen", 1).chem("hydrogen", 1).build(), 0, 0, 0));
        register(new CompoundDefinition("nitrate", "FDFEFE", CompoundType.ION, MatterState.SOLID, false, new Formula.Builder().chem("nitrogen", 1).chem("oxygen", 3).build(), 0, 0, 0));
        register(new CompoundDefinition("perchlorate", "FDFEFE", CompoundType.ION, MatterState.SOLID, true, new Formula.Builder().chem("chlorine", 1).chem("oxygen", 4).build(), 0, 0, 0));
        register(new CompoundDefinition("phosphate", "DCDCDC", CompoundType.ION, MatterState.SOLID, false, new Formula.Builder().chem("phosphorus", 1).chem("oxygen", 4).build(), 0, 0, 0));
        register(new CompoundDefinition("silicate", "F4F6F7", CompoundType.ION, MatterState.SOLID, false, new Formula.Builder().chem("silicon", 1).chem("oxygen", 3).build(), 0, 0, 0));
        register(new CompoundDefinition("sulfate", "F5F5F5", CompoundType.ION, MatterState.SOLID, false, new Formula.Builder().chem("sulfur", 1).chem("oxygen", 4).build(), 0, 0, 0));

    // --- ACIDS ---
        register(new CompoundDefinition("acetic_acid", "FDFEFE", CompoundType.ACID, MatterState.LIQUID, false, new Formula.Builder().chem("hydrogen", 1).chem("acetate", 1).build(), 10.0f, 16.6f, 118.1f));
        register(new CompoundDefinition("boric_acid", "F4F6F7", CompoundType.ACID, MatterState.SOLID, false, new Formula.Builder().chem("hydrogen", 3).chem("boron", 1).chem("oxygen", 3).build(), ROOM_TEMPERATURE, 170.9f, 300.0f));
        register(new CompoundDefinition("carbonic_acid", "EBF5FB", CompoundType.ACID, MatterState.LIQUID, false, new Formula.Builder().chem("hydrogen", 2).chem("carbonate", 1).build(), -5.0f, 0.0f, 100.0f));
        register(new CompoundDefinition("citric_acid", "FDFEFE", CompoundType.ACID, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 6).chem("hydrogen", 8).chem("oxygen", 7).build(), ROOM_TEMPERATURE, 153.0f, 175.0f));
        register(new CompoundDefinition("formic_acid", "FDFEFE", CompoundType.ACID, MatterState.LIQUID, true, new Formula.Builder().chem("carbon", 1).chem("hydrogen", 2).chem("oxygen", 2).build(), 0.0f, 8.4f, 100.8f));
        register(new CompoundDefinition("hydrochloric_acid", "F4F6F7", CompoundType.ACID, MatterState.LIQUID, true, new Formula.Builder().chem("hydrogen", 1).chem("chlorine", 1).build(), -35.0f, -27.32f, 110.0f));
        register(new CompoundDefinition("hydrofluoric_acid", "F0F4F7", CompoundType.ACID, MatterState.LIQUID, true, new Formula.Builder().chem("hydrogen", 1).chem("fluorine", 1).build(), -90.0f, -83.6f, 19.5f));
        register(new CompoundDefinition("nitric_acid", "F9E79F", CompoundType.ACID, MatterState.LIQUID, true, new Formula.Builder().chem("hydrogen", 1).chem("nitrate", 1).build(), -50.0f, -42.0f, 83.0f));
        register(new CompoundDefinition("phosphoric_acid", "FBFCFC", CompoundType.ACID, MatterState.SOLID, true, new Formula.Builder().chem("hydrogen", 3).chem("phosphate", 1).build(), ROOM_TEMPERATURE, 42.35f, 158.0f));
        register(new CompoundDefinition("sulfuric_acid", "F8F9F9", CompoundType.ACID, MatterState.LIQUID, true, new Formula.Builder().chem("hydrogen", 2).chem("sulfate", 1).build(), 5.0f, 10.0f, 337.0f));
        register(new CompoundDefinition("tannic_acid", "4E342E", CompoundType.ACID, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 76).chem("hydrogen", 52).chem("oxygen", 46).build(), ROOM_TEMPERATURE, 210.0f, 210.0f));

    // --- BASES ---
        register(new CompoundDefinition("aluminum_hydroxide", "E5E8E8", CompoundType.BASE, MatterState.SOLID, false, new Formula.Builder().chem("aluminum", 1).chem("hydroxide", 3).build(), ROOM_TEMPERATURE, 300.0f, 300.0f));
        register(new CompoundDefinition("ammonia", "FDFEFE", CompoundType.BASE, MatterState.GAS, false, new Formula.Builder().chem("nitrogen", 1).chem("hydrogen", 3).build(), -85.0f, -77.7f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("barium_hydroxide", "FBFCFC", CompoundType.BASE, MatterState.SOLID, true, new Formula.Builder().chem("barium", 1).chem("hydroxide", 2).build(), ROOM_TEMPERATURE, 78.0f, 780.0f));
        register(new CompoundDefinition("calcium_hydroxide", "ECF0F1", CompoundType.BASE, MatterState.SOLID, false, new Formula.Builder().chem("calcium", 1).chem("hydroxide", 2).build(), ROOM_TEMPERATURE, 580.0f, 2850.0f));
        register(new CompoundDefinition("hydrazine", "FDFEFE", CompoundType.BASE, MatterState.LIQUID, true, new Formula.Builder().chem("nitrogen", 2).chem("hydrogen", 4).build(), -5.0f, 2.0f, 114.0f));
        register(new CompoundDefinition("lithium_hydroxide", "F0F3F4", CompoundType.BASE, MatterState.SOLID, true, new Formula.Builder().chem("lithium", 1).chem("hydroxide", 1).build(), ROOM_TEMPERATURE, 462.0f, 924.0f));
        register(new CompoundDefinition("magnesium_hydroxide", "FDFEFE", CompoundType.BASE, MatterState.SOLID, false, new Formula.Builder().chem("magnesium", 1).chem("hydroxide", 2).build(), ROOM_TEMPERATURE, 350.0f, 350.0f));
        register(new CompoundDefinition("potassium_hydroxide", "F7F9F9", CompoundType.BASE, MatterState.SOLID, true, new Formula.Builder().chem("potassium", 1).chem("hydroxide", 1).build(), ROOM_TEMPERATURE, 360.0f, 1327.0f));
        register(new CompoundDefinition("sodium_hydroxide", "FBFCFC", CompoundType.BASE, MatterState.SOLID, true, new Formula.Builder().chem("sodium", 1).chem("hydroxide", 1).build(), ROOM_TEMPERATURE, 318.0f, 1388.0f));
        register(new CompoundDefinition("water", "D1EAF0", CompoundType.BASE, MatterState.LIQUID, false, new Formula.Builder().chem("hydrogen", 2).chem("oxygen", 1).build(), -10.0f, 0.0f, 100.0f));

    // --- OXIDES ---
        register(new CompoundDefinition("aluminum_oxide", "FDFEFE", CompoundType.OXIDE, MatterState.SOLID, false, new Formula.Builder().chem("aluminum", 2).chem("oxygen", 3).build(), ROOM_TEMPERATURE, 2072.0f, 2977.0f));
        register(new CompoundDefinition("calcium_oxide", "FDFEFE", CompoundType.OXIDE, MatterState.SOLID, false, new Formula.Builder().chem("calcium", 1).chem("oxygen", 1).build(), ROOM_TEMPERATURE, 2572.0f, 2850.0f));
        register(new CompoundDefinition("carbon_dioxide", "FDFEFE", CompoundType.OXIDE, MatterState.GAS, false, new Formula.Builder().chem("carbon", 1).chem("oxygen", 2).build(), -85.0f, -78.5f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("carbon_monoxide", "FDFEFE", CompoundType.OXIDE, MatterState.GAS, true, new Formula.Builder().chem("carbon", 1).chem("oxygen", 1).build(), -215.0f, -205.0f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("chromium_oxide", "1E8449", CompoundType.OXIDE, MatterState.SOLID, false, new Formula.Builder().chem("chromium", 2).chem("oxygen", 3).build(), ROOM_TEMPERATURE, 2435.0f, 4000.0f));
        register(new CompoundDefinition("copper_oxide", "171717", CompoundType.OXIDE, MatterState.SOLID, false, new Formula.Builder().chem("copper", 1).chem("oxygen", 1).build(), ROOM_TEMPERATURE, 1326.0f, 2000.0f));
        register(new CompoundDefinition("hydrogen_peroxide", "F0F7F9", CompoundType.OXIDE, MatterState.LIQUID, true, new Formula.Builder().chem("hydrogen", 2).chem("oxygen", 2).build(), -5.0f, -0.43f, 150.2f));
        register(new CompoundDefinition("lead_oxide", "F4D03F", CompoundType.OXIDE, MatterState.SOLID, true, new Formula.Builder().chem("lead", 1).chem("oxygen", 1).build(), ROOM_TEMPERATURE, 888.0f, 1477.0f));
        register(new CompoundDefinition("lithium_cobalt_oxide", "34495E", CompoundType.OXIDE, MatterState.SOLID, true, new Formula.Builder().chem("lithium", 1).chem("cobalt", 1).chem("oxygen", 2).build(), ROOM_TEMPERATURE, 1100.0f, 1100.0f));
        register(new CompoundDefinition("magnesium_oxide", "FDFEFE", CompoundType.OXIDE, MatterState.SOLID, false, new Formula.Builder().chem("magnesium", 1).chem("oxygen", 1).build(), ROOM_TEMPERATURE, 2852.0f, 3600.0f));
        register(new CompoundDefinition("manganese_dioxide", "1A1A1A", CompoundType.OXIDE, MatterState.SOLID, false, new Formula.Builder().chem("manganese", 1).chem("oxygen", 2).build(), ROOM_TEMPERATURE, 535.0f, 535.0f));
        register(new CompoundDefinition("nitrogen_dioxide", "7E5109", CompoundType.OXIDE, MatterState.GAS, true, new Formula.Builder().chem("nitrogen", 1).chem("oxygen", 2).build(), -20.0f, -11.2f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("nitrous_oxide", "FDFEFE", CompoundType.OXIDE, MatterState.GAS, false, new Formula.Builder().chem("nitrogen", 2).chem("oxygen", 1).build(), -100.0f, -90.86f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("phosphorus_pentoxide", "FDFEFE", CompoundType.OXIDE, MatterState.SOLID, true, new Formula.Builder().chem("phosphorus", 2).chem("oxygen", 5).build(), 340.0f, 360.0f, 0));
        register(new CompoundDefinition("rust", "87362C", CompoundType.OXIDE, MatterState.SOLID, false, new Formula.Builder().chem("iron", 2).chem("oxygen", 3).build(), ROOM_TEMPERATURE, 1565.0f, 1565.0f));
        register(new CompoundDefinition("silicon_dioxide", "F4F6F7", CompoundType.OXIDE, MatterState.SOLID, false, new Formula.Builder().chem("silicon", 1).chem("oxygen", 2).build(), ROOM_TEMPERATURE, 1713.0f, 2950.0f));
        register(new CompoundDefinition("silver_oxide", "17202A", CompoundType.OXIDE, MatterState.SOLID, false, new Formula.Builder().chem("silver", 2).chem("oxygen", 1).build(), ROOM_TEMPERATURE, 280.0f, 280.0f));
        register(new CompoundDefinition("sulfur_dioxide", "FDFEFE", CompoundType.OXIDE, MatterState.GAS, true, new Formula.Builder().chem("sulfur", 1).chem("oxygen", 2).build(), -80.0f, -72.0f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("sulfur_trioxide", "FDFEFE", CompoundType.OXIDE, MatterState.LIQUID, true, new Formula.Builder().chem("sulfur", 1).chem("oxygen", 3).build(), 10.0f, 16.9f, 44.8f));
        register(new CompoundDefinition("titanium_dioxide", "FBFCFC", CompoundType.OXIDE, MatterState.SOLID, false, new Formula.Builder().chem("titanium", 1).chem("oxygen", 2).build(), ROOM_TEMPERATURE, 1843.0f, 2972.0f));
        register(new CompoundDefinition("zinc_oxide", "FDFEFE", CompoundType.OXIDE, MatterState.SOLID, false, new Formula.Builder().chem("zinc", 1).chem("oxygen", 1).build(), ROOM_TEMPERATURE, 1975.0f, 1975.0f));

    // --- SALTS & HALIDES ---
        register(new CompoundDefinition("aluminum_chloride", "FDFEFE", CompoundType.HALIDE, MatterState.SOLID, true, new Formula.Builder().chem("aluminum", 1).chem("chlorine", 3).build(), ROOM_TEMPERATURE, 192.4f, 180.0f));
        register(new CompoundDefinition("aluminum_sulfate", "F5F5F5", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("aluminum", 2).chem("sulfate", 3).build(), ROOM_TEMPERATURE, 770.0f, 770.0f));
        register(new CompoundDefinition("ammonium_chloride", "FDFEFE", CompoundType.HALIDE, MatterState.SOLID, false, new Formula.Builder().chem("ammonium", 1).chem("chlorine", 1).build(), ROOM_TEMPERATURE, 338.0f, 520.0f));
        register(new CompoundDefinition("ammonium_nitrate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("ammonium", 1).chem("nitrate", 1).build(), ROOM_TEMPERATURE, 169.6f, 210.0f));
        register(new CompoundDefinition("ammonium_sulfate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("ammonium", 2).chem("sulfate", 1).build(), ROOM_TEMPERATURE, 235.0f, 235.0f));
        register(new CompoundDefinition("antimony_trisulfide", "2E4053", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("antimony", 2).chem("sulfur", 3).build(), ROOM_TEMPERATURE, 550.0f, 1150.0f));
        register(new CompoundDefinition("baking_soda", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("sodium", 1).chem("carbonate", 1).chem("hydrogen", 1).build(), ROOM_TEMPERATURE, 50.0f, 851.0f));
        register(new CompoundDefinition("barium_nitrate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, true, new Formula.Builder().chem("barium", 1).chem("nitrate", 2).build(), ROOM_TEMPERATURE, 592.0f, 592.0f));
        register(new CompoundDefinition("barium_phosphate", "DCDCDC", CompoundType.SALT, MatterState.SOLID, true, new Formula.Builder().chem("barium", 3).chem("phosphate", 2).build(), ROOM_TEMPERATURE, 1605.0f, 1605.0f));
        register(new CompoundDefinition("barium_sulfate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("barium", 1).chem("sulfate", 1).build(), ROOM_TEMPERATURE, 1580.0f, 1600.0f));
        register(new CompoundDefinition("cadmium_sulfide", "E67E22", CompoundType.SALT, MatterState.SOLID, true, new Formula.Builder().chem("cadmium", 1).chem("sulfur", 1).build(), ROOM_TEMPERATURE, 1750.0f, 1750.0f));
        register(new CompoundDefinition("calcium_carbide", "7B7D7D", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("calcium", 1).chem("carbon", 2).build(), ROOM_TEMPERATURE, 2160.0f, 2300.0f));
        register(new CompoundDefinition("calcium_carbonate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("calcium", 1).chem("carbonate", 1).build(), ROOM_TEMPERATURE, 825.0f, 825.0f));
        register(new CompoundDefinition("calcium_chloride", "FDFEFE", CompoundType.HALIDE, MatterState.SOLID, false, new Formula.Builder().chem("calcium", 1).chem("chlorine", 2).build(), ROOM_TEMPERATURE, 772.0f, 1935.0f));
        register(new CompoundDefinition("calcium_phosphate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("calcium", 3).chem("phosphate", 2).build(), ROOM_TEMPERATURE, 1670.0f, 1670.0f));
        register(new CompoundDefinition("calcium_sulfate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("calcium", 1).chem("sulfate", 1).build(), ROOM_TEMPERATURE, 1460.0f, 1460.0f));
        register(new CompoundDefinition("chalk", "ECF0F1", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("calcium", 1).chem("carbonate", 1).build(), ROOM_TEMPERATURE, 825.0f, 825.0f));
        register(new CompoundDefinition("cobalt_aluminate", "2874A6", CompoundType.OXIDE, MatterState.SOLID, false, new Formula.Builder().chem("cobalt", 1).chem("aluminate", 2).build(), ROOM_TEMPERATURE, 1960.0f, 1960.0f));
        register(new CompoundDefinition("copper_chloride", "117A65", CompoundType.HALIDE, MatterState.SOLID, true, new Formula.Builder().chem("copper", 1).chem("chlorine", 2).build(), ROOM_TEMPERATURE, 498.0f, 993.0f));
        register(new CompoundDefinition("copper_sulfate", "2980B9", CompoundType.SALT, MatterState.SOLID, true, new Formula.Builder().chem("copper", 1).chem("sulfate", 1).build(), ROOM_TEMPERATURE, 110.0f, 150.0f));
        register(new CompoundDefinition("gallium_arsenide", "2C3E50", CompoundType.SALT, MatterState.SOLID, true, new Formula.Builder().chem("gallium", 1).chem("arsenide", 1).build(), ROOM_TEMPERATURE, 1238.0f, 1238.0f));
        register(new CompoundDefinition("iron_carbonate", "935116", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("iron", 1).chem("carbonate", 1).build(), ROOM_TEMPERATURE, 400.0f, 400.0f));
        register(new CompoundDefinition("iron_chloride", "873600", CompoundType.HALIDE, MatterState.SOLID, true, new Formula.Builder().chem("iron", 1).chem("chlorine", 3).build(), ROOM_TEMPERATURE, 306.0f, 315.0f));
        register(new CompoundDefinition("iron_sulfate", "A9DFBF", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("iron", 1).chem("sulfate", 1).build(), ROOM_TEMPERATURE, 70.0f, 400.0f));
        register(new CompoundDefinition("lithium_chloride", "FDFEFE", CompoundType.HALIDE, MatterState.SOLID, false, new Formula.Builder().chem("lithium", 1).chem("chlorine", 1).build(), ROOM_TEMPERATURE, 605.0f, 1382.0f));
        register(new CompoundDefinition("magnesium_carbonate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("magnesium", 1).chem("carbonate", 1).build(), ROOM_TEMPERATURE, 350.0f, 350.0f));
        register(new CompoundDefinition("magnesium_chloride", "FDFEFE", CompoundType.HALIDE, MatterState.SOLID, false, new Formula.Builder().chem("magnesium", 1).chem("chlorine", 2).build(), ROOM_TEMPERATURE, 714.0f, 1412.0f));
        register(new CompoundDefinition("magnesium_sulfate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("magnesium", 1).chem("sulfate", 1).build(), ROOM_TEMPERATURE, 1124.0f, 1124.0f));
        register(new CompoundDefinition("potassium_carbonate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("potassium", 2).chem("carbonate", 1).build(), ROOM_TEMPERATURE, 891.0f, 891.0f));
        register(new CompoundDefinition("potassium_chlorate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, true, new Formula.Builder().chem("potassium", 1).chem("chlorine", 1).chem("oxygen", 3).build(), ROOM_TEMPERATURE, 356.0f, 400.0f));
        register(new CompoundDefinition("potassium_chloride", "FDFEFE", CompoundType.HALIDE, MatterState.SOLID, false, new Formula.Builder().chem("potassium", 1).chem("chlorine", 1).build(), ROOM_TEMPERATURE, 770.0f, 1420.0f));
        register(new CompoundDefinition("potassium_cyanide", "FDFEFE", CompoundType.SALT, MatterState.SOLID, true, new Formula.Builder().chem("potassium", 1).chem("cyanide", 1).build(), ROOM_TEMPERATURE, 634.5f, 1625.0f));
        register(new CompoundDefinition("potassium_feldspar", "FADBD8", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("potassium", 1).chem("aluminum", 1).chem("silicon", 3).chem("oxygen", 8).build(), ROOM_TEMPERATURE, 1200.0f, 1200.0f));
        register(new CompoundDefinition("potassium_fluoride", "FDFEFE", CompoundType.HALIDE, MatterState.SOLID, true, new Formula.Builder().chem("potassium", 1).chem("fluorine", 1).build(), ROOM_TEMPERATURE, 858.0f, 1502.0f));
        register(new CompoundDefinition("potassium_iodide", "FDFEFE", CompoundType.HALIDE, MatterState.SOLID, false, new Formula.Builder().chem("potassium", 1).chem("iodine", 1).build(), ROOM_TEMPERATURE, 681.0f, 1330.0f));
        register(new CompoundDefinition("potassium_nitrate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("potassium", 1).chem("nitrate", 1).build(), ROOM_TEMPERATURE, 334.0f, 400.0f));
        register(new CompoundDefinition("potassium_perchlorate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, true, new Formula.Builder().chem("potassium", 1).chem("perchlorate", 1).build(), ROOM_TEMPERATURE, 525.0f, 600.0f));
        register(new CompoundDefinition("potassium_permanganate", "512E5F", CompoundType.SALT, MatterState.SOLID, true, new Formula.Builder().chem("potassium", 1).chem("manganese", 1).chem("oxygen", 4).build(), ROOM_TEMPERATURE, 240.0f, 240.0f));
        register(new CompoundDefinition("silver_bromide", "F9E79F", CompoundType.HALIDE, MatterState.SOLID, false, new Formula.Builder().chem("silver", 1).chem("bromine", 1).build(), ROOM_TEMPERATURE, 432.0f, 1502.0f));
        register(new CompoundDefinition("silver_chloride", "FDFEFE", CompoundType.HALIDE, MatterState.SOLID, false, new Formula.Builder().chem("silver", 1).chem("chlorine", 1).build(), ROOM_TEMPERATURE, 455.0f, 1547.0f));
        register(new CompoundDefinition("silver_nitrate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, true, new Formula.Builder().chem("silver", 1).chem("nitrate", 1).build(), ROOM_TEMPERATURE, 212.0f, 440.0f));
        register(new CompoundDefinition("sodium_carbonate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("sodium", 2).chem("carbonate", 1).build(), ROOM_TEMPERATURE, 851.0f, 1600.0f));
        register(new CompoundDefinition("sodium_chloride", "FDFEFE", CompoundType.HALIDE, MatterState.SOLID, false, new Formula.Builder().chem("sodium", 1).chem("chlorine", 1).build(), ROOM_TEMPERATURE, 801.0f, 1465.0f));
        register(new CompoundDefinition("sodium_fluoride", "FDFEFE", CompoundType.HALIDE, MatterState.SOLID, true, new Formula.Builder().chem("sodium", 1).chem("fluorine", 1).build(), ROOM_TEMPERATURE, 993.0f, 1704.0f));
        register(new CompoundDefinition("sodium_hypochlorite", "F9F9F9", CompoundType.SALT, MatterState.LIQUID, true, new Formula.Builder().chem("sodium", 1).chem("chlorine", 1).chem("oxygen", 1).build(), 10.0f, 18.0f, 101.0f));
        register(new CompoundDefinition("sodium_phosphate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("sodium", 3).chem("phosphate", 1).build(), ROOM_TEMPERATURE, 158.0f, 158.0f));
        register(new CompoundDefinition("sodium_silicate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("sodium", 2).chem("silicate", 1).build(), ROOM_TEMPERATURE, 1088.0f, 1088.0f));
        register(new CompoundDefinition("sodium_sulfate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("sodium", 2).chem("sulfate", 1).build(), ROOM_TEMPERATURE, 884.0f, 1429.0f));
        register(new CompoundDefinition("strontium_nitrate", "FDFEFE", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("strontium", 1).chem("nitrate", 2).build(), ROOM_TEMPERATURE, 570.0f, 645.0f));
        register(new CompoundDefinition("silicon_carbide", "1C2833", CompoundType.SALT, MatterState.SOLID, false, new Formula.Builder().chem("silicon", 1).chem("carbon", 1).build(), ROOM_TEMPERATURE, 2730.0f, 2730.0f));

    // --- ORGANICS ---
        register(new CompoundDefinition("acetone", "FDFEFE", CompoundType.ORGANIC, MatterState.LIQUID, false, new Formula.Builder().chem("carbon", 3).chem("hydrogen", 6).chem("oxygen", 1).build(), -100.0f, -94.7f, 56.05f));
        register(new CompoundDefinition("acetylene", "FDFEFE", CompoundType.ORGANIC, MatterState.GAS, true, new Formula.Builder().chem("carbon", 2).chem("hydrogen", 2).build(), -90.0f, -80.8f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("albumin", "FDFEFE", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 6).chem("hydrogen", 12).chem("nitrogen", 2).chem("oxygen", 3).build(), ROOM_TEMPERATURE, 60.0f, 60.0f));
        register(new CompoundDefinition("aspirin", "FDFEFE", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 9).chem("hydrogen", 8).chem("oxygen", 4).build(), ROOM_TEMPERATURE, 135.0f, 140.0f));
        register(new CompoundDefinition("benzene", "FDFEFE", CompoundType.ORGANIC, MatterState.LIQUID, true, new Formula.Builder().chem("carbon", 6).chem("hydrogen", 6).build(), 0.0f, 5.5f, 80.1f));
        register(new CompoundDefinition("butane", "FDFEFE", CompoundType.ORGANIC, MatterState.GAS, false, new Formula.Builder().chem("carbon", 4).chem("hydrogen", 10).build(), -145.0f, -138.4f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("caffeine", "FDFEFE", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 8).chem("hydrogen", 10).chem("nitrogen", 4).chem("oxygen", 2).build(), ROOM_TEMPERATURE, 235.0f, 235.0f));
        register(new CompoundDefinition("carotene", "E67E22", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 40).chem("hydrogen", 56).build(), ROOM_TEMPERATURE, 180.0f, 180.0f));
        register(new CompoundDefinition("cellulose", "F0F4C3", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 6).chem("hydrogen", 10).chem("oxygen", 5).build(), ROOM_TEMPERATURE, 260.0f, 500.0f));
        register(new CompoundDefinition("chloroform", "FDFEFE", CompoundType.ORGANIC, MatterState.LIQUID, true, new Formula.Builder().chem("carbon", 1).chem("hydrogen", 1).chem("chlorine", 3).build(), -70.0f, -63.5f, 61.2f));
        register(new CompoundDefinition("chlorophyll", "1E8449", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 55).chem("hydrogen", 72).chem("magnesium", 1).chem("nitrogen", 4).chem("oxygen", 5).build(), ROOM_TEMPERATURE, 150.0f, 200.0f));
        register(new CompoundDefinition("collagen", "FDFEFE", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 2).chem("hydrogen", 3).chem("nitrogen", 1).chem("oxygen", 1).build(), ROOM_TEMPERATURE, 300.0f, 300.0f));
        register(new CompoundDefinition("ethanol", "FDFEFE", CompoundType.ORGANIC, MatterState.LIQUID, false, new Formula.Builder().chem("carbon", 2).chem("hydrogen", 6).chem("oxygen", 1).build(), -120.0f, -114.1f, 78.37f));
        register(new CompoundDefinition("ethylene", "FDFEFE", CompoundType.ORGANIC, MatterState.GAS, false, new Formula.Builder().chem("carbon", 2).chem("hydrogen", 4).build(), -175.0f, -169.2f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("fructose", "FDFEFE", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 6).chem("hydrogen", 12).chem("oxygen", 6).build(), ROOM_TEMPERATURE, 103.0f, 103.0f));
        register(new CompoundDefinition("glucose", "FDFEFE", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 6).chem("hydrogen", 12).chem("oxygen", 6).build(), ROOM_TEMPERATURE, 146.0f, 527.0f));
        register(new CompoundDefinition("glycerin", "FDFEFE", CompoundType.ORGANIC, MatterState.LIQUID, false, new Formula.Builder().chem("carbon", 3).chem("hydrogen", 8).chem("oxygen", 3).build(), 10.0f, 17.8f, 290.0f));
        register(new CompoundDefinition("hydrogen_sulfide", "FDFEFE", CompoundType.ORGANIC, MatterState.GAS, true, new Formula.Builder().chem("hydrogen", 2).chem("sulfur", 1).build(), -95.0f, -85.5f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("isopropanol", "FDFEFE", CompoundType.ORGANIC, MatterState.LIQUID, false, new Formula.Builder().chem("carbon", 3).chem("hydrogen", 8).chem("oxygen", 1).build(), -95.0f, -89.0f, 82.6f));
        register(new CompoundDefinition("keratin", "FDFEFE", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 30).chem("hydrogen", 46).chem("nitrogen", 10).chem("oxygen", 12).chem("sulfur", 1).build(), ROOM_TEMPERATURE, 200.0f, 200.0f));
        register(new CompoundDefinition("lactose", "FDFEFE", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 12).chem("hydrogen", 22).chem("oxygen", 11).build(), ROOM_TEMPERATURE, 202.0f, 202.0f));
        register(new CompoundDefinition("lignin", "6E4C1E", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 10).chem("hydrogen", 12).chem("oxygen", 3).build(), ROOM_TEMPERATURE, 170.0f, 170.0f));
        register(new CompoundDefinition("lycopene", "C0392B", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 40).chem("hydrogen", 56).build(), ROOM_TEMPERATURE, 172.0f, 172.0f));
        register(new CompoundDefinition("methane", "FDFEFE", CompoundType.ORGANIC, MatterState.GAS, false, new Formula.Builder().chem("carbon", 1).chem("hydrogen", 4).build(), -190.0f, -182.5f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("methanol", "FDFEFE", CompoundType.ORGANIC, MatterState.LIQUID, true, new Formula.Builder().chem("carbon", 1).chem("hydrogen", 4).chem("oxygen", 1).build(), -105.0f, -97.6f, 64.7f));
        register(new CompoundDefinition("nitrocellulose", "FDFEFE", CompoundType.ORGANIC, MatterState.SOLID, true, new Formula.Builder().chem("carbon", 6).chem("hydrogen", 8).chem("nitrogen", 2).chem("oxygen", 9).build(), ROOM_TEMPERATURE, 160.0f, 170.0f));
        register(new CompoundDefinition("phosphine", "FDFEFE", CompoundType.ORGANIC, MatterState.GAS, true, new Formula.Builder().chem("phosphorus", 1).chem("hydrogen", 3).build(), -140.0f, -132.8f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("propane", "FDFEFE", CompoundType.ORGANIC, MatterState.GAS, false, new Formula.Builder().chem("carbon", 3).chem("hydrogen", 8).build(), -195.0f, -187.7f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("silane", "FDFEFE", CompoundType.ORGANIC, MatterState.GAS, true, new Formula.Builder().chem("silicon", 1).chem("hydrogen", 4).build(), -195.0f, -185.0f, ROOM_TEMPERATURE));
        register(new CompoundDefinition("starch", "FDFEFE", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 6).chem("hydrogen", 10).chem("oxygen", 5).build(), ROOM_TEMPERATURE, 200.0f, 200.0f));
        register(new CompoundDefinition("sucrose", "FDFEFE", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 12).chem("hydrogen", 22).chem("oxygen", 11).build(), ROOM_TEMPERATURE, 186.0f, 186.0f));
        register(new CompoundDefinition("trinitrotoluene", "F7DC6F", CompoundType.ORGANIC, MatterState.SOLID, true, new Formula.Builder().chem("carbon", 7).chem("hydrogen", 5).chem("nitrogen", 3).chem("oxygen", 6).build(), ROOM_TEMPERATURE, 80.35f, 240.0f));
        register(new CompoundDefinition("urea", "FDFEFE", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 1).chem("hydrogen", 4).chem("nitrogen", 2).chem("oxygen", 1).build(), ROOM_TEMPERATURE, 133.0f, 133.0f));
        register(new CompoundDefinition("vitamin_a", "F1C40F", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 20).chem("hydrogen", 30).chem("oxygen", 1).build(), ROOM_TEMPERATURE, 62.0f, 120.0f));
        register(new CompoundDefinition("isoprene", "E8F1D4", CompoundType.ORGANIC, MatterState.LIQUID, false, new Formula.Builder().chem("carbon", 5).chem("hydrogen", 8).build(), -146, ROOM_TEMPERATURE, 34f));
        register(new CompoundDefinition("quinine", "9DFFFF", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 20).chem("hydrogen", 24).chem("nitrogen", 2).chem("oxygen", 2).build(), ROOM_TEMPERATURE, 175, 462));
        register(new CompoundDefinition("catechin", "704214", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 15, "hydrogen", 14, "oxygen", 6).build(), ROOM_TEMPERATURE, 214, 630));
        register(new CompoundDefinition("dimethyltryptamine", "F0EAD6", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 12, "hydrogen", 16, "nitrogen", 2).build(), ROOM_TEMPERATURE, 40, 160));

    // --- ALLOYS ---
        register(new CompoundDefinition("amalgam", "D5DBDB", CompoundType.ALLOY, MatterState.LIQUID, true, new Formula.Builder().chem("mercury", 1).chem("silver", 1).build(), -45.0f, -38.0f, 350.0f));
        register(new CompoundDefinition("bronze", "A67C52", CompoundType.ALLOY, MatterState.SOLID, false, new Formula.Builder().chem("copper", 9).chem("tin", 1).build(), ROOM_TEMPERATURE, 913.0f, 2300.0f));
        register(new CompoundDefinition("invar", "AAB7B8", CompoundType.ALLOY, MatterState.SOLID, false, new Formula.Builder().chem("iron", 64).chem("nickel", 36).build(), ROOM_TEMPERATURE, 1425.0f, 2800.0f));
        register(new CompoundDefinition("magnalium", "E5E7E9", CompoundType.ALLOY, MatterState.SOLID, false, new Formula.Builder().chem("aluminum", 95).chem("magnesium", 5).build(), ROOM_TEMPERATURE, 600.0f, 2400.0f));
        register(new CompoundDefinition("nichrome", "5D6D7E", CompoundType.ALLOY, MatterState.SOLID, false, new Formula.Builder().chem("nickel", 8).chem("chromium", 2).build(), ROOM_TEMPERATURE, 1400.0f, 2800.0f));
        register(new CompoundDefinition("pewter", "99A3A4", CompoundType.ALLOY, MatterState.SOLID, false, new Formula.Builder().chem("tin", 9).chem("antimony", 1).build(), ROOM_TEMPERATURE, 170.0f, 230.0f));
        register(new CompoundDefinition("solder", "B2BABB", CompoundType.ALLOY, MatterState.SOLID, false, new Formula.Builder().chem("tin", 6).chem("lead", 4).build(), ROOM_TEMPERATURE, 183.0f, 1740.0f));
        register(new CompoundDefinition("stainless_steel", "BDC3C7", CompoundType.ALLOY, MatterState.SOLID, false, new Formula.Builder().chem("iron", 74).chem("chromium", 18).chem("nickel", 8).build(), ROOM_TEMPERATURE, 1400.0f, 2800.0f));
        register(new CompoundDefinition("steel", "808B96", CompoundType.ALLOY, MatterState.SOLID, false, new Formula.Builder().chem("iron", 99).chem("carbon", 1).build(), ROOM_TEMPERATURE, 1510.0f, 3000.0f));

        register(new CompoundDefinition("benzaldehyde", "F9E79F", CompoundType.ORGANIC, MatterState.LIQUID, true, new Formula.Builder().chem("carbon", 7, "hydrogen", 6, "oxygen", 1).build(), -26.0f, ROOM_TEMPERATURE, 178.1f));
        register(new CompoundDefinition("graphite", "383E42", CompoundType.ORGANIC, MatterState.SOLID, false, new Formula.Builder().chem("carbon", 4).build(),  ROOM_TEMPERATURE, 3600.0f, 4000.0f));

        register(new CompoundDefinition("pelargonidin", "D22B2B", CompoundType.ORGANIC, MatterState.SOLID, false,
                new Formula.Builder()
                        .chem("carbon", 15)
                        .chem("hydrogen", 11)
                        .chem("oxygen", 5)
                        .build(),
                ROOM_TEMPERATURE, 350.0f, 600.0f));

        register(new CompoundDefinition("quercetin", "D4AF37", CompoundType.ORGANIC, MatterState.SOLID, false,
                new Formula.Builder()
                        .chem("carbon", 15)
                        .chem("hydrogen", 10)
                        .chem("oxygen", 7)
                        .build(),
                ROOM_TEMPERATURE, 316.0f, 500.0f));

        register(new CompoundDefinition("saponin", "F5F5DC", CompoundType.ORGANIC, MatterState.SOLID, false,
                new Formula.Builder()
                        .chem("carbon", 27)
                        .chem("hydrogen", 44)
                        .chem("oxygen", 3)
                        .build(),
                ROOM_TEMPERATURE, 200.0f, 450.0f));

        register(new CompoundDefinition("high_tannic_acid", "4B3621", CompoundType.ACID, MatterState.SOLID, false,
                new Formula.Builder()
                        .chem("carbon", 76)
                        .chem("hydrogen", 52)
                        .chem("oxygen", 46)
                        .build(),
                ROOM_TEMPERATURE, 210.0f, 500.0f));

        CompoundRegistryEvent.EVENT.invoker().register(this);

        registrar.register(COMPOUND_ITEMS);
    }

    @Override
    public @Nullable RegistrySupplier<Item> getSupplier(String name) {
        return NAME_TO_SUPPLIER.get(name);
    }

    @Override
    public @Nullable CompoundItem get(String name) {
        RegistrySupplier<Item> supplier = getSupplier(name);
        if(supplier == null) return null;
        if(supplier instanceof CompoundItem compoundItem) return compoundItem;
        return null;
    }

    @Override
    public EnumMap<CompoundType, List<RegistrySupplier<Item>>> getCompounds() {
        return COMPOUNDS;
    }


    @NotNull
    public List<RegistrySupplier<Item>> getCompoundsOfType(CompoundType type) {
        return COMPOUNDS.getOrDefault(type, new  ArrayList<>());
    }

    public RegistrySupplier<Item> register(CompoundDefinition definition) {
        RegistrySupplier<Item> supplier = COMPOUND_ITEMS.register(definition.getName(), () -> new CompoundItem(new Item.Properties(), definition));
        COMPOUNDS.computeIfAbsent(definition.getCompoundType(), type -> new ArrayList<>()).add(supplier);
        NAME_TO_SUPPLIER.put(definition.getName(), supplier);
        SolidsRegistry.registerCompound(definition);
        LiquidsRegistry.registerFluid(definition);
        GasesRegistry.registerGas(definition);
        return supplier;
    }

}
