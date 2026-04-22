package dev.elrol.arrow.modernelements.libs;

import com.mojang.logging.LogUtils;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.level.material.MapColor;
import org.slf4j.Logger;

import java.awt.*;

public class ColorUtils {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static int getAtomicColor(int atomicNumber) {
        float hue = (atomicNumber * 137.5f) % 360;
        return Color.HSBtoRGB(hue / 360f, 0.85f, 0.9f);
    }

    public static int getCompoundColor(String formula) {
        int hash = formula.hashCode();
        float hue = (Math.abs(hash) * 137.5f) % 360;
        return Color.HSBtoRGB(hue / 360f, 0.65f, 0.75f);
    }

    public static int parseHex(String hex) {
        if(hex != null && !hex.isEmpty()) {
            try {
                String cleaned = hex.replace("#", "").replace("0x", "");
                int color = Integer.parseUnsignedInt(cleaned, 16);

                if(cleaned.length() <= 6) {
                    color |= 0xFF000000;
                }
                return color;
            } catch (NumberFormatException e) {
                LOGGER.error(e.getMessage());
            }
        }
        return 0xffffffff;
    }

    public static int getDynamicTempColor(float celsius) {
        int r = 255;
        int g = 255;
        int b = 255;
        float absoluteZero = MEConstants.ABSOLUTE_ZERO;
        float superCoolTemp = -200.0f;
        float roomTemp = MEConstants.ROOM_TEMPERATURE;
        float superHeatTemp = 1000.0f;
        float highestHeatTemp = 4000.0f;

        if(celsius > roomTemp) {
            if(celsius <= superHeatTemp) {
                float factor = Math.min(1.0f, (celsius - roomTemp) / superHeatTemp - roomTemp);
                g = 255 - (int) (factor * 255);
                b = 255 - (int) (factor * 255);
            } else {
                float factor = Math.min(1.0f, (celsius - superHeatTemp) / (highestHeatTemp - superHeatTemp));
                g = (int) (factor * 255);
                b = 0;
            }
        } else if(celsius < roomTemp) {
            if(celsius >= superCoolTemp) {
                float factor = Math.min(1.0f, (roomTemp - celsius) / (roomTemp - superCoolTemp));
                r = 255 - (int) (factor * 255);
                g = 255 - (int) (factor * 255);
            } else {
                float factor = (superCoolTemp - celsius) / (superCoolTemp - absoluteZero);
                r = (int) (factor * 255);
                g = 0;
            }
        }

        return (Math.max(20, r) << 16) | (Math.max(20, g) << 8) | Math.max(20, b);
    }

    public static Style getDynamicTempTextColor(float celsius) {
        return Style.EMPTY.withColor(TextColor.fromRgb(getDynamicTempColor(celsius)));
    }

    public static MapColor mapColorOfHex(int hexInt) {
        int r1 = (hexInt >> 16) & 0xFF;
        int g1 = (hexInt >> 8) & 0xFF;
        int b1 = hexInt & 0xFF;

        MapColor bestMatch = MapColor.NONE;
        double minDistance = Double.MAX_VALUE;

        for(int i = 0; i < 64; i++) {
            MapColor current = MapColor.byId(i);
            if(current.equals(MapColor.NONE)) continue;

            int r2 = (current.col >> 16) & 0xFF;
            int g2 = (current.col >> 8) & 0xFF;
            int b2 = current.col & 0xFF;

            double distance = Math.pow(r2 - r1, 2) + Math.pow(g2 - g1, 2) + Math.pow(b2 - b1, 2);

            if(distance < minDistance) {
                minDistance = distance;
                bestMatch = current;
            }
        }

        return bestMatch;
    }

}
