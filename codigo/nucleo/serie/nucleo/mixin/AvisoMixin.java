package serie.nucleo.mixin;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
/** Pufferfish avisa de que no hay arboles suyos; aqui es a proposito. */
@Pseudo @Mixin(targets="net.puffish.skillsmod.client.SkillsClientMod",remap=false)
public abstract class AvisoMixin {
    @Inject(method={"onShowToast","onOpenKeyPress"},at=@At("HEAD"),cancellable=true)
    private void serie$callar(CallbackInfo ci){ ci.cancel(); }
}
