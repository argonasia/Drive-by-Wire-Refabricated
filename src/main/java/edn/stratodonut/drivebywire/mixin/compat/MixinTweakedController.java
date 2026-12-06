package edn.stratodonut.drivebywire.mixin.compat;

import edn.stratodonut.drivebywire.mixinducks.TweakedControllerDuck;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin(targets = "com.llyycci.create_tweaked_controllers.item.TweakedLinkedControllerItem", remap = false)
public class MixinTweakedController implements TweakedControllerDuck {
}
