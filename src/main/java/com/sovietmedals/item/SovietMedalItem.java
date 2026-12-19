package com.sovietmedals.item;

import com.sovietmedals.client.SovietMedalRenderer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.manager.AnimatableManager;
import software.bernie.geckolib.renderer.base.GeoRenderState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.function.Consumer;

public class SovietMedalItem extends Item implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final String medalId;

    public SovietMedalItem(String medalId, ArmorMaterial material, Properties properties) {
        super(properties.humanoidArmor(material, ArmorType.CHESTPLATE).stacksTo(1));
        this.medalId = medalId;
    }

    public String getMedalId() {
        return this.medalId;
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private SovietMedalRenderer<?> renderer;

            @Override
            public <E extends HumanoidRenderState & GeoRenderState> @Nullable HumanoidModel<E> getGeoArmorRenderer(
                    @Nullable E renderState, ItemStack itemStack,
                    EquipmentSlot equipmentSlot, EquipmentSlot originalSlot, HumanoidModel<E> originalModel) {
                if (this.renderer == null) {
                    this.renderer = new SovietMedalRenderer<>(medalId);
                }
                return (HumanoidModel<E>) this.renderer;
            }
        });
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
