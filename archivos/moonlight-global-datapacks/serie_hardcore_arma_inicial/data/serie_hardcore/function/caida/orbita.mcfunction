execute as @e[type=marker,tag=sh_orb,limit=1] at @s run tp @s ~ ~ ~ ~1.1 ~0.06
scoreboard players remove #radio sh_juego 8
execute store result storage serie_hardcore:caida o.r double 0.01 run scoreboard players get #radio sh_juego
execute at @e[type=marker,tag=sh_orb,limit=1] as @e[type=armor_stand,tag=sh_cam2,limit=1] run function serie_hardcore:caida/orbita2 with storage serie_hardcore:caida o
