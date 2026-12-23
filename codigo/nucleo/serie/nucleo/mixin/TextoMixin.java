package serie.nucleo.mixin;
import java.util.ArrayList;
import net.minecraft.*;
import net.spell_engine.api.spell.Spell;
import net.spell_engine.client.gui.SpellTooltip;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import serie.nucleo.Mana;
@Mixin(value=SpellTooltip.class,remap=false)
public abstract class TextoMixin {
    @Inject(method="addSpellDetails",at=@At("RETURN"))
    private static void serie$coste(class_6880<Spell> s,class_1657 p,class_1799 i,int sangria,ArrayList<class_2561> l,CallbackInfo ci){ Mana.texto(s.comp_349(),p,sangria,l); }
}
