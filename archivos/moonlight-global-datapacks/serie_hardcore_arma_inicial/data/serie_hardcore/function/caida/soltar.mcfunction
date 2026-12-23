execute store result storage serie_hardcore:caida o.h int 1 run data get entity @e[type=marker,tag=sh_orb,limit=1] Pos[1]
# Corte: cada jugador pasa a su propio cuerpo, cayendo sobre su punto
execute as @e[type=item_display,tag=sh_met] on passengers if entity @s[tag=sh_fig] run function serie_hardcore:caida/quitar
execute as @e[type=item_display,tag=sh_met] on passengers run tag @s remove sh_caida
execute as @e[type=item_display,tag=sh_met] run tag @s add sh_rayo
execute as @e[type=item_display,tag=sh_rayo] run tag @s remove sh_caida
execute as @a[tag=sh_cine] run function serie_hardcore:caida/caer
scoreboard players set #cine sh_juego -1
kill @e[tag=sh_caida]
execute in minecraft:overworld run forceload remove all
