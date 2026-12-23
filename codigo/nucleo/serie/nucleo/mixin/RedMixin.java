package serie.nucleo.mixin;
import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import serie.nucleo.Musica;
@Mixin(class_634.class)
public abstract class RedMixin {
    @Inject(method="method_11082",at=@At("TAIL"))
    private void serie$parar(class_2770 p,CallbackInfo ci){ if(Musica.es(p.method_11904())) Musica.parar(p.method_11904().method_12832()); }
}
