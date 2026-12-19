package com.sovietmedals.client;

import com.sovietmedals.SovietMedalsMod;
import com.sovietmedals.item.SovietMedalItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class SovietMedalRenderer extends GeoArmorRenderer<SovietMedalItem> {
    public SovietMedalRenderer(String medalId) {
        super(new DefaultedItemGeoModel<>(ResourceLocation.fromNamespaceAndPath(SovietMedalsMod.MOD_ID, medalId)) {
            @Override
            public ResourceLocation getModelResource(SovietMedalItem animatable) {
                return ResourceLocation.fromNamespaceAndPath(SovietMedalsMod.MOD_ID, "geo/" + medalId + ".geo.json");
            }

            @Override
            public ResourceLocation getTextureResource(SovietMedalItem animatable) {
                return ResourceLocation.fromNamespaceAndPath(SovietMedalsMod.MOD_ID, "textures/armor/" + medalId + ".png");
            }
        });
    }
}
