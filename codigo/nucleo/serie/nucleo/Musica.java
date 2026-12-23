package serie.nucleo;
import net.minecraft.*;
/** Toca las canciones del pack sin eco ni distancia, en bucle limpio y con entrada y salida suaves. */
public final class Musica {
    static final class Pista extends class_1101 {
        final String id; final boolean bucle; final float tope; float nivel; boolean sale; int salida=30, entrada, sinAviso;
        Pista(class_3414 s,String id,float tope){
            super(s,Canal.MUSICA,class_5819.method_43047()); this.id=id; this.tope=tope; bucle=id.equals("lobby"); entrada=bucle?40:1;
            field_5446=bucle; field_5451=0; field_5440=class_1113.class_1114.field_5478; field_18936=true; field_5442=0.001f;
        }
        @Override public boolean method_4785(){ return true; }
        @Override public void method_16896(){
            if(bucle&&++sinAviso>120) sale=true;
            nivel=sale?nivel-1f/salida:Math.min(1,nivel+1f/entrada);
            if(sale&&nivel<=0){ method_24876(); return; }
            field_5442=Math.max(0.001f,tope*nivel*nivel*(3-2*nivel));
        }
    }
    private static Pista actual; private static int reloj;
    public static boolean es(class_2960 id){ return id!=null&&id.method_12836().equals("serie_hardcore")&&(id.method_12832().equals("lobby")||id.method_12832().equals("caida")); }
    public static void tocar(class_3414 s,float vol){
        class_310 mc=class_310.method_1551(); String id=s.method_14833().method_12832();
        if(actual!=null&&!actual.sale&&actual.id.equals(id)&&mc.method_1483().method_4877(actual)&&actual.bucle){ actual.sinAviso=0; return; }
        if(actual!=null) actual.sale=true;
        mc.method_1538().method_4859();
        actual=new Pista(s,id,Math.min(1,vol)); mc.method_1483().method_4873(actual);
    }
    public static void parar(String id){ if(actual!=null&&(id==null||actual.id.equals(id))){ actual.salida=id!=null&&id.equals("lobby")?30:12; actual.sale=true; } }
    static void tic(class_310 mc){
        if(actual==null) return;
        if(mc.field_1687==null){ mc.method_1483().method_4870(actual); actual=null; return; }
        if(actual.method_4793()){ actual=null; return; }
        if(++reloj%20==0&&!actual.sale&&mc.method_1483().method_4877(actual)) mc.method_1538().method_4859();
    }
}
