package serie.nucleo.mixin;
import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import serie.nucleo.Progreso;
@Mixin(value=class_1309.class,remap=false)
public abstract class DanoMixin {
    @ModifyVariable(method="method_5643",at=@At("HEAD"),argsOnly=true,ordinal=0)
    private float serie$dano(float f,class_1282 s){ return Progreso.dano((class_1309)(Object)this,s,f); }
    @Inject(method="method_5643",at=@At("RETURN"))
    private void serie$tras(class_1282 s,float f,CallbackInfoReturnable<Boolean> ci){ if(ci.getReturnValueZ()) Progreso.trasDano((class_1309)(Object)this); }
}
