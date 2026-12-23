package serie.nucleo.mixin;
import net.minecraft.*;
import net.spell_engine.internals.impact.SpellImpacts;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import serie.nucleo.Progreso;
@Mixin(value=SpellImpacts.class,remap=false)
public abstract class CuraMixin {
    @Redirect(method="performImpact",at=@At(value="INVOKE",target="Lnet/minecraft/class_1309;method_6025(F)V"))
    private static void serie$cura(class_1309 quien,float f,class_1937 w,class_1309 de){ quien.method_6025(Progreso.cura(de,f)); }
}
