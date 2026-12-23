package serie.nucleo;
import com.github.theredbrain.rpgclassselection.RPGClassSelection;
import com.github.theredbrain.rpgclassselection.component.type.ClassStateComponent;
import java.util.*;
import net.minecraft.*;
/** Progreso de un jugador. Va guardado dentro del objeto de clase: se sincroniza solo y desaparece con la clase. */
public final class Estado {
    static final String CLAVE="sh_p"; int clase=-1,ini,max,vie,hit,tal; int v=2; int[] eq={},pt=new int[9],jef={}; boolean nuevo;
    static class_1799 objeto(class_1657 p){ return RPGClassSelection.getClassItemStack(p); }
    static Estado de(class_1657 p){
        class_1799 o=objeto(p); if(o.method_7960()) return null; var c=(ClassStateComponent)o.method_57825(RPGClassSelection.CLASS_STATE_COMPONENT_TYPE,ClassStateComponent.DEFAULT);
        Estado e=new Estado(); e.clase=Arbol.clase(c.activeClassState().activeClassIdentifier()); if(e.clase<0) return null;
        class_9279 d=(class_9279)o.method_57824(class_9334.field_49628); class_2487 n=d==null?null:d.method_57461(); if(n==null||!n.method_10545(CLAVE)){ e.nuevo=true; return e; }
        n=n.method_10562(CLAVE); e.v=n.method_10550("v"); e.ini=n.method_10550("ini"); e.max=n.method_10550("max"); e.vie=n.method_10550("vie"); e.hit=n.method_10550("hit"); e.tal=n.method_10550("tal"); e.eq=n.method_10561("eq"); e.jef=n.method_10561("jef"); int[] q=n.method_10561("pt"); if(q.length==9) e.pt=q; return e;
    }
    class_2487 nbt(){ class_2487 n=new class_2487(); n.method_10569("v",v); n.method_10569("ini",ini); n.method_10569("max",max); n.method_10569("vie",vie); n.method_10569("hit",hit); n.method_10569("tal",tal); n.method_10539("eq",eq.clone()); n.method_10539("jef",jef.clone()); n.method_10539("pt",pt.clone()); return n; }
    Arbol.Clase datos(){ return Arbol.CLASES[clase]; }
    char tipo(){ return datos().tipo(); }
    boolean abierta(int i){ return i==ini||(vie>>i&1)==1||max>=(i<2?Arbol.NIVEL_OTRA:Arbol.NIVEL[i]); }
    boolean puesta(int i){ for(int x:eq) if(x==i) return true; return false; }
    /** Personaje: 1 punto por nivel, hasta el 20. */
    int ganaPt(){ return Math.min(Arbol.NIVEL_PT,max); }
    /** Talentos: 1 cada 5 niveles hasta el 30, y 1 por el Nether, el End y cada uno de 3 jefes. */
    int ganaTal(){ return Math.min(30,max)/Arbol.CADA+Integer.bitCount(hit&3)+Math.min(3,jef.length); }
    int gastaPt(){ int g=0; for(int x:pt) g+=x; return g; }
    int gastaTal(){ return Arbol.CUESTA*Integer.bitCount(tal); }
    int librePt(){ return Math.max(0,ganaPt()-gastaPt()); }
    int libreTal(){ return Math.max(0,ganaTal()-gastaTal()); }
    boolean tiene(int n){ return (tal>>n&1)==1; }
    /** Vacio si se puede aprender; si no, el motivo. */
    String traba(int n){
        if(tiene(n)) return "Ya la tienes";
        if(n<6) return abierta(n)?"":"Primero abre "+datos().hab()[n].nombre();
        if(n<18) return !tiene((n-6)/2)?"Primero aprende la mejora de arriba":tiene(n^1)?"Ya elegiste la otra variante":"";
        int t=(n-18)/2; return max<Arbol.NIVEL_PASIVA[t]?"Se abre en el nivel "+Arbol.NIVEL_PASIVA[t]:tiene(n^1)?"Ya elegiste la otra de esta pareja":"";
    }
}
