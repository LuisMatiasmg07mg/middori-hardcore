package serie.nucleo.mixin;
import com.github.theredbrain.rpgclassselection.RPGClassSelection;
import net.minecraft.class_3222;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import serie.nucleo.Progreso;
/** La biblioteca y la tecla K abren nuestra pantalla. */
@Mixin(value=RPGClassSelection.class,remap=false)
public abstract class ClaseMixin {
    @Inject(method="openRPGClassSelectionScreen",at=@At("HEAD"),cancellable=true)
    private static void serie$abrir(class_3222 p,String c,boolean a,boolean b,boolean d,CallbackInfo ci){ Progreso.abrir(p); ci.cancel(); }
}
