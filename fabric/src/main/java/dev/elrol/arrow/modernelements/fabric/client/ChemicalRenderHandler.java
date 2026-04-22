package dev.elrol.arrow.modernelements.fabric.client;

import dev.architectury.core.fluid.ArchitecturyFluidAttributes;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandler;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.Nullable;

public class ChemicalRenderHandler implements FluidRenderHandler {
    private final TextureAtlasSprite[] sprites = new TextureAtlasSprite[2];

    private final ArchitecturyFluidAttributes attributes;

    public ChemicalRenderHandler(ArchitecturyFluidAttributes attributes) {
        this.attributes = attributes;
    }

    @Override
    public TextureAtlasSprite[] getFluidSprites(@Nullable BlockAndTintGetter view, @Nullable BlockPos pos, FluidState state) {
        return sprites;
    }

    @Override
    public int getFluidColor(@Nullable BlockAndTintGetter view, @Nullable BlockPos pos, FluidState state) {
        return attributes.getColor();
    }

    @Override
    public void reloadTextures(TextureAtlas textureAtlas) {
        sprites[0] = textureAtlas.getSprite(attributes.getSourceTexture());
        sprites[1] = textureAtlas.getSprite(attributes.getFlowingTexture());
    }
}
