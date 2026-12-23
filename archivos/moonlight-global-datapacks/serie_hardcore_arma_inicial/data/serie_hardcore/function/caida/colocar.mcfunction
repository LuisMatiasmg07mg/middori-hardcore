# Uno al lado del otro, a alturas algo distintas, de cara a la camara
scoreboard players operation #x sh_juego = @s sh_id
scoreboard players operation #x sh_juego += @s sh_id
scoreboard players operation #x sh_juego -= #i sh_id
scoreboard players remove #x sh_juego 1
execute store result storage serie_hardcore:caida o.x double 1.5 run scoreboard players get #x sh_juego
scoreboard players set #3 sh_juego 3
scoreboard players operation #y sh_juego = @s sh_id
scoreboard players operation #y sh_juego %= #3 sh_juego
execute store result storage serie_hardcore:caida o.y double 0.9 run scoreboard players get #y sh_juego
execute at @e[type=marker,tag=sh_orb,limit=1] rotated 0 0 run function serie_hardcore:caida/colocar2 with storage serie_hardcore:caida o
execute on passengers if entity @s[tag=sh_fig] at @s run tp @s ~ ~ ~ 180 0
