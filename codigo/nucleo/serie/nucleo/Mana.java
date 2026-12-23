package serie.nucleo;
import com.cleannrooster.rpgmana.Rpgmana;
import com.cleannrooster.rpgmana.api.ManaInterface;
import com.cleannrooster.rpgmana.item.ItemInit;
import java.util.List;
import net.minecraft.*;
import net.spell_engine.api.spell.Spell;
import net.spell_engine.internals.cost.Ammo;
/** Mana: crece con el nivel mas alto alcanzado; los hechizos basicos lo usan y las habilidades solo si faltan runas. */
public final class Mana {
    /** El cobro lo decide este mod: se apaga el de RPG Mana (y su texto). */
    static void apagar(){ if(Rpgmana.config!=null&&!".*".equals(Rpgmana.config.blacklist_spell_casting_regex)) Rpgmana.config.blacklist_spell_casting_regex=".*"; }
    static int tipo(class_1657 p){ var t=p.method_5752(); return t.contains("sh_mana1")?1:t.contains("sh_mana2")?2:0; }
    static double maximo(int tipo,int nivel){ int n=Math.min(30,Math.max(0,nivel)); return tipo==1?60+4*n:tipo==2?40+2.5*n:0; }
    static double regen(int tipo,int nivel){ int n=Math.min(30,Math.max(0,nivel)); return tipo==1?2+.1*n:tipo==2?1.3+.07*n:4; }
    static void tic(class_3222 p){
        class_1324 m=p.method_5996(Rpgmana.MANA_ATTRIBUTE),r=p.method_5996(Rpgmana.MANA_REGEN_ATTRIBUTE); if(m==null||r==null) return;
        int t=tipo(p),n=p.field_7520; boolean lobby=p.method_5752().contains("sh_lobby"); double antes=m.method_6201(),max=maximo(t,n); Estado e=Estado.de(p); double reg=regen(t,lobby||e==null?n:Math.max(n,e.max)); // cuenta el nivel mas alto: gastar experiencia no la baja
        if(t!=0&&!lobby){ max=Math.max(max,antes); }
        if(max!=antes){ m.method_6192(max); if(!lobby&&antes>0&&max>antes) p.method_7353(class_2561.method_43470("Tu man\u00e1 m\u00e1ximo subi\u00f3 a "+(int)max+" y recuperas "+String.format(java.util.Locale.ROOT,"%.1f",reg).replace('.',',')+" por segundo").method_27692(class_124.field_1075),true); }
        if(reg!=r.method_6201()) r.method_6192(reg);
    }
    public static boolean deRunas(Spell s){ return s!=null&&s.cost!=null&&s.cost.item!=null&&s.cost.item.id!=null&&s.cost.item.id.startsWith("runes:"); }
    public static boolean basico(Spell s){ return s.tier<=1; }
    public static int coste(class_1657 p,Spell s){ double c=basico(s)?10:s.tier==2?40:s.tier==3?70:100; return (int)Math.max(1,Math.round(c*p.method_45325(Rpgmana.MANA_COST_ATTRIBUTE)/100)); }
    /** Pago con mana, o null para que se cobre en runas como siempre. */
    public static Ammo.Result pago(class_1657 p,Spell s){
        if(p==null||!deRunas(s)||p.method_31549().field_7477) return null;
        int c=coste(p,s); if(((ManaInterface)p).getMana()<c) return null;
        if(!basico(s)){ int hay=0; for(Ammo.Source f:Ammo.findSources(p,Ammo.Searched.from(s.cost.item.id),s.cost.item.amount)) hay+=f.found(); if(hay>=s.cost.item.amount) return null; }
        return new Ammo.Result(true,Ammo.Searched.from("rpgmana:mana"),c,List.of());
    }
    public static boolean cobrar(Ammo.Result r,class_1657 p){
        if(r.item()==null||r.item().item()!=ItemInit.MANA) return false;
        if(!p.method_37908().field_9236) ((ManaInterface)p).spendMana(-r.consume());
        return true;
    }
    public static void texto(Spell s,class_1657 p,int sangria,List<class_2561> l){
        if(p==null||!deRunas(s)) return;
        String runa=class_2561.method_43471(Ammo.Searched.from(s.cost.item.id).getTranslationKey()).getString(),mana=class_2561.method_43471("item.rpgmana.mana").getString();
        l.removeIf(x->x.getString().contains(runa)||x.getString().contains(mana));
        String e=" ".repeat(Math.max(1,sangria)); int c=coste(p,s),n=s.cost.item.amount; boolean usa=p.method_45325(Rpgmana.MANA_ATTRIBUTE)>0;
        class_2561 enRunas=class_2561.method_43470(e+"Cuesta: "+n+" \u00d7 "+runa).method_27692(class_124.field_1065);
        if(!usa){ l.add(enRunas); return; }
        if(basico(s)){ l.add(class_2561.method_43470(e+"Cuesta: "+c+" de man\u00e1").method_27692(class_124.field_1075)); l.add(class_2561.method_43470(e+"Sin man\u00e1: "+n+" \u00d7 "+runa).method_27692(class_124.field_1080)); }
        else { l.add(enRunas); l.add(class_2561.method_43470(e+"Sin runas: "+c+" de man\u00e1").method_27692(class_124.field_1080)); }
    }
}
