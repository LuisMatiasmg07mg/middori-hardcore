package serie.nucleo;
import java.util.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.*;
import net.fabricmc.fabric.api.client.networking.v1.*;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.*;
public final class Cliente implements ClientModInitializer {
    static volatile List<Aliados.Uno> lista=List.of(); static String invita=""; static boolean soltar; private static boolean avisado,mapas;
    static String miParty(){ class_746 yo=class_310.method_1551().field_1724; if(yo!=null) for(Aliados.Uno u:lista) if(u.id().equals(yo.method_5667())) return u.party(); return ""; }
    /** Los de mi party menos yo. */
    static List<Aliados.Uno> aliados(){ class_746 yo=class_310.method_1551().field_1724; String p=miParty(); if(yo==null||p.isEmpty()) return List.of(); List<Aliados.Uno> l=new ArrayList<>(); for(Aliados.Uno u:lista) if(u.party().equals(p)&&!u.id().equals(yo.method_5667())) l.add(u); return l; }
    private static void tecla(class_310 mc){
        class_304 k=mc.field_1690.field_1907; if(mc.field_1724==null||lista.isEmpty()) return;
        if(soltar){ var c=class_3675.method_15981(k.method_1428()); if(c.method_1442()==class_3675.class_307.field_1668&&class_3675.method_15987(mc.method_22683().method_4490(),c.method_1444())) return; soltar=false; k.method_23481(false); return; }
        if(mc.field_1755==null&&k.method_1434()) mc.method_1507(new PantallaParty());
    }
    private static boolean teclas;
    /** Skill Tree solo aporta los efectos: su pantalla propia no se usa y su tecla (K) pasa a la nuestra. */
    private static void soltarK(class_310 mc){
        if(teclas||mc.field_1690==null) return; teclas=true;
        for(class_304 k:mc.field_1690.field_1839) if(k.method_1431().equals("key.puffish_skills.open")&&!k.method_1415()){ k.method_1422(class_3675.field_16237); class_304.method_1426(); }
    }
    private static final String[] FLECHA={"\u2191","\u2197","\u2192","\u2198","\u2193","\u2199","\u2190","\u2196"};
    @Override public void onInitializeClient(){
        ClientTickEvents.END_CLIENT_TICK.register(Musica::tic); ClientTickEvents.END_CLIENT_TICK.register(m->Mana.apagar()); ClientTickEvents.END_CLIENT_TICK.register(Cliente::tecla); ClientTickEvents.END_CLIENT_TICK.register(Cliente::soltarK);
        ClientPlayConnectionEvents.JOIN.register((h,x,c)->{ if(mapas) return; mapas=true; if(FabricLoader.getInstance().isModLoaded("xaerominimap")) try{ Mapa.minimapa(); }catch(Throwable e){ System.out.println("[Middori] minimapa: "+e); }
            if(FabricLoader.getInstance().isModLoaded("xaeroworldmap")) try{ Mapa.mundo(); }catch(Throwable e){ System.out.println("[Middori] mapa: "+e); } });
        ClientPlayConnectionEvents.DISCONNECT.register((h,c)->{ lista=List.of(); invita=""; avisado=false; });
        ClientPlayNetworking.registerGlobalReceiver(Aliados.ID,(m,c)->{
            lista=m.lista(); invita=m.invita();
            if(!avisado){ avisado=true; if(!m.version().equals(Nucleo.VERSION)&&c.player()!=null)
                c.player().method_7353(class_2561.method_43470("El anfitri\u00f3n usa la versi\u00f3n "+m.version()+" y t\u00fa la "+Nucleo.VERSION+". Cierren el juego y vuelvan a abrirlo para actualizar.").method_27692(class_124.field_1061),false); }
        });
        ClientPlayNetworking.registerGlobalReceiver(Abrir.ID,(m,c)->c.client().method_1507(new PantallaClase(m.lobby())));
        ClientTickEvents.END_CLIENT_TICK.register(VidaMobs::tic); net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.AFTER_ENTITIES.register(VidaMobs::pintar);
        HudRenderCallback.EVENT.register((g,t)->dibujar(g));
    }
    private static void dibujar(class_332 g){
        class_310 mc=class_310.method_1551(); class_746 yo=mc.field_1724;
        if(yo==null||mc.field_1687==null||mc.field_1690.field_1842||mc.method_53526().method_53536()) return;
        if(mc.method_1560()!=yo||mc.field_1755 instanceof PantallaParty) return;
        class_327 f=mc.field_1772; int x=4,y=Math.max(112,g.method_51443()/2-44); String dim=mc.field_1687.method_27983().method_29177().toString(); int n=0;
        for(Aliados.Uno u:aliados()){
            if(n==4) continue; n++;
            float k=u.max()>0?Math.min(1,u.vida()/u.max()):0; boolean baja=u.vivo()&&k<=.3f;
            g.method_25294(x,y,x+102,y+21,0xA0140C0A); g.method_25294(x,y,x+1,y+21,baja?0xFFFF3030:0xFFC8963F);
            class_640 e=mc.method_1562()==null?null:mc.method_1562().method_2871(u.id()); if(e!=null) class_7532.method_52722(g,e.method_52810(),x+4,y+3,15);
            String d="";
            if(u.vivo()){
                if(!u.dim().equals(dim)) d="otro mundo";
                else { double dx=u.x()-yo.method_23317(),dz=u.z()-yo.method_23321(); int m=(int)Math.sqrt(dx*dx+dz*dz);
                    double a=Math.toDegrees(Math.atan2(-dx,dz))-yo.method_36454(); d=m<4?"":FLECHA[Math.floorMod((int)Math.round(a/45),8)]+" "+m+" m"; }
            }
            int w=f.method_1727(d); g.method_51433(f,f.method_27523(u.nombre(),76-w-(w>0?3:0)),x+22,y+2,0xFFFFFFFF,true); g.method_51433(f,d,x+99-w,y+2,0xFFB8B0A4,true);
            g.method_25294(x+22,y+12,x+99,y+19,0xFF2A0E0E);
            if(u.vivo()) g.method_25294(x+22,y+12,x+22+Math.round(77*k),y+19,baja&&System.currentTimeMillis()/300%2==0?0xFFFF6A5A:0xFFC2282C);
            String v=u.vivo()?(int)Math.ceil(u.vida()+u.extra())+"/"+(int)Math.ceil(u.max()):"CA\u00cdDO";
            var p=g.method_51448(); p.method_22903(); p.method_46416(x+60.5f-f.method_1727(v)*.375f,y+12.6f,0); p.method_22905(.75f,.75f,1); g.method_51433(f,v,0,0,0xFFFFFFFF,true); p.method_22909();
            y+=24;
        }
    }
}
