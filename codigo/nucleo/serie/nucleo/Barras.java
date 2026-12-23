package serie.nucleo;
import com.cleannrooster.rpgmana.api.ManaInterface;
import net.minecraft.*;
/** Vida a la izquierda; comida a la derecha con la saturacion en el borde de abajo, y el mana encima. */
public final class Barras {
    private static float rastro=1; private static final int ANCHO=81,IC=12;
    private static final String[] CORAZON={".##...##.","#ab#.#aa#","#baaaaaa#","#aaaaaac#",".#aaaac#.","..#aac#..","...#c#...","....#...."},
        GOTA={"....#....","...#b#...","..#baa#..",".#baaaa#.",".#baaac#.",".#aaacc#.","..#ccc#..","...###..."},
        MUSLO={"....####.","...#bba#.","..#baaaa#","..#aaaac#","..#aaacc#",".#d#ccc#.","#dd####..",".##......"};
    private static void icono(class_332 g,String[] d,int x,int y,int a,int b,int c,int e){
        for(int j=0;j<d.length;j++) for(int i=0;i<9;i++){ char k=d[j].charAt(i); if(k!='.') g.method_25294(x+i,y+j,x+i+1,y+j+1,k=='#'?0xFF0C0604:k=='a'?a:k=='b'?b:k=='c'?c:e); }
    }
    /** Marco completo; el icono va en el extremo de fuera. Devuelve la x donde empieza el relleno. */
    private static int marco(class_332 g,int x,int y,int luz,int fondo,boolean der){
        g.method_25294(x-1,y-1,x+82,y+11,0xFF0C0604); g.method_25294(x,y,x+81,y+1,luz); g.method_25294(x,y+9,x+81,y+10,0xFF6E4A1C); g.method_25294(x,y+1,x+1,y+9,luz); g.method_25294(x+80,y+1,x+81,y+9,0xFFB8863B);
        int c=der?x+80-IC:x+IC; g.method_25294(c,y+1,c+1,y+9,0xFFB8863B); int f=der?x+1:c+1; g.method_25294(f,y+1,f+67,y+9,fondo);
        int k=der?c+1:x+1; g.method_25294(k,y+1,k+11,y+9,0xFF1C120C); return f;
    }
    private static void relleno(class_332 g,int a,int b,int y,int br,int cl,int me,int os){ if(b<=a) return; g.method_25294(a,y,b,y+1,br); g.method_25294(a,y+1,b,y+4,cl); g.method_25294(a,y+4,b,y+7,me); g.method_25294(a,y+7,b,y+8,os); }
    private static void marcas(class_332 g,int f,int y,int n){ for(int k=1;k<n;k++){ int q=f+67*k/n; g.method_25294(q,y+6,q+1,y+9,0x90000000); } }
    private static void numero(class_332 g,String s,int f,int y,int color,float e){
        class_327 t=class_310.method_1551().field_1772; var m=g.method_51448(); m.method_22903(); m.method_46416(f+33.5f-t.method_1727(s)*e/2,y+1+(1-e)*4,0); m.method_22905(e,e,1);
        for(int[] d:new int[][]{{-1,0},{1,0},{0,-1},{0,1}}) g.method_51433(t,s,d[0],d[1],0xFF140806,false);
        g.method_51433(t,s,0,0,color,false); m.method_22909();
    }
    private static boolean late(int ms){ return System.currentTimeMillis()%ms<ms/2; }
    public static boolean hayMana(class_1657 p){ return p instanceof ManaInterface m&&m.getMaxMana()>=1; }
    public static void vida(class_332 g,class_1657 p,int x,int y0,boolean golpe){
        int y=y0-1; float m=Math.max(p.method_6063(),1),v=p.method_6032(),r=Math.min(v/m,1); rastro=r>=rastro?r:Math.max(r,rastro-.004f);
        int f=marco(g,x,y,golpe?0xFFFFFFFF:r<=.3f&&v>0&&late(700)?0xFFFF4A3A:0xFFE6C06A,0xFF2A0C0C,false),n=(int)Math.ceil(r*67),t=(int)Math.ceil(rastro*67);
        if(t>n) g.method_25294(f+n,y+1,f+t,y+9,0xFFFFD9A0);
        if(p.method_6059(class_1294.field_5920)) relleno(g,f,f+n,y+1,0xFF9A8A88,0xFF544444,0xFF382C2C,0xFF1C1414);
        else if(p.method_6059(class_1294.field_5899)) relleno(g,f,f+n,y+1,0xFFD6EE7A,0xFF86A820,0xFF5C7A14,0xFF344408);
        else if(p.method_32312()>=140) relleno(g,f,f+n,y+1,0xFFFFFFFF,0xFF7CC8E6,0xFF4A96C0,0xFF265C7C);
        else relleno(g,f,f+n,y+1,0xFFFF9A80,0xFFE02A2A,0xFFB01218,0xFF66060C);
        marcas(g,f,y,10); icono(g,CORAZON,x+2,y+1,0xFFE02A2A,0xFFFFB0A0,0xFF8A0C12,0);
        float a=p.method_6067(); String s=(int)Math.ceil(v)+"/"+(int)Math.ceil(m); if(a>0){ g.method_25294(f,y+1,f+(int)Math.ceil(Math.min(a/m,1)*67),y+3,0xFFFFD84A); s+=" +"+(int)Math.ceil(a); }
        numero(g,s,f,y,r>.3f?0xFFFFFFFF:0xFFFFE07A,1);
    }
    private static void mana(class_332 g,class_1657 p,int x,int y){
        ManaInterface i=(ManaInterface)p; double m=i.getMaxMana(),v=Math.max(0,i.getMana()); boolean poco=v<10;
        int f=marco(g,x,y,poco&&late(900)?0xFF8AB8FF:0xFFE6C06A,0xFF0C1230,true),n=(int)Math.round(Math.min(v/m,1)*67);
        relleno(g,f+67-n,f+67,y+1,0xFFB4D4FF,0xFF3C7CF0,0xFF2450C8,0xFF142C80);
        int t=(int)(System.currentTimeMillis()/45%110); if(n>6&&t<n-3) g.method_25294(f+64-t,y+2,f+67-t,y+4,0x70FFFFFF);
        icono(g,GOTA,x+70,y+1,0xFF3C7CF0,0xFFD0E6FF,0xFF1C3CA0,0); numero(g,(int)v+"/"+(int)Math.round(m),f,y,poco?0xFFA8C8FF:0xFFFFFFFF,1);
    }
    public static void comida(class_332 g,class_1657 p,int y0,int xd){
        int y=y0-1,x=xd-81; class_1702 h=p.method_7344(); int k=h.method_7586(),n=Math.min((int)Math.ceil(k*67/20f),67);
        int f=marco(g,x,y,k<=6&&late(900)?0xFFFF8A2A:0xFFE6C06A,0xFF24160A,true);
        if(p.method_6059(class_1294.field_5903)) relleno(g,f+67-n,f+67,y+1,0xFFD8E08A,0xFF8A9A30,0xFF5E6C1C,0xFF343E0C); else relleno(g,f+67-n,f+67,y+1,0xFFFFC080,0xFFE07A20,0xFFB0540E,0xFF602C06);
        marcas(g,f,y,10); icono(g,MUSLO,x+70,y+1,0xFFC8702C,0xFFF0A860,0xFF86401A,0xFFF4ECDC); numero(g,k+"/20",f,y,k>6?0xFFFFFFFF:0xFFFFE07A,1);
        boolean agua=p.method_5669()<p.method_5748();   // bajo el agua las burbujas van pegadas a la comida
        int q=Math.min((int)Math.ceil(h.method_7589()*67/20f),67);   // saturacion: linea fina en el borde de abajo
        if(q>0){ g.method_25294(f+67-q,y+8,f+67,y+9,0xFFB4FF7A); g.method_25294(f+67-q,y+9,f+67,y+10,0xFF5CD62A); }
        if(hayMana(p)) mana(g,p,x,agua?y-20:y-12);
    }
}
