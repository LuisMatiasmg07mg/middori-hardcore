package serie.nucleo.mixin;
import com.cleannrooster.rpgmana.client.InGameHud;
import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/** Fuera la barra de RPG Mana: la nuestra ya lo muestra. */
@Mixin(value=InGameHud.class,remap=false)
public abstract class ManaHudMixin { @Inject(method="render",at=@At("HEAD"),cancellable=true) private static void serie$fuera(class_332 g,class_9779 t,CallbackInfo ci){ ci.cancel(); } }
