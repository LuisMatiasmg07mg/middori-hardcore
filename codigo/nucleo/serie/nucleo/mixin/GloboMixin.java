package serie.nucleo.mixin;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
/** Ni el globo de mana de RPG Mana. */
@Mixin(targets="com.cleannrooster.rpgmana.client.ManaElements",remap=false)
public abstract class GloboMixin { @Inject(method="hasMana",at=@At("HEAD"),cancellable=true) private static void serie$fuera(class_1657 p,CallbackInfoReturnable<Boolean> ci){ ci.setReturnValue(false); } }
