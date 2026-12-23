scoreboard players add #pasos sh_juego 1
execute if entity @e[type=marker,tag=sh_c,distance=..5] run return run scoreboard players set #cam sh_juego 1
execute unless block ~ ~ ~ #serie_hardcore:hueco run return 0
execute if score #pasos sh_juego matches ..60 positioned ^ ^ ^1 run function serie_hardcore:caida/rayo
