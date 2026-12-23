# @s = jugador
tag @s add sh_yo
scoreboard players operation #id sh_id = @s sh_id
attribute @s minecraft:generic.gravity base set 0.04
attribute @s minecraft:generic.fall_damage_multiplier base set 0
execute as @e[type=marker,tag=sh_obj] if score @s sh_id = #id sh_id at @s run function serie_hardcore:caida/arriba
gamemode adventure @s
effect clear @s minecraft:slow_falling
effect clear @s minecraft:levitation
effect give @s minecraft:resistance 60 4 true
effect give @s minecraft:fire_resistance 60 0 true
effect give @s minecraft:water_breathing 60 0 true
effect give @s minecraft:instant_health 1 3 true
effect give @s minecraft:glowing 60 0 true
team join sh_rojo @s
scoreboard players set @s sh_t 0
tag @s remove sh_yo
tag @s remove sh_cine
tag @s remove sh_piso
tag @s add sh_cae
tag @s add sh_nacido
tag @s add sh_vivo
execute at @s run playsound minecraft:item.trident.thunder master @s ~ ~ ~ 0.4 1.3 0.4
execute at @s run playsound serie_hardcore:viento master @s ~ ~ ~ 0.5 1 0.5
stopsound @s master serie_hardcore:viento_alto
