package com.github.yukkuritaku.modernwarpmenu.mixin.compat.rrv;

import cc.cassian.rrv.common.overlay.OverlayManager;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;
import org.spongepowered.asm.mixin.Mixin;

@Restriction(require = {
        @Condition("rrv")
})
@Mixin(OverlayManager.class)
public class OverlayManagerMixin {


}
