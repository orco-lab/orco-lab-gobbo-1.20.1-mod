package com.example.examplemod;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;

public class GoblinRenderer extends MobRenderer<GoblinEntity, HumanoidModel<GoblinEntity>> {

    private static final ResourceLocation GOBLIN_TEXTURE =
            new ResourceLocation(ExampleMod.MODID, "textures/entity/goblin/goblin_tex.png");

    public GoblinRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER)), 0.4f);

        // opzionale, ma carino: permette di vedere gli oggetti in mano al goblin
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override
    public ResourceLocation getTextureLocation(GoblinEntity entity) {
        return GOBLIN_TEXTURE;
    }
}
