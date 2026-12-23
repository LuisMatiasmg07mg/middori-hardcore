package serie.nucleo;
import java.util.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.*;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.*;
import net.minecraft.server.MinecraftServer;
public final class Nucleo implements ModInitializer {
    public static final String VERSION=FabricLoader.getInstance().getModContainer("serie_hardcore_nucleo").map(m->m.getMetadata().getVersion().getFriendlyString()).orElse("?");
    private int reloj;
    @Override public void onInitialize(){
        PayloadTypeRegistry.playS2C().register(Aliados.ID,Aliados.CODEC);
        PayloadTypeRegistry.playC2S().register(Accion.ID,Accion.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(Accion.ID,(a,c)->Party.accion(c.server(),c.player(),a));
        ServerTickEvents.END_SERVER_TICK.register(this::tic);
    }
    private void tic(MinecraftServer s){
        List<class_3222> todos=s.method_3760().method_14571();
        // En el lobby nada se gasta: runas, flechas y durabilidad no bajan
        for(class_3222 p:todos){
            if(p.method_7337()||p.method_7325()) continue;
            boolean lobby=p.method_5752().contains("sh_lobby"); class_1656 a=p.method_31549();
            if(a.field_7477!=lobby){ a.field_7477=lobby; p.method_7355(); }
        }
        if(++reloj%10!=0||todos.isEmpty()) return;
        Party.tic(s); Mana.apagar(); for(class_3222 p:todos) Mana.tic(p);
        List<Aliados.Uno> l=new ArrayList<>();
        for(class_3222 p:todos) l.add(new Aliados.Uno(p.method_5667(),p.method_7334().getName(),Party.de(p),Party.lider(p),p.method_6032(),p.method_6063(),p.method_6067(),p.method_5805()&&!(p.method_7325()&&!p.method_5752().contains("sh_cine")&&!p.method_5752().contains("sh_cola")),p.method_23317(),p.method_23318(),p.method_23321(),p.method_37908().method_27983().method_29177().toString()));
        for(class_3222 p:todos) if(ServerPlayNetworking.canSend(p,Aliados.ID)){
            Party.Invita i=Party.INVITA.get(p.method_5667()); String de=""; if(i!=null) for(Aliados.Uno u:l) if(u.id().equals(i.de())) de=u.nombre();
            ServerPlayNetworking.send(p,new Aliados(VERSION,de,l));
        }
    }
}
