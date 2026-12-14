package net.customhelmet;

import java.util.UUID;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public final class CustomHelmet {
   public static final String MOD_ID = "customhelmet";
   public static final UUID TARGET_UUID = UUID.fromString("fa892f68-d939-4ffe-9e64-39110d20eb66");
   public static final ResourceKey<EquipmentAsset> SPECIAL_NETHERITE = ResourceKey.create(
      EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath("customhelmet", "special_netherite")
   );

   private CustomHelmet() {
   }
}
