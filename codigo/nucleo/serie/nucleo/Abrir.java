package serie.nucleo;
import net.minecraft.*;
/** El servidor pide abrir la pantalla: en el lobby la de elegir clase; en el mundo, habilidades y puntos. */
public record Abrir(boolean lobby) implements class_8710 {
    public static final class_8710.class_9154<Abrir> ID=new class_8710.class_9154<>(class_2960.method_60655("serie_hardcore","abrir"));
    public static final class_9139<class_9129,Abrir> CODEC=class_8710.method_56484((a,b)->b.method_10804(a.lobby?1:0),b->new Abrir(b.method_10816()==1));
    @Override public class_8710.class_9154<? extends class_8710> method_56479(){ return ID; }
}
