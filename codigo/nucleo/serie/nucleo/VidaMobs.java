package serie.nucleo;
import java.util.*;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.*;
import org.joml.Matrix4f;
/** Barra de vida sobre los mobs que recibieron un golpe hace poco. */
final class VidaMobs {
    private static final int LUZ=15728880; private static final long DURA=8000,SALE=600; private static final double LEJOS=40;
    private static final Map<Integer,Dato> D=new HashMap<>();
    private static final class Dato{ long golpe; float rastro=1; }
    static void tic(class_310 mc){
        if(mc.field_1687==null){ D.clear(); return; } long t=System.currentTimeMillis();
        for(class_1297 e:mc.field_1687.method_18112()) if(e instanceof class_1309 v&&v.field_6235>0&&vale(v)) D.computeIfAbsent(e.method_5628(),k->new Dato()).golpe=t;
        for(var i=D.entrySet().iterator();i.hasNext();){ var x=i.next(); Dato d=x.getValue(); if(t-d.golpe>DURA||!(mc.field_1687.method_8469(x.getKey()) instanceof class_1309 v)){ i.remove(); continue; }
            float r=parte(v); d.rastro=r>=d.rastro?r:Math.max(r,d.rastro-.03f); }
    }
    /** Fuera jugadores (tienen la party), soportes, muneco de prueba y los jefes con barra propia. */
    private static boolean vale(class_1309 v){ return !(v instanceof class_1657||v instanceof class_1531||v instanceof class_1510||v instanceof class_1528)&&!v.method_5767()&&!class_7923.field_41177.method_10221(v.method_5864()).method_12836().equals("dummmmmmy"); }
    private static float parte(class_1309 v){ return Math.max(0,Math.min(1,v.method_6032()/Math.max(1,v.method_6063()))); }
    static void pintar(WorldRenderContext c){
        class_310 mc=class_310.method_1551(); if(D.isEmpty()||mc.field_1690.field_1842||mc.field_1687==null) return; class_4587 m=c.matrixStack(); if(m==null) return;
        class_243 o=c.camera().method_19326(); float p=c.tickCounter().method_60637(false); var b=mc.method_22940().method_23000(); class_327 f=mc.field_1772; long t=System.currentTimeMillis(); boolean algo=false;
        for(var x:D.entrySet()){
            if(!(mc.field_1687.method_8469(x.getKey()) instanceof class_1309 v)||v.method_5767()) continue; class_243 q=v.method_30950(p); double l=q.method_1022(o); if(l>LEJOS) continue;
            float a=Math.min(1,(DURA-(t-x.getValue().golpe))/(float)SALE); if(a<=.05f) continue; algo=true; float r=parte(v),k=.025f*(float)Math.max(1,Math.min(3,l/6.5));
            m.method_22903(); m.method_22904(q.field_1352-o.field_1352,q.field_1351-o.field_1351+v.method_17682()+(v.method_16914()?.85:.5),q.field_1350-o.field_1350); m.method_22907(c.camera().method_23767()); m.method_22905(k,-k,k);
            Matrix4f z=m.method_23760().method_23761(); class_4588 g=b.getBuffer(class_1921.method_49045());
            int w=22,n=Math.round(r*2*w),h=Math.round(x.getValue().rastro*2*w),col=r>.6f?0x5FC23A:r>.3f?0xE8B02E:0xE03028;
            caja(z,g,-w-2,-2,w+2,7,0,0x0C0604,a); caja(z,g,-w-1,-1,w+1,6,.01f,0xB8863B,a); caja(z,g,-w,0,w,5,.02f,0x2A0C0C,a); if(h>n) caja(z,g,-w+n,0,-w+h,5,.03f,0xFFE7C0,a); if(n>0){ caja(z,g,-w,0,-w+n,5,.03f,col,a); caja(z,g,-w,0,-w+n,1.2f,.04f,0xFFFFFF,a*.35f); }
            String s=(int)Math.ceil(v.method_6032())+"/"+(int)Math.ceil(v.method_6063()); int color=(int)(a*255)<<24|0xFFFFFF;
            m.method_22904(0,-13,.05); m.method_22905(1.25f,1.25f,1.25f);
            f.method_37296(class_2561.method_43470(s).method_30937(),-f.method_1727(s)/2f,0,color,(int)(a*255)<<24|0x140806,m.method_23760().method_23761(),b,LUZ);
            m.method_22909();
        }
        if(algo) b.method_22993();
    }
    private static void caja(Matrix4f m,class_4588 g,float x,float y,float u,float v,float z,int c,float a){ int r=c>>16&255,e=c>>8&255,b=c&255,k=(int)(a*255); float[][] p={{x,y},{x,v},{u,v},{u,y}}; for(float[] q:p) g.method_22918(m,q[0],q[1],z).method_1336(r,e,b,k).method_60803(LUZ); }
}
