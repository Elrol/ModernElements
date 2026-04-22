package dev.elrol.arrow.modernelements.libs;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.resources.ResourceLocation;

import java.io.File;

public class MEConstants {

    public static final String MOD_ID = "modernelements";

    public static final File chemDir = new File("data/modernlements/chemicals/");

    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    public static String makeID(String id) {
        return MOD_ID + ":" + id;
    }

    public static ResourceLocation makeResourceLocation(String id) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, id);
    }

    public static final float ABSOLUTE_ZERO = -273.15f;
    public static final float ROOM_TEMPERATURE = 25.0f;
    public static final float STP_TEMP = 0.0f;
    public static final float WATER_FREEZING = 0.0f;
    public static final float WATER_BOILING = 100.0f;
    public static final float BODY_TEMPERATURE = 37.0f;
    public static final float LAVA_TEMP_MIN = 700.0f;
    public static final float DRY_ICE_SUBLIMATION = -78.5f;
    public static final float LIQUID_NITROGEN = -195.79f;
    public static final float LIQUID_HELIUM = -268.93f;
    public static final float IRON_MELTING = 1538.0f;

    public static boolean isCryogenic(float temp) { return temp <= -150.0f; }
    public static boolean isVolatile(float boilingPoint) { return boilingPoint <= ROOM_TEMPERATURE; }
}
