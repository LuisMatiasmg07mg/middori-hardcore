# @s = jugador en el aire, cada tick
execute unless items entity @s weapon.mainhand *[bettercombat:preset_id="serie_hardcore:caida"] run function serie_hardcore:caida/mano
scoreboard players add @s sh_t 1
# Arranca ya con velocidad, como en la ultima toma
execute if score @s sh_t matches 4 run attribute @s minecraft:generic.gravity base set 0.04
scoreboard players operation #id sh_id = @s sh_id
execute as @e[type=item_display,tag=sh_rayo] if score @s sh_id = #id sh_id run tp @s ~ ~2.4 ~
# El aura densa la ven los demas; uno mismo solo ve chispas finas para no taparle la vista
tag @s add sh_yo
particle minecraft:dust{color:[1.0,0.06,0.04],scale:3} ~ ~2.2 ~ 0.55 0.9 0.55 0 9 force @a[tag=!sh_yo]
particle minecraft:dust{color:[1.0,0.06,0.04],scale:1.4} ~ ~1 ~ 0.7 0.9 0.7 0 10 force @a[tag=!sh_yo]
particle minecraft:dust{color:[1.0,0.06,0.04],scale:0.7} ~ ~1 ~ 1.6 1.2 1.6 0 5 force @s
particle minecraft:cloud ~5 ~-16 ~3 1.2 5 1.2 0 1 force @s
particle minecraft:cloud ~-5 ~-16 ~3 1.2 5 1.2 0 1 force @s
particle minecraft:cloud ~ ~-16 ~-6 1.2 5 1.2 0 1 force @s
particle minecraft:cloud ~ ~-16 ~7 1.2 5 1.2 0 1 force @s
tag @s remove sh_yo
execute if score @s sh_t matches 10.. if data entity @s {OnGround:1b} run return run function serie_hardcore:caida/tocar
execute if score @s sh_t matches 10.. if block ~ ~ ~ minecraft:water run return run function serie_hardcore:caida/impacto
execute if score @s sh_t matches 10.. if block ~ ~ ~ minecraft:lava run return run function serie_hardcore:caida/impacto
execute if score @s sh_t matches 600.. run function serie_hardcore:caida/impacto
