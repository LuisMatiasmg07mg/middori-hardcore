# @s = jugador que acaba de llegar al suelo
tag @s remove sh_cae
scoreboard players operation #id sh_id = @s sh_id
execute as @e[type=item_display,tag=sh_rayo] if score @s sh_id = #id sh_id run function serie_hardcore:caida/borrar
execute if score #anclas sh_juego matches 0 if block ~ ~-1 ~ #serie_hardcore:terreno align xz positioned ~.5 ~ ~.5 run function serie_hardcore:caida/crater
attribute @s minecraft:generic.gravity base set 0.08
gamemode survival @s
effect clear @s minecraft:glowing
team leave @s
# 15 s mas sin poder recibir dano; el dano por caida vuelve a los 3 s
effect clear @s minecraft:resistance
effect give @s minecraft:resistance 15 4 true
effect clear @s minecraft:fire_resistance
effect give @s minecraft:fire_resistance 15 0 true
effect clear @s minecraft:water_breathing
effect give @s minecraft:water_breathing 15 0 true
scoreboard players set @s sh_t 60
tag @s add sh_piso
particle minecraft:explosion_emitter ~ ~1.5 ~ 2 0.8 2 0 5 force
particle minecraft:dust_color_transition{from_color:[1.0,0.5,0.15],to_color:[0.8,0.05,0.03],scale:4} ~ ~1.5 ~ 3 1.4 3 0 120 force
particle minecraft:flame ~ ~0.5 ~ 1.5 0.5 1.5 0.35 160 force
particle minecraft:lava ~ ~0.5 ~ 1.8 0.3 1.8 0 60 force
particle minecraft:block{block_state:"minecraft:coarse_dirt"} ~ ~1 ~ 2.5 1.5 2.5 0.6 260 force
playsound minecraft:entity.generic.explode master @a ~ ~ ~ 5 0.6
playsound minecraft:entity.lightning_bolt.impact master @a ~ ~ ~ 3 0.5
stopsound @s master serie_hardcore:viento
playsound serie_hardcore:golpe master @a ~ ~ ~ 3 1
stopsound @s music
title @s times 0 2 12
title @s subtitle ""
title @s title {"text": "\ue003", "font": "serie_hardcore:cine", "color": "#ffd9c8"}
particle minecraft:flash ~ ~1.5 ~ 0 0 0 0 1 force @a[distance=4..]
execute summon marker run function serie_hardcore:caida/onda_crear
summon marker ~ ~ ~ {Tags:["sh_humo"]}
scoreboard players set #humo sh_juego 140
