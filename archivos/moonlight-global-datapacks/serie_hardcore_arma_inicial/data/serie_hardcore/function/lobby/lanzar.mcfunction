scoreboard players set #cuenta sh_juego -1
scoreboard players set #estado sh_juego 1
bossbar remove serie_hardcore:lobby
execute as @a[tag=sh_lobby] run function serie_hardcore:lobby/salir
