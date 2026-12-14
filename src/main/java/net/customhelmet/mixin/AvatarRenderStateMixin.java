package net.customhelmet.mixin;

import java.util.UUID;
import net.customhelmet.UuidHolder;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({AvatarRenderState.class})
public class AvatarRenderStateMixin implements UuidHolder {
   @Unique
   private UUID customhelmet$uuid;

   public UUID customhelmet$getUuid() {
      return this.customhelmet$uuid;
   }

   public void customhelmet$setUuid(UUID uuid) {
      this.customhelmet$uuid = uuid;
   }
}
