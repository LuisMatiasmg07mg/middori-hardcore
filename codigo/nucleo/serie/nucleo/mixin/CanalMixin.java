package serie.nucleo.mixin;
import java.util.Arrays;
import net.minecraft.class_3419;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import serie.nucleo.Canal;
@Mixin(class_3419.class)
public abstract class CanalMixin {
    @Shadow @Final @Mutable private static class_3419[] field_15255;
    @Invoker("<init>") private static class_3419 serie$crear(String n,int i,String clave){ throw new AssertionError(); }
    @Inject(method="<clinit>",at=@At("TAIL"))
    private static void serie$canal(CallbackInfo ci){
        class_3419[] v=field_15255; class_3419 c=serie$crear("SERIE_HARDCORE",v.length,"serie_hardcore");
        v=Arrays.copyOf(v,v.length+1); v[v.length-1]=c; field_15255=v; Canal.MUSICA=c;
    }
}
