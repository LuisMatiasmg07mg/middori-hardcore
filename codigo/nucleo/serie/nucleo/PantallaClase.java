package serie.nucleo;
import com.github.theredbrain.rpgclassselection.registry.KeyBindingsRegistry;
import java.util.*;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.*;
/** Tres pantallas: elegir clase (lobby), habilidades y puntos (mundo). Se dibuja en un lienzo fijo que se ajusta a la ventana. */
public final class PantallaClase extends class_437 {
    private static final int W=420,H=236,ORO=0xFFF5CF7A,TXT=0xFFF1E3C4,TENUE=0xFFCDBB95,GRIS=0xFFA99A80,VERDE=0xFFA5D56B,ROJO=0xFFF09A86,AZUL=0xFF8FC3F2;
    private static final int F_CAJA=0xFF2B1F17,F_FONDO=0xFF15100D,F_NO=0xFF181210,F_SI=0xFF5A3D17,B_CAJA=0xFF5D4322,B_ORO=0xFFF0B94A,B_CLARO=0xFFFFF3CF,B_AZUL=0xFF4F8FD0;
    private record Zona(int x,int y,int w,int h,Runnable r){}
    private static final Map<String,class_1799> OBJ=new HashMap<>(); private static int pestana=0;
    private final boolean lobby; private final List<Zona> zonas=new ArrayList<>(); private int clase=-1,ini=-1,ver=-1; private double k=1,ox,oy; private int mx,my; private class_332 g; private class_327 f;
    PantallaClase(boolean lobby){ super(class_2561.method_43470("Clase")); this.lobby=lobby; }
    @Override protected void method_25426(){
        if(lobby&&clase<0){ Estado e=Estado.de(field_22787.field_1724); if(e!=null){ clase=e.clase; ini=e.nuevo?-1:e.ini; } else clase=0; }
        double gs=field_22787.method_22683().method_4495(); k=Math.min(1.5,Math.min((field_22789-4)/(double)W,(field_22790-4)/(double)H)); double en=Math.floor(k*gs+1e-6)/gs; if(en>k*.8) k=en; ox=Math.round((field_22789-W*k)/2*gs)/gs; oy=Math.round((field_22790-H*k)/2*gs)/gs;
    }
    private boolean en(int x,int y,int w,int h){ return mx>=x&&mx<x+w&&my>=y&&my<y+h; }
    private void caja(int x,int y,int w,int h,int fondo,int borde){ g.method_25294(x,y,x+w,y+h,borde); g.method_25294(x+1,y+1,x+w-1,y+h-1,fondo); }
    private void zona(int x,int y,int w,int h,Runnable r){ zonas.add(new Zona(x,y,w,h,r)); }
    private int ancho(String t,float s){ return Math.round(f.method_1727(t)*s); }
    private void txt(String t,double x,double y,int c,float s){ var m=g.method_51448(); m.method_22903(); m.method_22904(x,y,0); m.method_22905(s,s,1); g.method_51433(f,t,0,0,c,true); m.method_22909(); }
    private void centro(String t,double x,double y,int c,float s){ txt(t,x-ancho(t,s)/2.0,y,c,s); }
    /** Parrafo que baja de linea; devuelve la altura usada. */
    private int parrafo(String t,int x,int y,int w,int c,float s,boolean medio){
        int alto=Math.round(10*s); int n=0; StringBuilder l=new StringBuilder(); List<String> r=new ArrayList<>();
        for(String p:t.split(" ")){ if(l.length()>0&&ancho(l+" "+p,s)>w){ r.add(l.toString()); l.setLength(0); } if(l.length()>0) l.append(' '); l.append(p); } r.add(l.toString());
        for(String q:r){ if(medio) centro(q,x+w/2.0,y+n*alto,c,s); else txt(q,x,y+n*alto,c,s); n++; } return n*alto;
    }
    private int dato(String t,String v,int x,int y,int w,int c){ txt(t,x,y,c,.8f); int a=ancho(t+" ",.8f)+2; return Math.max(10,parrafo(v,x+a,y,w-a,TXT,.8f,false))+2; }
    private void icono(String t,int x,int y,int l,boolean apagado){
        if(t.startsWith("item:")){ var m=g.method_51448(); m.method_22903(); m.method_46416(x,y,0); m.method_22905(l/16f,l/16f,1); g.method_51427(OBJ.computeIfAbsent(t,q->((class_1792)class_7923.field_41178.method_10223(class_2960.method_60654(q.substring(5)))).method_7854()),0,0); m.method_22909(); }
        else { if(apagado) g.method_51422(.32f,.3f,.28f,1); g.method_25293(class_2960.method_60654(t),x,y,l,l,0,0,l,l,l,l); if(apagado) g.method_51422(1,1,1,1); }
    }
    private void pide(String q,int n){ ClientPlayNetworking.send(new Elige(q,n)); }
    @Override public void method_25420(class_332 g,int a,int b,float t){ g.method_25294(0,0,field_22789,field_22790,0x90000000); }
    @Override public void method_25394(class_332 g,int a,int b,float t){
        method_25420(g,a,b,t); this.g=g; f=field_22787.field_1772; mx=(int)Math.floor((a-ox)/k); my=(int)Math.floor((b-oy)/k); zonas.clear();
        var m=g.method_51448(); m.method_22903(); m.method_22904(ox,oy,0); m.method_22905((float)k,(float)k,1);
        g.method_25294(-2,-2,W+2,H+2,0xFF0A0705); g.method_25294(-1,-1,W+1,H+1,0xFFB8862F); g.method_25294(0,0,W,H,0xFF1F1611);
        Estado e=Estado.de(field_22787.field_1724); if(lobby) elegir(e); else if(e!=null){ vigila(e); pestanas(e); if(pestana==0) habilidades(e); else if(pestana==1) talentos(e); else puntos(e); }
        m.method_22909();
    }
    private void elegir(Estado e){
        centro("ELIGE TU CLASE",W/2.0,6,ORO,1.1f);
        for(int i=0;i<8;i++){ int x=6+i*51,j=i; boolean s=i==clase,h=en(x,20,50,36); caja(x,20,50,36,s?F_SI:F_CAJA,s?B_ORO:h?0xFFD9A441:B_CAJA); icono(Arbol.CLASES[i].icono(),x+17,24,16,false); centro(Arbol.CLASES[i].nombre(),x+25,44,s?0xFFFFFFFF:TXT,.75f); zona(x,20,50,36,()->{ if(clase!=j){ clase=j; Estado y=Estado.de(field_22787.field_1724); ini=y!=null&&!y.nuevo&&y.clase==j?y.ini:-1; } }); }
        Arbol.Clase c=Arbol.CLASES[clase]; caja(6,60,202,148,F_FONDO,B_CAJA); caja(212,60,202,148,F_FONDO,B_CAJA);
        icono(c.icono(),13,67,24,false); txt(c.nombre(),43,68,ORO,1.35f); txt(c.tipo()=='f'?"Sus habilidades gastan hambre":"Usa maná y runas",43,82,c.tipo()=='f'?0xFFE8A060:AZUL,.75f);
        int y=97; y+=parrafo(c.desc(),13,y,188,TXT,.85f,false)+5;
        y+=dato("Fuerte:",c.fuerte(),13,y,188,VERDE)+1; y+=dato("Débil:",c.debil(),13,y,188,ROJO)+1; y+=dato("Armadura:",c.armadura(),13,y,188,ORO)+1; dato("Arma inicial:",c.arma(),13,y,188,ORO);
        txt("Elige con cuál empiezas",219,66,ORO,.9f);
        for(int i=0;i<2;i++){ int x=218,yy=78+i*41,j=i; Arbol.Hab h=c.hab()[i]; boolean s=ini==i; caja(x,yy,190,38,s?F_SI:F_CAJA,s?B_ORO:en(x,yy,190,38)?0xFFD9A441:B_AZUL); icono(h.icono(),x+4,yy+3,32,false); txt(h.nombre(),x+41,yy+5,s?0xFFFFFFFF:TXT,.9f); parrafo(h.desc(),x+41,yy+17,144,TENUE,.75f,false); zona(x,yy,190,38,()->ini=j); }
        txt("Después se abren al subir de nivel",219,163,TENUE,.75f); String enc=null;
        for(int i=2;i<6;i++){ int x=218+(i-2)*48; icono(c.hab()[i].icono(),x+2,172,20,true); txt("Nv "+Arbol.NIVEL[i],x+24,179,GRIS,.7f); if(en(x,170,47,24)) enc=c.hab()[i].nombre()+": "+c.hab()[i].desc(); }
        if(enc!=null) parrafo(enc,219,195,188,TXT,.7f,false); else txt("La otra inicial se abre en el nivel 3.",219,197,GRIS,.7f);
        boolean ya=e!=null&&!e.nuevo&&e.clase==clase&&e.ini==ini,ok=ini>=0&&!ya; String t=ini<0?"Toca una de las dos habilidades":ya?"Ya eres "+c.nombre()+" con "+c.hab()[ini].nombre():"Ser "+c.nombre()+" con "+c.hab()[ini].nombre();
        caja(6,212,408,19,ok?en(6,212,408,19)?0xFF3F7A35:0xFF2F5E28:F_NO,ok?0xFF8FD070:B_CAJA); centro(t,W/2.0,218,ok?0xFFFFFFFF:GRIS,.95f); if(ok) zona(6,212,408,19,()->{ pide("clase",clase*2+ini); method_25419(); });
    }
    private void pestanas(Estado e){
        String[] n={"Habilidades","Talentos","Personaje"},d={"Se abren solas con el nivel","Mejoran tus habilidades","Vida, daño y recursos"}; int[] col={0xFF1D3A57,0xFF45285C,F_SI};
        for(int i=0;i<3;i++){ int x=6+i*137,j=i; boolean s=pestana==i; caja(x,5,134,24,s?col[i]:F_CAJA,s?B_ORO:en(x,5,134,24)?0xFFD9A441:B_CAJA); txt(n[i],x+6,8,s?0xFFFFFFFF:TXT,.95f); txt(d[i],x+6,19,TENUE,.68f); int q=i==1?e.libreTal():i==2?e.librePt():0; if(q>0){ int w=Math.max(13,ancho(""+q,.85f)+8); caja(x+130-w,8,w,13,0xFF7A1E16,B_ORO); centro(""+q,x+130-w/2.0,11,0xFFFFFFFF,.85f); } zona(x,5,134,24,()->pestana=j); }
    }
    /** Cuenta lo gastado hace menos de un minuto para ofrecer deshacerlo; el servidor lo vuelve a comprobar. */
    private static int hechos=0; private static long cuando; private int previo=-1;
    private void vigila(Estado e){ int t=e.gastaPt()+e.gastaTal(); long a=System.currentTimeMillis(); if(a-cuando>Progreso.DESHACER) hechos=0; if(previo>=0&&t>previo){ hechos+=t-previo; cuando=a; } else if(previo>=0&&t<previo) hechos=Math.max(0,hechos-(previo-t)); previo=t; }
    private void saldo(String q,int n,boolean gastado,String nota){
        txt(q,7,35,TXT,.9f); txt(""+n,7+ancho(q,.9f),33,n>0?ORO:GRIS,1.25f);
        if(hechos>0){ String t="Deshacer ("+(Progreso.DESHACER-System.currentTimeMillis()+cuando)/1000+" s)"; int w=ancho(t,.8f)+12,x=W-6-w; boolean h=en(x,31,w,14); caja(x,31,w,14,h?0xFF6B2F22:0xFF4A2018,h?B_CLARO:ROJO); txt(t,x+6,35,0xFFFFFFFF,.8f); zona(x,31,w,14,()->pide("deshacer",0)); return; }
        String z=n==0&&gastado?"Para cambiarlos: Orbe del Olvido (1 diamante y 4 frascos de experiencia)":nota; txt(z,W-7-ancho(z,.7f),36,GRIS,.7f); }
    private static final Map<String,String> DESC=new HashMap<>();
    /** Texto del mod ya con sus numeros. */
    private String describe(String id){ return DESC.computeIfAbsent(id,q->{ StringBuilder b=new StringBuilder(); class_2960 i=class_2960.method_60654(q);
        try{ ArrayList<class_2561> l=new ArrayList<>(); var y=field_22787.field_1724; for(class_2561 t:net.spell_engine.client.gui.SpellTooltip.spellDescriptionWithDetails(i,y,class_1799.field_8037,0)){ String z=t.getString().strip(); if(!z.isEmpty()){ if(b.length()>0) b.append(b.charAt(b.length()-1)=='.'?" ":". "); b.append(z); } } }catch(Throwable t){ b.setLength(0); }
        return b.length()>0?b.toString():class_2561.method_43471("spell."+i.method_12836()+"."+i.method_12832()+".description").getString(); }); }
    private String titulo(String id){ class_2960 i=class_2960.method_60654(id); return class_2561.method_43471("spell."+i.method_12836()+"."+i.method_12832()+".name").getString(); }
    private int tal=-1;
    private void talento(Estado e,int n,int x,int y,int w,int h,String icono){
        boolean t=e.tiene(n),ok=e.traba(n).isEmpty(),pu=ok&&e.libreTal()>=Arbol.CUESTA,en=en(x,y,w,h); if(en) tal=n;
        caja(x,y,w,h,t?0xFF4A2F63:ok?F_CAJA:F_NO,en?B_CLARO:t?0xFFC58BEF:pu?B_ORO:B_CAJA); int c=t?0xFFFFFFFF:ok?TXT:GRIS; String q=n<6?"Mejora":titulo(Arbol.talento(e.clase,n)); int dx=0;
        if(icono!=null){ icono(icono,x+3,y+(h-16)/2,16,!t&&!ok); dx=19; } int an=w-dx-4; float s=.68f; for(String z:q.split(" ")) s=Math.min(s,an/(float)f.method_1727(z)); int lin=ancho(q,s)>an?2:1; parrafo(q,x+dx+2,y+(h-lin*7)/2,an,c,s,true); if(pu) zona(x,y,w,h,()->pide("tal",n));
    }
    private void talentos(Estado e){
        saldo("Puntos de talento: ",e.libreTal(),e.tal!=0,"1 cada 5 niveles, y 1 por el Nether, el End y cada jefe (hasta 3)"); Arbol.Clase c=e.datos(); if(tal<0) tal=0;
        for(int i=0;i<6;i++){
            int x=6+i*69; boolean a=e.abierta(i); caja(x,47,63,26,a?F_CAJA:F_NO,e.puesta(i)?B_ORO:a?B_AZUL:B_CAJA); icono(c.hab()[i].icono(),x+20,49,22,!a); if(!a) txt("Nv "+(i<2?Arbol.NIVEL_OTRA:Arbol.NIVEL[i]),x+44,64,GRIS,.55f);
            g.method_25294(x+30,73,x+33,77,e.tiene(i)?0xFFC58BEF:B_CAJA); talento(e,i,x,77,63,15,null); g.method_25294(x+30,92,x+33,96,e.tiene(i)?0xFFC58BEF:B_CAJA); talento(e,6+i*2,x,96,63,20,null); talento(e,7+i*2,x,119,63,20,null);
        }
        for(int t=0;t<3;t++){ int x=6+t*139; txt("Pasiva, nivel "+Arbol.NIVEL_PASIVA[t],x+1,144,e.max>=Arbol.NIVEL_PASIVA[t]?ORO:GRIS,.72f); for(int p=0;p<2;p++){ int n=18+t*2+p; String id=Arbol.talento(e.clase,n); talento(e,n,x+p*66,153,64,24,"skill_tree_rpgs:textures/spell/"+id.substring(16)+".png"); } }
        String id=Arbol.talento(e.clase,tal),no=e.traba(tal); caja(6,182,408,49,F_FONDO,B_CAJA); txt(titulo(id),12,186,ORO,.9f);
        String es=e.tiene(tal)?"Aprendido":!no.isEmpty()?no:e.libreTal()<Arbol.CUESTA?"Te faltan puntos":"Toca para aprenderlo"; txt(es,W-12-ancho(es,.75f),187,e.tiene(tal)?0xFFC58BEF:no.isEmpty()&&e.libreTal()>=Arbol.CUESTA?VERDE:ROJO,.75f); parrafo(describe(id),12,198,396,TXT,.75f,false);
    }
    private void habilidades(Estado e){
        Arbol.Clase c=e.datos(); txt("Toca una para ponerla o quitarla",7,35,ORO,.85f); String nv=c.nombre()+", nivel "+field_22787.field_1724.field_7520; txt(nv,W-7-ancho(nv,.85f),35,TENUE,.85f); if(ver<0) ver=e.eq.length>0?e.eq[0]:0;
        for(int i=0;i<6;i++){
            int x=6+i*69,j=i; boolean a=e.abierta(i),p=e.puesta(i),h=en(x,46,63,76); if(h) ver=i;
            caja(x,46,63,76,p?0xFF3F2D16:a?F_CAJA:F_NO,h?B_CLARO:p?B_ORO:a?B_AZUL:B_CAJA); icono(c.hab()[i].icono(),x+15,51,32,!a); parrafo(c.hab()[i].nombre(),x+2,87,59,a?TXT:GRIS,.75f,true);
            centro(p?"Puesta":a?"Disponible":"Nivel "+(i<2?Arbol.NIVEL_OTRA:Arbol.NIVEL[i]),x+31.5,111,p?B_ORO:a?AZUL:GRIS,.75f); zona(x,46,63,76,()->pide("hab",j));
        }
        caja(6,128,150,82,F_FONDO,B_CAJA); txt("Las que llevas puestas",12,134,ORO,.85f);
        for(int i=0;i<Arbol.LLEVA;i++){ int x=12+i*35; boolean hay=i<e.eq.length; caja(x,148,33,33,F_CAJA,hay?B_ORO:B_CAJA); if(hay){ int q=e.eq[i]; icono(c.hab()[q].icono(),x+4,152,25,false); if(en(x,148,33,33)) ver=q; zona(x,148,33,33,()->pide("hab",q)); } g.method_25294(x+24,172,x+32,180,0xE015100D); txt(""+(i+1),x+26,173,ORO,.75f); }
        parrafo("Se cambian fuera de combate.",12,190,138,GRIS,.75f,false);
        Arbol.Hab h=c.hab()[ver]; caja(160,128,254,82,F_FONDO,B_CAJA); icono(h.icono(),167,135,32,!e.abierta(ver)); txt(h.nombre(),206,135,ORO,1.05f); int y=149; y+=parrafo(h.desc(),206,y,202,TXT,.85f,false)+4;
        String co=c.tipo()=='f'?"Gasta "+Arbol.HAMBRE[ver]+" hambre":"Cuesta "+Arbol.RUNAS[ver]+(Arbol.RUNAS[ver]==1?" runa":" runas")+", o "+Arbol.MANA[ver]+" de maná si no tienes runas"; y+=parrafo(co,206,y,202,c.tipo()=='f'?0xFFE8A060:AZUL,.8f,false)+4;
        if(!e.abierta(ver)) txt("Se abre en el nivel "+(ver<2?Arbol.NIVEL_OTRA:Arbol.NIVEL[ver]),206,y,ROJO,.8f);
        centro("Llevas "+e.eq.length+" de "+Arbol.LLEVA+". Tu arma trae aparte su golpe o hechizo básico.",W/2.0,219,TENUE,.8f);
    }
    private void puntos(Estado e){
        saldo("Puntos de personaje: ",e.librePt(),e.gastaPt()>0,"1 punto por nivel, hasta el nivel 20");
        Arbol.Rama[] r=Arbol.ramas(e.tipo()); List<String> res=new ArrayList<>();
        for(int a=0;a<3;a++){
            int x=6+a*139; centro(r[a].nombre(),x+65,48,ORO,.9f);
            for(int b=0;b<3;b++){
                int n=a*3+b,y=59+b*51,v=e.pt[n]; Arbol.Nodo o=r[a].nodos()[b]; boolean ab=Arbol.abierto(e.pt,n),ll=v==o.max(),pu=ab&&!ll&&e.librePt()>0,h=en(x,y,130,43);
                if(b>0) g.method_25294(x+63,y-8,x+67,y,ab?B_ORO:B_CAJA);
                caja(x,y,130,43,ll?0xFF4A3416:ab?F_CAJA:F_NO,h&&pu?B_CLARO:ll||pu?B_ORO:B_CAJA); icono(o.icono(),x+5,y+11,20,!ab); txt(o.nombre(),x+30,y+4,ab?TXT:GRIS,.85f); parrafo(ab?o.texto():"Pon 3 en "+r[a].nodos()[b-1].nombre(),x+30,y+14,97,ab?TENUE:GRIS,.7f,false);
                for(int z=0;z<o.max();z++){ int px=x+30+z*12; g.method_25294(px,y+36,px+10,y+41,0xFF8A6630); if(z>=v) g.method_25294(px+1,y+37,px+9,y+40,F_NO); else g.method_25294(px+1,y+37,px+9,y+40,B_ORO); }
                if(pu) zona(x,y,130,43,()->pide("pt",n)); if(v>0) res.add(o.resumen().replace("#",num(v*o.valor())));
            }
        }
        parrafo(res.isEmpty()?"Tu personaje aún no tiene mejoras. Toca una para gastar un punto.":String.join("   ",res),7,212,406,res.isEmpty()?GRIS:VERDE,.78f,true);
    }
    private static String num(double v){ return v==Math.rint(v)?""+(int)v:(""+Math.round(v*10)/10.0).replace('.',','); }
    @Override public boolean method_25402(double a,double b,int boton){
        if(boton==0){ mx=(int)Math.floor((a-ox)/k); my=(int)Math.floor((b-oy)/k); for(Zona z:List.copyOf(zonas)) if(en(z.x,z.y,z.w,z.h)){ field_22787.method_1483().method_4873(class_1109.method_47978(class_3417.field_15015,1)); z.r.run(); return true; } }
        return super.method_25402(a,b,boton);
    }
    @Override public boolean method_25421(){ return false; }
    @Override public boolean method_25404(int t,int s,int m){ if(KeyBindingsRegistry.openClassSelectionScreen.method_1417(t,s)||field_22787.field_1690.field_1822.method_1417(t,s)){ method_25419(); return true; } return super.method_25404(t,s,m); }
}
