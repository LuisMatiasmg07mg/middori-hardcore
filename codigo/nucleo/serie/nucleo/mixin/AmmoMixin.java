package serie.nucleo.mixin;
import net.minecraft.*;
import net.spell_engine.api.spell.Spell;
import net.spell_engine.internals.cost.Ammo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import serie.nucleo.Mana;
@Mixin(value=Ammo.class,remap=false)
public abstract class AmmoMixin {
    @Inject(method="ammoForSpell",at=@At("HEAD"),cancellable=true)
    private static void serie$pago(class_1657 p,Spell s,class_1799 i,CallbackInfoReturnable<Ammo.Result> ci){ Ammo.Result r=Mana.pago(p,s); if(r!=null) ci.setReturnValue(r); }
    @Inject(method="consume",at=@At("HEAD"),cancellable=true)
    private static void serie$cobro(Ammo.Result r,class_1657 p,CallbackInfo ci){ if(r.item()!=null&&!p.method_31549().field_7477&&serie.nucleo.Progreso.gratis(p)||Mana.cobrar(r,p)) ci.cancel(); }
}
