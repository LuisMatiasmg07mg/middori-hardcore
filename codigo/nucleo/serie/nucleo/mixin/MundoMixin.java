package serie.nucleo.mixin;
import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import serie.nucleo.Musica;
@Mixin(class_638.class)
public abstract class MundoMixin {
    @Inject(method="method_8465",at=@At("HEAD"),cancellable=true)
    private void serie$musica(class_1657 p,double x,double y,double z,class_6880<class_3414> s,class_3419 c,float v,float t,long semilla,CallbackInfo ci){
        if(Musica.es(s.comp_349().method_14833())){ Musica.tocar(s.comp_349(),v); ci.cancel(); }
    }
}
