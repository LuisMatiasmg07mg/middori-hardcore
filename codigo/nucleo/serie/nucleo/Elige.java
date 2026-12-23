package serie.nucleo;
import net.minecraft.*;
/** Lo que pide un jugador desde la pantalla de clase: "clase" (n = clase*2 + primera habilidad), "hab" o "pt". */
public record Elige(String que,int n) implements class_8710 {
    public static final class_8710.class_9154<Elige> ID=new class_8710.class_9154<>(class_2960.method_60655("serie_hardcore","elige"));
    public static final class_9139<class_9129,Elige> CODEC=class_8710.method_56484((a,b)->{ b.method_10814(a.que); b.method_10804(a.n); },b->new Elige(b.method_10800(16),b.method_10816()));
    @Override public class_8710.class_9154<? extends class_8710> method_56479(){ return ID; }
}
