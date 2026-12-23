package serie.nucleo;
import java.util.*;
import net.minecraft.*;
import net.minecraft.server.MinecraftServer;
/**
 * Party por invitacion, de hasta 5. La pertenencia va en una etiqueta del jugador ("shp_...") para que sobreviva
 * a la cinematica, a la muerte y a reconectar; el equipo de Minecraft con ese nombre quita el dano entre aliados.
 */
final class Party {
    static final int MAX=5; private static final String P="shp_", LIDER="shpl"; private static final long DURA=60_000;
    record Invita(UUID de,long hasta){}
    static final Map<UUID,Invita> INVITA=new HashMap<>();
    static String de(class_3222 p){ for(String t:p.method_5752()) if(t.startsWith(P)) return t; return ""; }
    static boolean lider(class_3222 p){ return p.method_5752().contains(LIDER); }
    private static List<class_3222> todos(MinecraftServer s){ return s.method_3760().method_14571(); }
    private static class_3222 buscar(MinecraftServer s,UUID id){ for(class_3222 p:todos(s)) if(p.method_5667().equals(id)) return p; return null; }
    private static String nombre(class_3222 p){ return p.method_7334().getName(); }
    /** Cuenta tambien a los que estan desconectados. */
    private static int tamano(MinecraftServer s,String id){
        Set<String> n=new HashSet<>(); class_268 e=s.method_3845().method_1153(id); if(e!=null) n.addAll(e.method_1204());
        for(class_3222 p:todos(s)) if(de(p).equals(id)) n.add(nombre(p)); else n.remove(nombre(p)); return n.size();
    }
    private static void decir(class_3222 p,String t,class_124 c){ p.method_43496(class_2561.method_43470(t).method_27692(c)); }
    private static void decirParty(MinecraftServer s,String id,String t,class_124 c){ for(class_3222 p:todos(s)) if(de(p).equals(id)) decir(p,t,c); }
    private static void unir(MinecraftServer s,class_3222 p,String id){
        class_2995 b=s.method_3845(); class_268 e=b.method_1153(id);
        if(e==null){ e=b.method_1171(id); e.method_1135(false); e.method_1143(true); e.method_1141(class_124.field_1060); }
        b.method_1172(p.method_5820(),e);
    }
    private static void sacar(MinecraftServer s,class_3222 p){
        String id=de(p); if(id.isEmpty()) return; boolean l=lider(p); p.method_5738(id); p.method_5738(LIDER);
        class_2995 b=s.method_3845(); class_268 e=b.method_1153(id); if(e!=null&&e.method_1204().contains(p.method_5820())) b.method_1157(p.method_5820(),e);
        List<class_3222> quedan=new ArrayList<>(); for(class_3222 q:todos(s)) if(de(q).equals(id)) quedan.add(q);
        if(tamano(s,id)<=1){ for(class_3222 q:quedan){ q.method_5738(id); q.method_5738(LIDER); decir(q,"La party se deshizo.",class_124.field_1080); } e=b.method_1153(id); if(e!=null) b.method_1191(e); }
        else if(l&&!quedan.isEmpty()){ quedan.get(0).method_5780(LIDER); decirParty(s,id,nombre(quedan.get(0))+" ahora lidera la party.",class_124.field_1065); }
    }
    static void accion(MinecraftServer s,class_3222 yo,Accion a){
        class_3222 el=buscar(s,a.quien()); String mia=de(yo);
        switch(a.que()){
            case "invitar" -> {
                if(el==null||el==yo) return;
                if(!de(el).isEmpty()){ decir(yo,nombre(el)+" ya est\u00e1 en una party.",class_124.field_1061); return; }
                if(!mia.isEmpty()&&tamano(s,mia)>=MAX){ decir(yo,"Tu party ya est\u00e1 llena ("+MAX+").",class_124.field_1061); return; }
                Invita ya=INVITA.get(el.method_5667()); if(ya!=null&&ya.de.equals(yo.method_5667())&&ya.hasta>System.currentTimeMillis()) return;
                INVITA.put(el.method_5667(),new Invita(yo.method_5667(),System.currentTimeMillis()+DURA));
                decir(yo,"Invitaste a "+nombre(el)+" a tu party.",class_124.field_1060);
                decir(el,nombre(yo)+" te invit\u00f3 a su party. Pulsa TAB para aceptar.",class_124.field_1065);
                el.method_17356(class_3417.field_14627,class_3419.field_15250,.7f,1.3f);
            }
            case "aceptar" -> {
                Invita i=INVITA.remove(yo.method_5667()); if(i==null||i.hasta<System.currentTimeMillis()){ decir(yo,"Esa invitaci\u00f3n ya no vale.",class_124.field_1061); return; }
                class_3222 de=buscar(s,i.de); if(de==null){ decir(yo,"Quien te invit\u00f3 ya no est\u00e1.",class_124.field_1061); return; }
                if(!mia.isEmpty()) return;
                String id=de(de); if(id.isEmpty()){ id=P+UUID.randomUUID().toString().substring(0,8); de.method_5780(id); de.method_5780(LIDER); if(de.method_5781()==null) unir(s,de,id); }
                else if(tamano(s,id)>=MAX){ decir(yo,"Esa party ya est\u00e1 llena ("+MAX+").",class_124.field_1061); return; }
                yo.method_5780(id); if(yo.method_5781()==null) unir(s,yo,id);
                decirParty(s,id,nombre(yo)+" entr\u00f3 en la party. Ya no se hacen da\u00f1o entre ustedes.",class_124.field_1060);
            }
            case "rechazar" -> { Invita i=INVITA.remove(yo.method_5667()); class_3222 de=i==null?null:buscar(s,i.de); if(de!=null) decir(de,nombre(yo)+" no acept\u00f3 la invitaci\u00f3n.",class_124.field_1080); }
            case "salir" -> { if(mia.isEmpty()) return; decirParty(s,mia,nombre(yo)+" sali\u00f3 de la party.",class_124.field_1080); sacar(s,yo); }
            case "expulsar" -> { if(el==null||el==yo||mia.isEmpty()||!lider(yo)||!de(el).equals(mia)) return; decirParty(s,mia,nombre(el)+" fue expulsado de la party.",class_124.field_1080); sacar(s,el); }
            default -> {}
        }
    }
    /** Tras la cinematica (equipo rojo) o al reconectar, cada uno vuelve a su equipo. */
    static void tic(MinecraftServer s){
        long t=System.currentTimeMillis(); INVITA.values().removeIf(i->i.hasta<t);
        for(class_3222 p:todos(s)){ String id=de(p); class_268 e=p.method_5781();
            if(!id.isEmpty()&&e==null) unir(s,p,id);
            else if(id.isEmpty()&&e!=null&&e.method_1197().startsWith(P)) s.method_3845().method_1157(p.method_5820(),e); }
    }
}
