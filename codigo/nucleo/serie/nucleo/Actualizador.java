package serie.nucleo;
import com.google.gson.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
/** Antes de abrir el juego compara lo instalado con el manifiesto publicado y prepara lo que falte. */
public final class Actualizador implements PreLaunchEntrypoint {
    static volatile String estado="";
    public static String texto(){ return "Middori Hardcore "+Nucleo.VERSION+(estado.isEmpty()?"":" \u00b7 "+estado); }
    static final String CONF="config/serie_hardcore_nucleo.properties", LISTA="config/serie_hardcore_instalado.txt", TRABAJO=".actualizar";
    @Override public void onPreLaunch(){
        try{ revisar(FabricLoader.getInstance().getGameDir().toAbsolutePath().normalize()); }
        catch(IOException e){ estado="sin conexi\u00f3n para buscar actualizaciones"; aviso(e); }
        catch(Exception e){ estado="no se pudo buscar actualizaciones"; aviso(e); }
    }
    private static void aviso(Exception e){ System.out.println("[Middori] Actualizaciones: "+e); }
    private static void revisar(Path raiz) throws Exception {
        Properties c=new Properties(); Path pc=raiz.resolve(CONF); if(Files.exists(pc)) try(Reader r=Files.newBufferedReader(pc)){ c.load(r); }
        String url=c.getProperty("manifiesto","").trim();
        if(url.isEmpty()) return;
        if(!"true".equals(c.getProperty("activo","true").trim())){ estado="actualizaciones apagadas"; return; }
        JsonObject m; try(InputStream in=Red.abrir(url,4000)){ m=JsonParser.parseString(new String(in.readNBytes(4_000_000),StandardCharsets.UTF_8)).getAsJsonObject(); }
        String v=m.get("version").getAsString();
        Map<String,String> antes=Red.leerLista(raiz.resolve(LISTA)); List<String> tareas=new ArrayList<>(); List<String> nueva=new ArrayList<>(); Set<String> deseados=new HashSet<>(); boolean mods=false; long bytes=0;
        for(JsonElement x:m.getAsJsonArray("archivos")){
            JsonObject a=x.getAsJsonObject(); String p=a.get("ruta").getAsString(),h=a.get("sha512").getAsString(); Path d=Red.destino(raiz,p); Red.comprobar(a.get("url").getAsString());
            deseados.add(p); nueva.add(h+"\t"+p);
            boolean hay=Files.isRegularFile(d); String ya=hay?Red.sha(d):null;
            if(h.equals(ya)) continue;
            // Ajustes: si la persona (o un mod) los cambio, se respetan, salvo los obligatorios
            boolean ajuste=p.startsWith("config/")&&!(a.has("obligatorio")&&a.get("obligatorio").getAsBoolean());
            if(ajuste&&hay&&!ya.equals(antes.get(p))) continue;
            if(ajuste&&!hay&&h.equals(antes.get(p))) continue;
            tareas.add("BAJAR\t"+h+"\t"+a.get("bytes").getAsLong()+"\t"+a.get("url").getAsString()+"\t"+p); bytes+=a.get("bytes").getAsLong(); if(p.startsWith("mods/")) mods=true;
        }
        // Solo se quita lo que instalo el propio pack; lo que haya puesto cada uno se queda
        for(var e:antes.entrySet()) if(!deseados.contains(e.getKey())&&!e.getKey().startsWith("config/")){ Path d=Red.destino(raiz,e.getKey()); if(Files.isRegularFile(d)){ tareas.add("BORRAR\t"+e.getKey()); if(e.getKey().startsWith("mods/")) mods=true; } }
        if(tareas.isEmpty()){ if(!nueva.equals(lineas(raiz))) Files.write(raiz.resolve(LISTA),nueva); estado="al d\u00eda"; return; }
        Path t=raiz.resolve(TRABAJO); Files.createDirectories(t); Path fallo=t.resolve("fallo.txt");
        // Si el ultimo intento de esta version fallo hace poco, se deja jugar
        if(Files.exists(fallo)&&Files.readString(fallo).trim().equals(v)&&System.currentTimeMillis()-Files.getLastModifiedTime(fallo).toMillis()<600_000){ estado="no se pudo actualizar a la "+v; return; }
        Files.write(t.resolve("tareas.txt"),tareas); Files.write(t.resolve("lista.txt"),nueva); Files.writeString(t.resolve("version.txt"),v);
        System.out.println("[Middori] Version "+v+": "+tareas.size()+" cambios, "+bytes/1024+" KB");
        if(!mods){ Ayudante.aplicar(raiz,(a,b)->{}); estado="actualizado a la "+v; return; }
        // Con el juego abierto Windows no deja cambiar los mods: lo hace un ayudante y el juego se cierra
        Path yo=FabricLoader.getInstance().getModContainer("serie_hardcore_nucleo").get().getOrigin().getPaths().get(0), copia=t.resolve("ayudante.jar"); Files.copy(yo,copia,StandardCopyOption.REPLACE_EXISTING);
        Path java=Path.of(System.getProperty("java.home"),"bin","javaw.exe"); if(!Files.exists(java)) java=Path.of(System.getProperty("java.home"),"bin","java");
        new ProcessBuilder(java.toString(),"-Xmx256m","-cp",copia.toString(),"serie.nucleo.Ayudante",raiz.toString(),""+ProcessHandle.current().pid()).directory(raiz.toFile()).redirectErrorStream(true).redirectOutput(t.resolve("ayudante.log").toFile()).start();
        System.exit(0);
    }
    private static List<String> lineas(Path r) throws IOException { Path l=r.resolve(LISTA); return Files.exists(l)?Files.readAllLines(l):List.of(); }
}
