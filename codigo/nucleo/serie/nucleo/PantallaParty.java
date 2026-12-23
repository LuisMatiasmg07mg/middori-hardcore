package serie.nucleo;
import java.util.*;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.*;
/** Se abre con TAB: todos los conectados, su vida y los botones de la party. */
public final class PantallaParty extends class_437 {
    private static final int W=290,F=26; private String firma="";
    PantallaParty(){ super(class_2561.method_43470("Party")); }
    private List<Aliados.Uno> filas(){
        List<Aliados.Uno> l=new ArrayList<>(Cliente.lista); UUID yo=field_22787.field_1724.method_5667(); String mia=Cliente.miParty();
        l.sort(Comparator.comparingInt((Aliados.Uno u)->u.id().equals(yo)?0:!mia.isEmpty()&&u.party().equals(mia)?1:2).thenComparing(Aliados.Uno::nombre,String.CASE_INSENSITIVE_ORDER));
        int caben=Math.max(1,(field_22790-100)/F); return l.size()>caben?l.subList(0,caben):l;
    }
    private int x0(){ return field_22789/2-W/2; }
    private int y0(){ return Math.max(34,(field_22790-filas().size()*F-60)/2); }
    private String firma(){ StringBuilder b=new StringBuilder(Cliente.invita); for(var u:filas()) b.append(u.id()).append(u.party()).append(u.lider()); return b.toString(); }
    private void boton(String t,int x,int y,int w,String que,UUID id,boolean activo){
        class_4185 b=class_4185.method_46430(class_2561.method_43470(t),k->{ ClientPlayNetworking.send(new Accion(que,id)); if(que.equals("invitar")){ k.field_22763=false; k.method_25355(class_2561.method_43470("Invitado")); } }).method_46434(x,y,w,18).method_46431();
        b.field_22763=activo; method_37063(b);
    }
    @Override protected void method_25426(){
        firma=firma(); UUID yo=field_22787.field_1724.method_5667(); String mia=Cliente.miParty(); int x=x0(),y=y0(); boolean lidero=false; int n=0;
        for(var u:Cliente.lista){ if(!mia.isEmpty()&&u.party().equals(mia)) n++; if(u.id().equals(yo)) lidero=u.lider(); }
        for(var u:filas()){
            if(!u.id().equals(yo)){
                if(u.party().isEmpty()) boton("Invitar",x+W-76,y+4,70,"invitar",u.id(),n<Party.MAX);
                else if(lidero&&u.party().equals(mia)) boton("Expulsar",x+W-76,y+4,70,"expulsar",u.id(),true);
            } else if(!mia.isEmpty()) boton("Salir",x+W-76,y+4,70,"salir",yo,true);
            y+=F;
        }
        if(!Cliente.invita.isEmpty()&&mia.isEmpty()){ boton("Aceptar",field_22789/2-84,y+24,80,"aceptar",yo,true); boton("Rechazar",field_22789/2+4,y+24,80,"rechazar",yo,true); }
    }
    @Override public void method_25420(class_332 g,int mx,int my,float t){
        int x=x0(),y=y0(),n=filas().size(); boolean inv=!Cliente.invita.isEmpty()&&Cliente.miParty().isEmpty();
        g.method_25294(0,0,field_22789,field_22790,0x60000000); int b=y+n*F+(inv?48:20);
        g.method_25294(x-7,y-25,x+W+7,b+7,0xFFC8963F); g.method_25294(x-6,y-24,x+W+6,b+6,0xF0140C0A);
    }
    @Override public void method_25394(class_332 g,int mx,int my,float t){
        if(!firma.equals(firma())){ method_37067(); method_25426(); }
        super.method_25394(g,mx,my,t);
        class_327 f=field_22787.field_1772; UUID yo=field_22787.field_1724.method_5667(); String mia=Cliente.miParty(); int x=x0(),y=y0(),n=0; for(var u:Cliente.lista) if(!mia.isEmpty()&&u.party().equals(mia)) n++;
        g.method_51433(f,"JUGADORES",x,y-17,0xFFF0B84A,true); String d=mia.isEmpty()?"Sin party":"Tu party: "+n+"/"+Party.MAX; g.method_51433(f,d,x+W-f.method_1727(d),y-17,0xFFB8B0A4,true);
        for(var u:filas()){
            boolean amigo=!mia.isEmpty()&&u.party().equals(mia);
            g.method_25294(x,y,x+W,y+F-2,amigo?0x60305A28:0x50403028);
            class_640 e=field_22787.method_1562()==null?null:field_22787.method_1562().method_2871(u.id()); if(e!=null) class_7532.method_52722(g,e.method_52810(),x+4,y+4,16);
            g.method_51433(f,f.method_27523(u.nombre(),88)+(u.lider()?" \u2605":""),x+25,y+8,amigo?0xFF7CE06A:0xFFFFFFFF,true);
            int bx=x+130,bw=76; float k=u.max()>0?Math.min(1,u.vida()/u.max()):0; g.method_25294(bx-1,y+6,bx+bw+1,y+18,0xFF000000); g.method_25294(bx,y+7,bx+bw,y+17,0xFF2A0E0E); if(u.vivo()) g.method_25294(bx,y+7,bx+Math.round(bw*k),y+17,0xFFC2282C);
            String v=u.vivo()?(int)Math.ceil(u.vida()+u.extra())+"/"+(int)Math.ceil(u.max()):"CA\u00cdDO"; g.method_51433(f,v,bx+bw/2-f.method_1727(v)/2,y+8,0xFFFFFFFF,true);
            if(!u.id().equals(yo)&&!u.party().isEmpty()&&!amigo) g.method_51433(f,"En otra party",x+W-74,y+8,0xFF9A9288,true);
            y+=F;
        }
        String p=!Cliente.invita.isEmpty()&&mia.isEmpty()?Cliente.invita+" te invita a su party":Cliente.lista.size()<2?"Cuando entre alguien podr\u00e1s invitarlo aqu\u00ed":"En la misma party no se hacen da\u00f1o y se ven en el mapa";
        g.method_51433(f,p,field_22789/2-f.method_1727(p)/2,y+7,0xFFE8D8B0,true);
    }
    @Override public boolean method_25421(){ return false; }
    @Override public boolean method_25404(int k,int s,int m){ if(field_22787.field_1690.field_1907.method_1417(k,s)){ Cliente.soltar=true; method_25419(); return true; } return super.method_25404(k,s,m); }
}
