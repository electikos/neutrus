package electron.neutrus.mixin;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


@Mixin(targets = "mekanism.common.base.holiday.Pride")
public class NeutralMixin {

    @Inject(
            method = "getMessage(Lnet/minecraft/world/entity/player/Player;)Lmekanism/common/base/holiday/HolidayMessage;",
            at = @At("HEAD"),
            cancellable = true
    )
    private void disable(Player player, CallbackInfoReturnable cir) {
        cir.setReturnValue(null);
    }
}