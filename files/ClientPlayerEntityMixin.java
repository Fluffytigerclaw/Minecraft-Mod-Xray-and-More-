package com.example.clientmod.mixin;

import com.example.clientmod.ClientMod;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {
    
    @Inject(method = "getBlockBreakingSpeed", at = @At("RETURN"), cancellable = true)
    private void modifyBlockBreakingSpeed(CallbackInfoReturnable<Float> cir) {
        if (ClientMod.getInstance() != null && ClientMod.getInstance().getSpeedMineFeature().isEnabled()) {
            float originalSpeed = cir.getReturnValue();
            float multiplier = ClientMod.getInstance().getSpeedMineFeature().getMultiplier();
            cir.setReturnValue(originalSpeed * multiplier);
        }
    }
}
