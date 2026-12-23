package serie.nucleo.mixin;
import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import serie.nucleo.Barras;
@Mixin(value=class_329.class,priority=2000)
public abstract class HudMixin {
    @Inject(method="method_37298",at=@At("HEAD"),cancellable=true,remap=false)
    private void serie$vida(class_332 g,class_1657 p,int x,int y,int a,int b,float c,int d,int e,int f,boolean golpe,CallbackInfo ci){ Barras.vida(g,p,x,y,golpe); ci.cancel(); }
    @Inject(method="method_58477",at=@At("HEAD"),cancellable=true,remap=false)
    private void serie$comida(class_332 g,class_1657 p,int y,int x,CallbackInfo ci){ Barras.comida(g,p,y,x); ci.cancel(); }
    @ModifyVariable(method="method_58478",at=@At("HEAD"),argsOnly=true,ordinal=1,remap=false)
    private static int serie$armadura(int filas){ return 1; }
}
