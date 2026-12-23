package serie.nucleo.mixin;
import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import serie.nucleo.Actualizador;
@Mixin(class_442.class)
public abstract class TituloMixin {
    @Inject(method="method_25394",at=@At("TAIL"))
    private void serie$version(class_332 g,int x,int y,float t,CallbackInfo ci){
        g.method_51433(class_310.method_1551().field_1772,Actualizador.texto(),2,g.method_51443()-20,0xFFE0B050,true);
    }
}
