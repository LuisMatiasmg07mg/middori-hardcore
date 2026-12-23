execute if score #estado sh_juego matches 0 if score #pg sh_juego matches ..800 run function serie_hardcore:caida/pregenerar with storage serie_hardcore:caida c
effect give @a[tag=sh_lobby] minecraft:resistance 3 4 true
effect give @a[tag=sh_lobby] minecraft:saturation 3 0 true
execute as @a[tag=sh_lobby] at @s if entity @s[y=-64,dy=156] in hardcoreworldreset:limbo run tp @s 1000.5 101 1006.5 180 0
# Tras reconectar, el mod de reinicio saca del Limbo: se vuelve a entrar
execute as @a[tag=sh_lobby] at @s unless dimension hardcoreworldreset:limbo run function serie_hardcore:lobby/entrar
execute as @a[tag=sh_lobby] run function serie_hardcore:lobby/clase
execute as @a[tag=sh_lobby] at @s run function serie_hardcore:lobby/musica
execute as @e[type=interaction,tag=sh_b_listo] on target run function serie_hardcore:lobby/listo
execute as @e[type=interaction,tag=sh_b_listo] on attacker run function serie_hardcore:lobby/listo
execute as @e[type=interaction,tag=sh_b_inicio] on target run function serie_hardcore:lobby/inicio
execute as @e[type=interaction,tag=sh_b_inicio] on attacker run function serie_hardcore:lobby/inicio
execute as @e[type=interaction,tag=sh_lob] run data remove entity @s interaction
execute as @e[type=interaction,tag=sh_lob] run data remove entity @s attack
execute store result score #total sh_juego if entity @a[tag=sh_lobby]
execute store result score #ok sh_juego if entity @a[tag=sh_ok]
execute if score #aviso sh_juego matches 1.. run scoreboard players remove #aviso sh_juego 1
scoreboard players add #pulso sh_juego 1
execute if score #pulso sh_juego matches 10.. run function serie_hardcore:lobby/pantalla
execute if score #cuenta sh_juego matches 0.. run function serie_hardcore:lobby/cuenta
scoreboard players add #seg sh_juego 1
execute if score #seg sh_juego matches 20.. run function serie_hardcore:lobby/practica
