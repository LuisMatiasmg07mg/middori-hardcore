package serie.nucleo;
import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;
/** Descargas y comprobaciones. Sin dependencias: tambien lo usa el ayudante, fuera del juego. */
final class Red {
    private static final Set<String> SITIOS=Set.of("raw.githubusercontent.com","cdn.modrinth.com");
    private static final String[] CARPETAS={"mods/","resourcepacks/","moonlight-global-datapacks/","config/"};
    static URI comprobar(String url) throws IOException {
        URI u=URI.create(url); boolean local="127.0.0.1".equals(u.getHost())&&"http".equals(u.getScheme());
        if(!local&&!("https".equals(u.getScheme())&&SITIOS.contains(u.getHost()))) throw new IOException("sitio no permitido: "+u.getHost());
        return u;
    }
    static InputStream abrir(String url,int ms) throws IOException {
        HttpURLConnection c=(HttpURLConnection)comprobar(url).toURL().openConnection(); c.setConnectTimeout(ms); c.setReadTimeout(Math.max(ms,15000)); c.setInstanceFollowRedirects(false); c.setRequestProperty("User-Agent","MiddoriHardcore-Actualizador"); c.setRequestProperty("Cache-Control","no-cache");
        if(c.getResponseCode()!=200) throw new IOException("respuesta "+c.getResponseCode());
        return c.getInputStream();
    }
    static Path destino(Path raiz,String p) throws IOException {
        boolean ok=false; for(String c:CARPETAS) ok|=p.startsWith(c);
        Path d=raiz.resolve(p).normalize();
        if(!ok||p.contains("..")||p.contains(":")||p.contains("\\")||!d.startsWith(raiz)) throw new IOException("ruta no permitida: "+p);
        return d;
    }
    static String sha(Path f) throws IOException {
        try(InputStream in=Files.newInputStream(f)){ MessageDigest d=MessageDigest.getInstance("SHA-512"); byte[] b=new byte[1<<16]; int n; while((n=in.read(b))>0) d.update(b,0,n); return HexFormat.of().formatHex(d.digest()); }
        catch(NoSuchAlgorithmException e){ throw new IOException(e); }
    }
    static Map<String,String> leerLista(Path f) throws IOException { Map<String,String> m=new LinkedHashMap<>(); if(Files.exists(f)) for(String l:Files.readAllLines(f)){ int i=l.indexOf('\t'); if(i>0) m.put(l.substring(i+1),l.substring(0,i)); } return m; }
}
