package serie.nucleo;
import java.util.*;
import net.minecraft.*;
/** Lleva a la party al minimapa y al mapa del mundo de Xaero, aunque esten lejos. */
final class Mapa {
    private static class_5321<class_1937> dim(Aliados.Uno u){ return class_5321.method_29179(class_7924.field_41223,class_2960.method_60654(u.dim())); }
    private static Iterator<Aliados.Uno> vivos(){ return Cliente.aliados().stream().filter(Aliados.Uno::vivo).iterator(); }
    static void minimapa(){
        var lector=new xaero.hud.minimap.player.tracker.system.ITrackedPlayerReader<Aliados.Uno>(){
            public UUID getId(Aliados.Uno u){ return u.id(); } public double getX(Aliados.Uno u){ return u.x(); } public double getY(Aliados.Uno u){ return u.y(); } public double getZ(Aliados.Uno u){ return u.z(); } public class_5321<class_1937> getDimension(Aliados.Uno u){ return dim(u); } };
        xaero.common.HudMod.INSTANCE.getPlayerTracker().register("serie_hardcore",new xaero.hud.minimap.player.tracker.system.IRenderedPlayerTracker<Aliados.Uno>(){
            public xaero.hud.minimap.player.tracker.system.ITrackedPlayerReader<Aliados.Uno> getReader(){ return lector; } public Iterator<Aliados.Uno> getTrackedPlayerIterator(){ return vivos(); } });
    }
    static void mundo(){
        var lector=new xaero.map.radar.tracker.system.ITrackedPlayerReader<Aliados.Uno>(){
            public UUID getId(Aliados.Uno u){ return u.id(); } public double getX(Aliados.Uno u){ return u.x(); } public double getY(Aliados.Uno u){ return u.y(); } public double getZ(Aliados.Uno u){ return u.z(); } public class_5321<class_1937> getDimension(Aliados.Uno u){ return dim(u); } };
        xaero.map.WorldMap.playerTrackerSystemManager.register("serie_hardcore",new xaero.map.radar.tracker.system.IPlayerTrackerSystem<Aliados.Uno>(){
            public xaero.map.radar.tracker.system.ITrackedPlayerReader<Aliados.Uno> getReader(){ return lector; } public Iterator<Aliados.Uno> getTrackedPlayerIterator(){ return vivos(); } });
    }
}
