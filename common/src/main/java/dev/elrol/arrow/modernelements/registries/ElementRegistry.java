package dev.elrol.arrow.modernelements.registries;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import dev.elrol.arrow.modernelements.api.events.ElementRegistryEvent;
import dev.elrol.arrow.modernelements.api.registries.IElementRegistry;
import dev.elrol.arrow.modernelements.data.ElementDefinition;
import dev.elrol.arrow.modernelements.data.MatterState;
import dev.elrol.arrow.modernelements.data.ModRegistrar;
import dev.elrol.arrow.modernelements.items.ElementItem;
import dev.elrol.arrow.modernelements.libs.MEConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public class ElementRegistry implements IElementRegistry {

    public final DeferredRegister<Item> ELEMENT_ITEMS = DeferredRegister.create(MEConstants.MOD_ID, Registries.ITEM);
    public final Map<Integer, RegistrySupplier<Item>> ELEMENTS = new HashMap<>();
    public final Map<String, Integer> NAMED_ATOMIC_NUMBERS = new HashMap<>();

    public RegistrySupplier<Item> getSupplier(String name) {
        if(!NAMED_ATOMIC_NUMBERS.containsKey(name)) return null;
        return getSupplier(NAMED_ATOMIC_NUMBERS.get(name));
    }

    @Nullable
    public RegistrySupplier<Item> getSupplier(int atomicNumber) {
        return ELEMENTS.getOrDefault(atomicNumber, null);
    }

    @Nullable
    public ElementItem get(String name) {
        if(!NAMED_ATOMIC_NUMBERS.containsKey(name)) return null;
        return get(NAMED_ATOMIC_NUMBERS.get(name));
    }

    @Nullable
    public ElementItem get(int atomicNumber) {
        RegistrySupplier<Item> supplier = getSupplier(atomicNumber);
        if(supplier == null) return null;
        if(supplier.get() instanceof ElementItem element) {
            return element;
        }
        return null;
    }

    @Override
    public @NotNull Map<Integer, RegistrySupplier<Item>> getElements() {
        return ELEMENTS;
    }

    public void init(ModRegistrar registrar) {
        registerItem("hydrogen",      "#E1F5FE", "H",     1,   1.008f,   MatterState.GAS,      -259.16f, -252.87f, MEConstants.ROOM_TEMPERATURE,    false);
        registerItem("helium",        "#F3E5F5", "He",    2,   4.0026f,  MatterState.GAS,      -272.20f, -268.93f, MEConstants.ROOM_TEMPERATURE,    false);
        registerItem("lithium",       "#D1D1D1", "Li",    3,   6.94f,    MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    180.50f,  1342.0f,  false);
        registerItem("beryllium",     "#E1E4E6", "Be",    4,   9.0122f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1287.0f,  2469.0f,  true);
        registerItem("boron",         "#303030", "B",     5,   10.81f,   MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    2076.0f,  3927.0f,  false);
        registerItem("carbon",        "#1C1C1C", "C",     6,   12.011f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    3550.0f,  4827.0f,  false);
        registerItem("nitrogen",      "#E8EAF6", "N",     7,   14.007f,  MatterState.GAS,      -210.00f, -195.79f, MEConstants.ROOM_TEMPERATURE,    false);
        registerItem("oxygen",        "#E3F2FD", "O",     8,   15.999f,  MatterState.GAS,      -218.79f, -182.95f, MEConstants.ROOM_TEMPERATURE,    false);
        registerItem("fluorine",      "#FFFDE7", "F",     9,   18.998f,  MatterState.GAS,      -219.67f, -188.11f, MEConstants.ROOM_TEMPERATURE,    true);
        registerItem("neon",          "#FBE9E7", "Ne",    10,  20.180f,  MatterState.GAS,      -248.59f, -246.08f, MEConstants.ROOM_TEMPERATURE,    false);
        registerItem("sodium",        "#E0E0E0", "Na",    11,  22.990f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    97.79f,   882.8f,   false);
        registerItem("magnesium",     "#D5D8DB", "Mg",    12,  24.305f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    650.0f,   1090.0f,  false);

        registerItem("aluminum",      "#D1D7DA", "Al",    13,  26.982f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    660.32f,  2470.0f,  false);
        registerItem("silicon",       "#4E575E", "Si",    14,  28.085f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1414.0f,  3265.0f,  false);
        registerItem("phosphorus",    "#E91E63", "P",     15,  30.974f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    44.15f,   280.5f,   true);
        registerItem("sulfur",        "#FFEE58", "S",     16,  32.06f,   MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    115.21f,  444.6f,   false);
        registerItem("chlorine",      "#DCEDC8", "Cl",    17,  35.45f,   MatterState.GAS,      -101.5f,  -34.04f,  MEConstants.ROOM_TEMPERATURE,    true);
        registerItem("argon",         "#ECEFF1", "Ar",    18,  39.948f,  MatterState.GAS,      -189.34f, -185.85f, MEConstants.ROOM_TEMPERATURE,    false);
        registerItem("potassium",     "#BDBDBD", "K",     19,  39.098f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    63.5f,    759.0f,   false);
        registerItem("calcium",       "#EFEBE9", "Ca",    20,  40.078f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    842.0f,   1484.0f,  false);
        registerItem("scandium",      "#E0E0E0", "Sc",    21,  44.956f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1541.0f,  2836.0f,  false);
        registerItem("titanium",      "#BFC2C7", "Ti",    22,  47.867f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1668.0f,  3287.0f,  false);
        registerItem("vanadium",      "#A6A6AB", "V",     23,  50.942f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1910.0f,  3407.0f,  false);
        registerItem("chromium",      "#D1D1D1", "Cr",    24,  51.996f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1907.0f,  2671.0f,  false);
        registerItem("manganese",     "#D7CCC8", "Mn",    25,  54.938f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1246.0f,  2061.0f,  false);
        registerItem("iron",          "#A19D94", "Fe",    26,  55.845f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1538.0f,  2862.0f,  false);
        registerItem("cobalt",        "#9FA8DA", "Co",    27,  58.933f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1495.0f,  2927.0f,  false);
        registerItem("nickel",        "#E0E0D6", "Ni",    28,  58.693f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1455.0f,  2913.0f,  false);
        registerItem("copper",        "#B87333", "Cu",    29,  63.546f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1084.62f, 2562.0f,  false);
        registerItem("zinc",          "#BAC4C8", "Zn",    30,  65.38f,   MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    419.53f,  907.0f,   false);
        registerItem("gallium",       "#9E9E9E", "Ga",    31,  69.723f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    29.76f,   2204.0f,  false);
        registerItem("germanium",     "#CFD8DC", "Ge",    32,  72.63f,   MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    938.25f,  2833.0f,  false);
        registerItem("arsenic",       "#455A64", "As",    33,  74.922f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    817.0f,   614.0f,   true);
        registerItem("selenium",      "#212121", "Se",    34,  78.971f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    221.0f,   685.0f,   true);
        registerItem("bromine",       "#5D4037", "Br",    35,  79.904f,  MatterState.LIQUID,   -7.20f,   58.8f,    200.0f,   true); // Liquid at RT
        registerItem("krypton",       "#E1F5FE", "Kr",    36,  83.798f,  MatterState.GAS,      -157.36f, -153.22f, MEConstants.ROOM_TEMPERATURE,    false);
        registerItem("rubidium",      "#E0E0E0", "Rb",    37,  85.468f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    39.30f,   688.0f,   false);
        registerItem("strontium",     "#F5F5F5", "Sr",    38,  87.62f,   MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    777.0f,   1382.0f,  false);
        registerItem("yttrium",       "#CFD8DC", "Y",     39,  88.906f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1526.0f,  3336.0f,  false);
        registerItem("zirconium",     "#B0BEC5", "Zr",    40,  91.224f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1855.0f,  4409.0f,  false);
        registerItem("niobium",       "#78909C", "Nb",    41,  92.906f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    2477.0f,  4744.0f,  false);
        registerItem("molybdenum",    "#90A4AE", "Mo",    42,  95.95f,   MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    2623.0f,  4639.0f,  false);
        registerItem("technetium",    "#78909C", "Tc",    43,  98.0f,    MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    2157.0f,  4265.0f,  true);
        registerItem("ruthenium",     "#546E7A", "Ru",    44,  101.07f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    2334.0f,  4150.0f,  false);
        registerItem("rhodium",       "#B0BEC5", "Rh",    45,  102.91f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1964.0f,  3695.0f,  false);
        registerItem("palladium",     "#CED7DB", "Pd",    46,  106.42f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1554.9f,  2963.0f,  false);
        registerItem("silver",        "#E3E4E5", "Ag",    47,  107.87f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    961.78f,  2162.0f,  false);
        registerItem("cadmium",       "#BDBDBD", "Cd",    48,  112.41f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    321.07f,  767.0f,   true);
        registerItem("indium",        "#C5C9CB", "In",    49,  114.82f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    156.6f,   2072.0f,  false);
        registerItem("tin",           "#A5A9AB", "Sn",    50,  118.71f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    231.93f,  2602.0f,  false);
        registerItem("antimony",      "#8E9194", "Sb",    51,  121.76f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    630.63f,  1587.0f,  true);
        registerItem("tellurium",     "#9E9E9E", "Te",    52,  127.60f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    449.51f,  988.0f,   true);
        registerItem("iodine",        "#212121", "I",     53,  126.90f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    113.7f,   184.3f,   false);
        registerItem("xenon",         "#ECEFF1", "Xe",    54,  131.29f,  MatterState.GAS,      -111.7f,  -108.12f, MEConstants.ROOM_TEMPERATURE,    false);
        registerItem("cesium",        "#E3E1D3", "Cs",    55,  132.91f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    28.44f,   671.0f,   false);
        registerItem("barium",        "#CFD8DC", "Ba",    56,  137.33f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    727.0f,   1897.0f,  false);
        registerItem("lanthanum",     "#E0E0E0", "La",    57,  138.91f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    925.0f,   3464.0f,  false);
        registerItem("cerium",        "#D1D1D1", "Ce",    58,  140.12f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    795.0f,   3443.0f,  false);
        registerItem("praseodymium",  "#C5C5C5", "Pr",    59,  140.91f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    935.0f,   3525.0f,  false);
        registerItem("neodymium",     "#BDBDBD", "Nd",    60,  144.24f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1024.0f,  3074.0f,  false);
        registerItem("promethium",    "#AFAFAF", "Pm",    61,  145.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    1042.0f,  3000.0f,  true);
        registerItem("samarium",      "#9E9E9E", "Sm",    62,  150.36f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1072.0f,  1794.0f,  false);
        registerItem("europium",      "#D1D1D1", "Eu",    63,  151.96f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    822.0f,   1527.0f,  false);
        registerItem("gadolinium",    "#E0E0E0", "Gd",    64,  157.25f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1313.0f,  3273.0f,  false);
        registerItem("terbium",       "#D5D5D5", "Tb",    65,  158.93f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1356.0f,  3230.0f,  false);
        registerItem("dysprosium",    "#CCCCCC", "Dy",    66,  162.50f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1407.0f,  2567.0f,  false);
        registerItem("holmium",       "#C2C2C2", "Ho",    67,  164.93f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1470.0f,  2700.0f,  false);
        registerItem("erbium",        "#BDBDBD", "Er",    68,  167.26f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1529.0f,  2868.0f,  false);
        registerItem("thulium",       "#B8B8B8", "Tm",    69,  168.93f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1545.0f,  1950.0f,  false);
        registerItem("ytterbium",     "#B2B2B2", "Yb",    70,  173.05f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    824.0f,   1196.0f,  false);
        registerItem("lutetium",      "#ADADAD", "Lu",    71,  174.97f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1663.0f,  3402.0f,  false);
        registerItem("hafnium",       "#9E9E9E", "Hf",    72,  178.49f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    2233.0f,  4603.0f,  false);
        registerItem("tantalum",      "#78909C", "Ta",    73,  180.95f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    3017.0f,  5458.0f,  false);
        registerItem("tungsten",      "#455A64", "W",     74,  183.84f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    3422.0f,  5555.0f,  false);
        registerItem("rhenium",       "#707070", "Re",    75,  186.21f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    3186.0f,  5596.0f,  false);
        registerItem("osmium",        "#B0BEC5", "Os",    76,  190.23f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    3033.0f,  5012.0f,  false);
        registerItem("iridium",       "#ECEFF1", "Ir",    77,  192.22f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    2446.0f,  4428.0f,  false);
        registerItem("platinum",      "#D1D1D1", "Pt",    78,  195.08f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1768.3f,  3825.0f,  false);
        registerItem("gold",          "#FFD700", "Au",    79,  196.97f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    1064.18f, 2856.0f,  false);
        registerItem("mercury",       "#BDBDBD", "Hg",    80,  200.59f,  MatterState.LIQUID,   -38.83f,  356.73f,  800.0f,   true); // Liquid at RT
        registerItem("thallium",      "#A5A5A5", "Tl",    81,  204.38f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    304.0f,   1473.0f,  true);
        registerItem("lead",          "#546E7A", "Pb",    82,  207.2f,   MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    327.46f,  1749.0f,  true);
        registerItem("bismuth",       "#EEEEEE", "Bi",    83,  208.98f,  MatterState.SOLID,    MEConstants.ROOM_TEMPERATURE,    271.3f,   1564.0f,  false);
        registerItem("polonium",      "#424242", "Po",    84,  209.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    254.0f,   962.0f,   true);
        registerItem("astatine",      "#212121", "At",    85,  210.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    302.0f,   337.0f,   true);
        registerItem("radon",         "#ECEFF1", "Rn",    86,  222.0f,   MatterState.UNSTABLE, -71.0f,   -61.7f,   MEConstants.ROOM_TEMPERATURE,    true);
        registerItem("francium",      "#BDBDBD", "Fr",    87,  223.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    27.0f,    677.0f,   true);
        registerItem("radium",        "#EEEEEE", "Ra",    88,  226.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    700.0f,   1737.0f,  true);
        registerItem("actinium",      "#CED4D9", "Ac",    89,  227.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    1050.0f,  3198.0f,  true);
        registerItem("thorium",       "#C0C2C4", "Th",    90,  232.04f,  MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    1750.0f,  4788.0f,  true);
        registerItem("protactinium",  "#B0B3B5", "Pa",    91,  231.04f,  MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    1568.0f,  4027.0f,  true);
        registerItem("uranium",       "#5E6063", "U",     92,  238.03f,  MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    1132.2f,  4131.0f,  true);
        registerItem("neptunium",     "#545759", "Np",    93,  237.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    639.0f,   3902.0f,  true);
        registerItem("plutonium",     "#A0A2A5", "Pu",    94,  244.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    639.4f,   3228.0f,  true);
        registerItem("americium",     "#D1D1D1", "Am",    95,  243.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    1176.0f,  2607.0f,  true);
        registerItem("curium",        "#C5C5C5", "Cm",    96,  247.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    1345.0f,  3110.0f,  true);
        registerItem("berkelium",     "#BDBDBD", "Bk",    97,  247.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    986.0f,   2627.0f,  true);
        registerItem("californium",   "#AFAFAF", "Cf",    98,  251.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    900.0f,   1470.0f,  true);
        registerItem("einsteinium",   "#9E9E9E", "Es",    99,  252.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    860.0f,   996.0f,   true);
        registerItem("fermium",       "#8E8E8E", "Fm",    100, 257.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    1527.0f,  2000.0f,  true);
        registerItem("mendelevium",   "#828282", "Md",    101, 258.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    827.0f,   1100.0f,  true);
        registerItem("nobelium",      "#757575", "No",    102, 259.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    827.0f,   1100.0f,  true);
        registerItem("lawrencium",    "#696969", "Lr",    103, 262.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    1627.0f,  2200.0f,  true);
        registerItem("rutherfordium", "#5C5C5C", "Rf",    104, 267.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    2100.0f,  5500.0f,  true);
        registerItem("dubnium",       "#545454", "Db",    105, 270.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    2300.0f,  5500.0f,  true);
        registerItem("seaborgium",    "#4D4D4D", "Sg",    106, 271.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    2300.0f,  5500.0f,  true);
        registerItem("bohrium",       "#454545", "Bh",    107, 270.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    2500.0f,  5800.0f,  true);
        registerItem("hassium",       "#3D3D3D", "Hs",    108, 277.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    2700.0f,  6000.0f,  true);
        registerItem("meitnerium",    "#363636", "Mt",    109, 278.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    2800.0f,  6200.0f,  true);
        registerItem("darmstadtium",  "#2E2E2E", "Ds",    110, 281.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    2900.0f,  6500.0f,  true);
        registerItem("roentgenium",   "#262626", "Rg",    111, 282.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    3000.0f,  6800.0f,  true);
        registerItem("copernicium",   "#1C1C1C", "Cn",    112, 285.0f,   MatterState.UNSTABLE, 5.0f,     10.0f,    67.0f,    true);
        registerItem("nihonium",      "#141414", "Nh",    113, 286.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    430.0f,   1100.0f,  true);
        registerItem("flerovium",     "#0F0F0F", "Fl",    114, 289.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    70.0f,    150.0f,   true);
        registerItem("moscovium",     "#0A0A0A", "Mc",    115, 290.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    400.0f,   1100.0f,  true);
        registerItem("livermorium",   "#050505", "Lv",    116, 293.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    400.0f,   800.0f,   true);
        registerItem("tennessine",    "#030303", "Ts",    117, 294.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    400.0f,   550.0f,   true);
        registerItem("oganesson",     "#000000", "Og",    118, 294.0f,   MatterState.UNSTABLE, MEConstants.ROOM_TEMPERATURE,    50.0f,    80.0f,    true);

        registrar.register(ELEMENT_ITEMS);
        ElementRegistryEvent.EVENT.invoker().register(this);
    }

    public void registerItem(String id, String color, String symbol, int atomicNumber, float molecularWeight, MatterState state, float freezingPoint, float meltingPoint, float boilingPoint, boolean isToxic) {
        ElementDefinition definition = new ElementDefinition(id, color, symbol, atomicNumber, molecularWeight, state, freezingPoint, meltingPoint, boilingPoint, isToxic);
        RegistrySupplier<Item> item = ELEMENT_ITEMS.register(id, () -> new ElementItem(new Item.Properties(), definition));
        ELEMENTS.put(atomicNumber, item);
        NAMED_ATOMIC_NUMBERS.put(id, atomicNumber);
        SolidsRegistry.registerElement(definition);
        LiquidsRegistry.registerFluid(definition);
        GasesRegistry.registerGas(definition);
    }

}
