package net.customhelmet.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.customhelmet.CustomHelmet;
import net.customhelmet.UuidHolder;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({HumanoidArmorLayer.class})
public class HumanoidArmorLayerMixin {
   //? if >=26.4 {
   /*private static final String RENDER_LAYERS = "Lnet/minecraft/client/renderer/entity/layers/EquipmentLayerRenderer;renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;II)I";
   *///?} else {
   private static final String RENDER_LAYERS = "Lnet/minecraft/client/renderer/entity/layers/EquipmentLayerRenderer;renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;II)V";
   //?}

   @ModifyArg(
      method = {"renderArmorPiece"},
      at = {@At(
         value = "INVOKE",
         target = RENDER_LAYERS
      )},
      index = 1
   )
   private ResourceKey<EquipmentAsset> customhelmet$swapHelmet(
      ResourceKey<EquipmentAsset> asset, @Local(argsOnly = true) EquipmentSlot slot, @Local(argsOnly = true) HumanoidRenderState state
   ) {
      return slot == EquipmentSlot.HEAD
            && asset.equals(EquipmentAssets.NETHERITE)
            && state instanceof UuidHolder holder
            && CustomHelmet.TARGET_UUID.equals(holder.customhelmet$getUuid())
         ? CustomHelmet.SPECIAL_NETHERITE
         : asset;
   }
}
