package com.example.examplemod;

import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ExampleMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEvents {

    @SubscribeEvent
    public static void onAttributeCreate(EntityAttributeCreationEvent event) {
        // collega il tipo di entità ai suoi attributi
        AttributeSupplier attributes = GoblinEntity.createAttributes().build();
        event.put(ExampleMod.GOBLIN.get(), attributes);
    }
}
