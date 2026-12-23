package serie.nucleo;
import java.util.UUID;
import net.minecraft.*;
/** Lo que pide un jugador desde la pantalla de TAB. */
public record Accion(String que,UUID quien) implements class_8710 {
    public static final class_8710.class_9154<Accion> ID=new class_8710.class_9154<>(class_2960.method_60655("serie_hardcore","accion"));
    public static final class_9139<class_9129,Accion> CODEC=class_8710.method_56484((a,b)->{ b.method_10814(a.que); b.method_10797(a.quien); },b->new Accion(b.method_19772(),b.method_10790()));
    @Override public class_8710.class_9154<? extends class_8710> method_56479(){ return ID; }
}
