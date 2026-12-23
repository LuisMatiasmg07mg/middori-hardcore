package serie.nucleo;
import com.github.theredbrain.rpgclassselection.RPGClassSelection;
import com.github.theredbrain.rpgclassselection.component.type.ClassStateComponent;
import java.util.*;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.*;
import net.spell_engine.api.spell.SpellDataComponents;
import net.spell_engine.api.spell.container.SpellContainer;
import net.spell_engine.item.SpellEngineItems;
/** Reglas del servidor: habilidades por nivel, puntos y lo que hace cada mejora. */
public final class Progreso {
    private static final Map<UUID,Long> PELEA=new HashMap<>(),ALIENTO=new HashMap<>(); private static final long CALMA=8000,ESPERA=600_000;
    static boolean lobby(class_1657 p){ return p.method_5752().contains("sh_lobby"); }
    private static void decir(class_3222 p,String t,class_124 c){ p.method_43496(class_2561.method_43470(t).method_27692(c)); }
    private static void aviso(class_3222 p,String t){ p.method_7353(class_2561.method_43470(t).method_27692(class_124.field_1061),true); }
    public static void abrir(class_3222 p){
        if(!ServerPlayNetworking.canSend(p,Abrir.ID)) return; boolean l=lobby(p); Estado e=Estado.de(p);
        if(!l&&e==null){ aviso(p,"La clase se elige en el lobby"); return; } ServerPlayNetworking.send(p,new Abrir(l));
    }
    private static void guardar(class_3222 p,Estado e){
        class_1799 o=Estado.objeto(p).method_7972(); class_9279 d=(class_9279)o.method_57824(class_9334.field_49628); class_2487 n=d==null?new class_2487():d.method_57461(); n.method_10566(Estado.CLAVE,e.nbt()); o.method_57379(class_9334.field_49628,class_9279.method_57456(n));
        List<String> l=new ArrayList<>(); for(int i:e.eq) l.add(e.datos().hab()[i].id()); for(int i=0;i<Arbol.TALENTOS;i++) if(e.tiene(i)) l.add(Arbol.talento(e.clase,i));
        o.method_57379(SpellDataComponents.SPELL_CONTAINER,new SpellContainer(SpellContainer.ContentType.NONE,"","",l.size(),l)); RPGClassSelection.setClassItemStack(p,o); mejoras(p,e);
    }
    static void accion(class_3222 p,Elige a){
        int n=a.n(); if(n<0) return;
        if(a.que().equals("clase")){
            if(!lobby(p)||n>=Arbol.CLASES.length*2) return; Estado e=new Estado(); e.clase=n/2; e.ini=n%2; e.eq=new int[]{e.ini};
            class_1799 o=((class_1792)SpellEngineItems.SPELL_BOOK.method_15332()).method_7854(); o.method_57379(RPGClassSelection.CLASS_STATE_COMPONENT_TYPE,new ClassStateComponent("rpgclassselection:"+e.datos().id(),List.of()));
            RPGClassSelection.setClassItemStack(p,o); guardar(p,e); p.method_7353(class_2561.method_43470("Ahora eres "+e.datos().nombre()+" con "+e.datos().hab()[e.ini].nombre()).method_27692(class_124.field_1060),true); return;
        }
        Estado e=Estado.de(p); if(e==null||e.nuevo||lobby(p)||!p.method_5805()) return;
        if(a.que().equals("hab")&&n<6){
            if(!e.abierta(n)){ aviso(p,"Esa habilidad se abre en el nivel "+(n<2?Arbol.NIVEL_OTRA:Arbol.NIVEL[n])); return; }
            if(System.currentTimeMillis()-PELEA.getOrDefault(p.method_5667(),0L)<CALMA){ aviso(p,"No puedes cambiar habilidades en combate"); return; }
            List<Integer> l=new ArrayList<>(); for(int x:e.eq) l.add(x);
            if(l.contains(n)){ if(l.size()==1){ aviso(p,"Debes llevar al menos una"); return; } l.remove(Integer.valueOf(n)); } else { if(l.size()>=Arbol.LLEVA){ aviso(p,"Ya llevas 4. Quita una primero"); return; } l.add(n); }
            e.eq=l.stream().mapToInt(x->x).toArray(); guardar(p,e);
        } else if(a.que().equals("pt")&&n<9){
            if(e.librePt()<1||e.pt[n]>=Arbol.nodo(e.tipo(),n).max()||!Arbol.abierto(e.pt,n)) return;
            e.pt[n]++; anota(p,n); guardar(p,e); if(n==6) p.method_6025(2);
        } else if(a.que().equals("tal")&&n<Arbol.TALENTOS){
            String no=e.traba(n); if(!no.isEmpty()||e.libreTal()<Arbol.CUESTA) return; e.tal|=1<<n; anota(p,100+n); guardar(p,e);
        } else if(a.que().equals("deshacer")){
            Gasto h=GASTO.get(p.method_5667()); if(h==null||h.l.isEmpty()||System.currentTimeMillis()-h.t>DESHACER+3000) return; int x=h.l.remove(h.l.size()-1);
            if(x<100){ if(e.pt[x]<1) return; e.pt[x]--; } else { if(!e.tiene(x-100)) return; e.tal&=~(1<<(x-100)); } guardar(p,e);
        }
    }
    /** Lo gastado hace poco se puede deshacer gratis, de lo ultimo a lo primero. */
    static final long DESHACER=60_000; private static final class Gasto{ long t; final List<Integer> l=new ArrayList<>(); } private static final Map<UUID,Gasto> GASTO=new HashMap<>();
    private static void anota(class_3222 p,int x){ Gasto h=GASTO.computeIfAbsent(p.method_5667(),k->new Gasto()); long t=System.currentTimeMillis(); if(t-h.t>DESHACER) h.l.clear(); h.t=t; h.l.add(x); }
    /** El Orbe del Olvido devuelve todos los puntos gastados. */
    static boolean olvidar(class_3222 p){
        Estado e=Estado.de(p); if(e==null||e.nuevo||lobby(p)) return false; if(e.gastaPt()==0&&e.tal==0){ aviso(p,"No tienes puntos gastados"); return false; }
        e.pt=new int[9]; e.tal=0; GASTO.remove(p.method_5667()); guardar(p,e); p.method_7353(class_2561.method_43470("Recuperaste todos tus puntos. Pulsa K").method_27692(class_124.field_1060),true); p.method_17356(class_3417.field_14709,class_3419.field_15248,.6f,.8f); return true;
    }
    static void tic(class_3222 p){
        Estado e=Estado.de(p); if(e==null){ mejoras(p,null); return; } boolean l=lobby(p),cambia=false;
        if(e.nuevo){ // partida de una version anterior: conserva las habilidades que ya tenia
            SpellContainer c=(SpellContainer)Estado.objeto(p).method_57824(SpellDataComponents.SPELL_CONTAINER); List<Integer> t=new ArrayList<>(); if(c!=null) for(int i=0;i<6;i++) if(c.spell_ids().contains(e.datos().hab()[i].id())){ t.add(i); e.vie|=1<<i; }
            if(t.isEmpty()) t.add(0); e.ini=t.get(0)<2?t.get(0):0; if(!t.contains(e.ini)) t.add(0,e.ini); while(t.size()>Arbol.LLEVA) t.remove(t.size()-1); e.eq=t.stream().mapToInt(x->x).toArray(); cambia=true;
        }
        if(e.v<2){ e.v=2; cambia=true; if(e.gastaPt()>0||e.tal!=0||e.max>0){ e.pt=new int[9]; e.tal=0; if(!l) decir(p,"Ahora hay puntos de personaje y puntos de talento. Recuperaste los tuyos para repartirlos de nuevo: pulsa K",class_124.field_1060); } } // antes de la 1.7.0 eran los mismos
        if(l){ GASTO.remove(p.method_5667()); boolean sucio=e.max!=0||e.vie!=0||e.hit!=0||e.tal!=0||e.jef.length>0||e.eq.length!=1||e.eq[0]!=e.ini; for(int x:e.pt) sucio|=x!=0; if(sucio){ e.max=e.vie=e.hit=e.tal=0; e.jef=new int[0]; e.pt=new int[9]; e.eq=new int[]{e.ini}; cambia=true; } }
        else if(p.method_5805()&&!p.method_7325()&&p.method_5752().contains("sh_nacido")){
            int h=e.hit; var w=p.method_37908().method_27983(); if(w==class_1937.field_25180) h|=1; if(w==class_1937.field_25181) h|=2;
            if(p.field_7520>e.max||h!=e.hit){
                int a1=e.ganaPt(),a2=e.ganaTal(); boolean[] ab=new boolean[6]; for(int i=0;i<6;i++) ab[i]=e.abierta(i); e.max=Math.max(e.max,p.field_7520); e.hit=h; cambia=true;
                for(int i=0;i<6;i++) if(!ab[i]&&e.abierta(i)){ boolean cabe=e.eq.length<Arbol.LLEVA; if(cabe){ e.eq=Arrays.copyOf(e.eq,e.eq.length+1); e.eq[e.eq.length-1]=i; } decir(p,"Nueva habilidad: "+e.datos().hab()[i].nombre()+(cabe?"":". Pulsa K para ponerla"),class_124.field_1065); }
                ganar(p,e,a1,a2);
            }
        }
        if(cambia) guardar(p,e); else mejoras(p,e);
    }
    private static void ganar(class_3222 p,Estado e,int a1,int a2){ int g=e.ganaPt()-a1,h=e.ganaTal()-a2; if(g<1&&h<1) return; String t=(g>0?"+"+g+(g==1?" punto":" puntos")+" de personaje":"")+(g>0&&h>0?" y ":"")+(h>0?"+"+h+(h==1?" punto":" puntos")+" de talento":"")+". Pulsa K"; decir(p,t,class_124.field_1060); p.method_17356(class_3417.field_14709,class_3419.field_15248,.6f,1.2f); }
    /** Vencer a un jefe da 1 punto a los que esten cerca; cuentan 3 jefes distintos. */
    static void muerte(class_1309 m,class_1282 s){
        if(s.method_5529() instanceof class_3222 p&&m instanceof class_1569){ Estado e=Estado.de(p); if(e!=null&&e.tipo()=='f'&&e.pt[5]>0) p.method_7344().method_7585(2,.4f); }
        if(!(m instanceof class_1308)||m.method_6063()<150||!(m.method_37908() instanceof class_3218 w)) return; int id=class_1299.method_5890(m.method_5864()).toString().hashCode();
        for(class_3222 p:w.method_18456()){ if(p.method_5858(m)>96*96||!p.method_5805()||lobby(p)) continue; Estado e=Estado.de(p); if(e==null||e.nuevo||e.jef.length>=3) continue; boolean ya=false; for(int x:e.jef) ya|=x==id; if(ya) continue; int a1=e.ganaPt(),a2=e.ganaTal(); e.jef=Arrays.copyOf(e.jef,e.jef.length+1); e.jef[e.jef.length-1]=id; guardar(p,e); ganar(p,e,a1,a2); }
    }
    /** Atributo y, por clase, que mejora lo sube. */
    private static final String[][] ATR={
        {"minecraft:generic.attack_damage","f0","p0"},{"ranged_weapon:damage","f0"},{"minecraft:generic.attack_speed","f1"},{"ranged_weapon:haste","f1"},{"minecraft:generic.movement_speed","f4"},
        {"spell_power:healing","p1","s0"},{"spell_power:arcane","m0"},{"spell_power:fire","m0"},{"spell_power:frost","m0"},{"spell_power:haste","m1"},
        {"rpgmana:mana","m3","s3","p3"},{"rpgmana:manaregen","m4","s4","p4"},{"minecraft:generic.max_health","f6","m6","s6","p6"}};
    private static final class_2960 MEJORA=class_2960.method_60655("serie_hardcore","mejora");
    private static void mejoras(class_3222 p,Estado e){
        for(int a=0;a<ATR.length;a++){
            var r=class_7923.field_41190.method_55841(class_2960.method_60654(ATR[a][0])); if(r.isEmpty()) continue; class_1324 i=p.method_5996((class_6880)r.get()); if(i==null) continue;
            boolean suma=a>=10; double v=0; if(e!=null) for(int k=1;k<ATR[a].length;k++) if(ATR[a][k].charAt(0)==e.tipo()){ int n=ATR[a][k].charAt(1)-'0'; v=e.pt[n]*Arbol.nodo(e.tipo(),n).valor(); }
            if(a==12){ v*=2; if(e!=null&&duro(e)) v+=4; } else if(!suma) v/=100;
            class_1322 ya=i.method_6199(MEJORA);
            if(v==0){ if(ya!=null){ i.method_6200(MEJORA); if(a==12) p.method_6033(Math.min(p.method_6032(),p.method_6063())); } }
            else if(ya==null||Math.abs(ya.comp_2449()-v)>1e-6) i.method_61163(new class_1322(MEJORA,v,suma?class_1322.class_1323.field_6328:class_1322.class_1323.field_6330));
        }
    }
    /** Guerrero y paladin pelean de cerca: 2 corazones mas y 10 % menos de dano. */
    static boolean duro(Estado e){ return e.clase==2||e.clase==3; }
    private static boolean suerte(class_1657 p,float k){ return p.method_59922().method_43057()<k; }
    /** Dano que hace o recibe un jugador. */
    public static float dano(class_1309 v,class_1282 s,float f){
        if(v.method_37908().field_9236||f<=0) return f; long t=System.currentTimeMillis();
        if(s.method_5529() instanceof class_3222 p&&p!=v){ PELEA.put(p.method_5667(),t); Estado e=Estado.de(p); if(e!=null){ if(e.tipo()=='s') f*=1+.03f*e.pt[1]; else if(e.pt[2]>0&&suerte(p,.1f)){ f*=2; p.method_17356(class_3417.field_15016,class_3419.field_15248,.7f,1.4f); } } }
        if(v instanceof class_3222 p){ if(s.method_5529()!=null) PELEA.put(p.method_5667(),t); Estado e=Estado.de(p); if(e!=null&&!s.method_48789(class_8103.field_42242)) f*=(1-.03f*e.pt[7])*(duro(e)?.9f:1); }
        return f;
    }
    public static void trasDano(class_1309 v){
        if(!(v instanceof class_3222 p)||!p.method_5805()||p.method_6032()<=1||p.method_6032()>p.method_6063()*.3f) return; Estado e=Estado.de(p); if(e==null||e.pt[8]==0) return; long t=System.currentTimeMillis();
        if(t-ALIENTO.getOrDefault(p.method_5667(),0L)<ESPERA) return; ALIENTO.put(p.method_5667(),t); p.method_6092(new class_1293(class_1294.field_5898,400,1)); p.method_17356(class_3417.field_14931,class_3419.field_15248,.6f,1.3f); p.method_7353(class_2561.method_43470("\u00a1\u00daltimo aliento!").method_27692(class_124.field_1065),true);
    }
    public static float hambre(class_1657 p,float f){ Estado e=Estado.de(p); return e!=null&&e.tipo()=='f'?f*(1-.08f*e.pt[3])*(1.2f-.015f*Math.min(30,Math.max(e.max,p.field_7520))):f; }
    public static float cura(class_1309 c,float f){ if(c instanceof class_3222 p){ Estado e=Estado.de(p); if(e!=null&&e.tipo()=='s'&&e.pt[2]>0&&suerte(p,.1f)) return f*2; } return f; }
    public static boolean gratis(class_1657 p){ if(!(p instanceof class_3222)) return false; Estado e=Estado.de(p); if(e==null||e.tipo()=='f'||e.pt[5]==0||!suerte(p,.2f)) return false; p.method_7353(class_2561.method_43470("Mente clara: hechizo gratis").method_27692(class_124.field_1075),true); return true; }
}
