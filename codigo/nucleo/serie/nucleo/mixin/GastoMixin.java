package serie.nucleo.mixin;
import net.minecraft.class_1657;
import net.spell_engine.internals.cost.SpellCost;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import serie.nucleo.Progreso;
@Mixin(value=SpellCost.class,remap=false)
public abstract class GastoMixin {
    @Redirect(method="*",at=@At(value="INVOKE",target="Lnet/minecraft/class_1657;method_7322(F)V"))
    private static void serie$hambre(class_1657 p,float f){ p.method_7322(Progreso.hambre(p,f)); }
}
