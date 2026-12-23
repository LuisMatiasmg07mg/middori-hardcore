package serie.nucleo;
import java.awt.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import javax.swing.*;
/** Descarga todo, comprueba cada archivo y solo entonces lo cambia. Si algo falla, deja todo como estaba. */
public final class Ayudante {
    static void aplicar(Path raiz,BiConsumer<Integer,String> avance) throws IOException {
        Path t=raiz.resolve(".actualizar"),nuevo=t.resolve("nuevo"),viejo=t.resolve("anterior"); borrar(nuevo); borrar(viejo);
        List<String[]> ts=new ArrayList<>(); long total=1; for(String l:Files.readAllLines(t.resolve("tareas.txt"))){ String[] a=l.split("\t"); ts.add(a); if(a[0].equals("BAJAR")) total+=Long.parseLong(a[2]); }
        long hecho=0; byte[] b=new byte[1<<16];
        for(String[] a:ts) if(a[0].equals("BAJAR")){
            Red.destino(raiz,a[4]); Path d=nuevo.resolve(a[4]); Files.createDirectories(d.getParent()); String nombre=d.getFileName().toString(); IOException err=null;
            for(int i=0;i<3;i++){ long antes=hecho; err=null;
                try(InputStream in=Red.abrir(a[3],8000);OutputStream o=Files.newOutputStream(d)){ int n; while((n=in.read(b))>0){ o.write(b,0,n); hecho+=n; avance.accept((int)(hecho*100/total),nombre); } }
                catch(IOException e){ err=e; }
                if(err==null&&!Red.sha(d).equals(a[1])) err=new IOException("archivo da\u00f1ado: "+nombre);
                if(err==null) break; hecho=antes; }
            if(err!=null) throw err;
        }
        List<String> puestos=new ArrayList<>(),quitados=new ArrayList<>();
        try{
            for(String[] a:ts){ String p=a[a.length-1]; Path d=Red.destino(raiz,p); if(Files.exists(d)){ Path g=viejo.resolve(p); Files.createDirectories(g.getParent()); mover(d,g); quitados.add(p); }
                if(a[0].equals("BAJAR")){ Files.createDirectories(d.getParent()); mover(nuevo.resolve(p),d); puestos.add(p); } }
            Files.copy(t.resolve("lista.txt"),raiz.resolve("config/serie_hardcore_instalado.txt"),StandardCopyOption.REPLACE_EXISTING);
        }catch(IOException e){
            for(String p:puestos) Files.deleteIfExists(raiz.resolve(p)); for(String p:quitados) mover(viejo.resolve(p),raiz.resolve(p)); throw e;
        }
        Files.deleteIfExists(t.resolve("fallo.txt")); borrar(nuevo);
    }
    private static void mover(Path a,Path b) throws IOException {
        for(int i=0;;i++) try{ Files.move(a,b,StandardCopyOption.REPLACE_EXISTING); return; }catch(IOException e){ if(i==20) throw e; try{ Thread.sleep(250); }catch(InterruptedException x){ throw e; } }
    }
    private static void borrar(Path d) throws IOException { if(!Files.exists(d)) return; try(var s=Files.walk(d)){ for(Path p:s.sorted(Comparator.reverseOrder()).toList()) Files.delete(p); } }
    public static void main(String[] a) throws Exception {
        Path raiz=Path.of(a[0]),t=raiz.resolve(".actualizar"); String v=Files.readString(t.resolve("version.txt")).trim(); boolean ventana=System.getenv("MIDDORI_SIN_VENTANA")==null;
        JFrame[] w=new JFrame[1]; JLabel l=new JLabel("Preparando\u2026"); JProgressBar p=new JProgressBar();
        if(ventana) SwingUtilities.invokeAndWait(()->{
            try{ UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }catch(Exception e){}
            JFrame f=w[0]=new JFrame("Middori Hardcore"); JPanel q=new JPanel(new BorderLayout(0,12)); q.setBorder(BorderFactory.createEmptyBorder(22,26,22,26)); JLabel h=new JLabel("Actualizando a la versi\u00f3n "+v); h.setFont(new Font("Segoe UI",Font.BOLD,18)); l.setFont(new Font("Segoe UI",Font.PLAIN,13)); p.setPreferredSize(new Dimension(400,20));
            q.add(h,BorderLayout.NORTH); q.add(p); q.add(l,BorderLayout.SOUTH); f.add(q); f.pack(); f.setResizable(false); f.setLocationRelativeTo(null); f.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); f.setAlwaysOnTop(true); f.setVisible(true); });
        String msg; boolean ok=false;
        try{
            var juego=ProcessHandle.of(Long.parseLong(a[1])); if(juego.isPresent()) try{ juego.get().onExit().get(60,TimeUnit.SECONDS); }catch(java.util.concurrent.TimeoutException e){ throw new IOException("el juego sigue abierto"); }
            aplicar(raiz,(n,s)->SwingUtilities.invokeLater(()->{ p.setValue(n); l.setText("Descargando "+s); }));
            ok=true; msg="Listo, ya tienes la versi\u00f3n "+v+".\n\nPulsa JUGAR otra vez.";
        }catch(Exception e){ e.printStackTrace(); Files.writeString(t.resolve("fallo.txt"),v); msg="No se pudo actualizar ("+e.getMessage()+").\nNo se cambi\u00f3 nada.\n\nPulsa JUGAR para entrar con la versi\u00f3n que ya ten\u00edas."; }
        System.out.println(msg);
        if(ventana){ w[0].dispose(); JOptionPane o=new JOptionPane(msg,ok?JOptionPane.INFORMATION_MESSAGE:JOptionPane.WARNING_MESSAGE); JDialog d=o.createDialog("Middori Hardcore"); d.setAlwaysOnTop(true); d.setVisible(true); }
        System.exit(0);
    }
}
