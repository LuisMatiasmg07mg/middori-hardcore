kill @e[tag=sh_caida]
kill @e[type=marker,tag=sh_humo]
kill @e[type=marker,tag=sh_onda]
execute in minecraft:overworld run forceload remove all
scoreboard players set #cine sh_juego -1
scoreboard players set #humo sh_juego 0
kill @e[tag=sh_rayo]
kill @e[tag=sh_haz]
