# @s = punto de caida. Cada uno empieza a una altura distinta
scoreboard players set #17 sh_juego 17
scoreboard players set #7 sh_juego 7
scoreboard players operation @s sh_t = @s sh_id
scoreboard players operation @s sh_t *= #7 sh_juego
scoreboard players operation @s sh_t %= #17 sh_juego
scoreboard players add @s sh_t 48
execute store result storage serie_hardcore:caida o.y double 1 run scoreboard players get @s sh_t
# Repartidos a lo ancho del encuadre: (2*id - total - 1) * 3 bloques
scoreboard players operation #x sh_juego = @s sh_id
scoreboard players operation #x sh_juego += @s sh_id
scoreboard players operation #x sh_juego -= #i sh_id
scoreboard players remove #x sh_juego 1
execute store result storage serie_hardcore:caida o.x double 3 run scoreboard players get #x sh_juego
scoreboard players operation #id sh_id = @s sh_id
execute at @e[type=marker,tag=sh_plano,limit=1] rotated ~ 0 as @e[type=item_display,tag=sh_met] if score @s sh_id = #id sh_id run function serie_hardcore:caida/subir with storage serie_hardcore:caida o
# Mirando a camara
execute as @e[type=item_display,tag=sh_met] on passengers run tp @s ~ ~ ~ 0 0
