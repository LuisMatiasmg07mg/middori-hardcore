package serie.nucleo;
import java.util.*;
import net.minecraft.*;
/** Estado de todos los conectados y, para quien lo recibe, quien lo invito. Funciona aunque esten lejos. */
public record Aliados(String version,String invita,List<Uno> lista) implements class_8710 {
    public record Uno(UUID id,String nombre,String party,boolean lider,float vida,float max,float extra,boolean vivo,double x,double y,double z,String dim){}
    public static final class_8710.class_9154<Aliados> ID=new class_8710.class_9154<>(class_2960.method_60655("serie_hardcore","aliados"));
    public static final class_9139<class_9129,Aliados> CODEC=class_8710.method_56484(Aliados::escribir,Aliados::leer);
    private void escribir(class_9129 b){
        b.method_10814(version); b.method_10814(invita); b.method_10804(lista.size());
        for(Uno u:lista){ b.method_10797(u.id); b.method_10814(u.nombre); b.method_10814(u.party); b.method_52964(u.lider); b.method_52941(u.vida); b.method_52941(u.max); b.method_52941(u.extra); b.method_52964(u.vivo); b.method_52940(u.x); b.method_52940(u.y); b.method_52940(u.z); b.method_10814(u.dim); }
    }
    private static Aliados leer(class_9129 b){
        String v=b.method_19772(),i=b.method_19772(); int n=Math.min(64,b.method_10816()); List<Uno> l=new ArrayList<>(n);
        for(int k=0;k<n;k++) l.add(new Uno(b.method_10790(),b.method_19772(),b.method_19772(),b.readBoolean(),b.readFloat(),b.readFloat(),b.readFloat(),b.readBoolean(),b.readDouble(),b.readDouble(),b.readDouble(),b.method_19772()));
        return new Aliados(v,i,l);
    }
    @Override public class_8710.class_9154<? extends class_8710> method_56479(){ return ID; }
}
