package com.sovietmedals.client;

import com.sovietmedals.SovietMedalsMod;
import com.sovietmedals.item.SovietMedalItem;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class SovietMedalRenderer<R extends HumanoidRenderState & GeoRenderState> extends GeoArmorRenderer<SovietMedalItem, R> {
    public SovietMedalRenderer(String medalId) {
        super(new DefaultedItemGeoModel<>(Identifier.fromNamespaceAndPath(SovietMedalsMod.MOD_ID, medalId)) {
            @Override
            public Identifier getModelResource(GeoRenderState renderState) {
                return Identifier.fromNamespaceAndPath(SovietMedalsMod.MOD_ID, "geo/" + medalId + ".geo.json");
            }

            @Override
            public Identifier getTextureResource(GeoRenderState renderState) {
                return Identifier.fromNamespaceAndPath(SovietMedalsMod.MOD_ID, "textures/armor/" + medalId + ".png");
            }
        });
    }
}
