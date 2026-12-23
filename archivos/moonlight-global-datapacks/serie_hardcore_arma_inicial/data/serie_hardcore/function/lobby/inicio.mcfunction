execute if score #estado sh_juego matches 1 run return run function serie_hardcore:lobby/listo
execute if score #cuenta sh_juego matches 0.. run return 0
execute if entity @s[tag=!sh_host] run return run tellraw @s {"text": "Solo el anfitrión puede comenzar la partida.", "color": "red"}
execute unless entity @s[tag=sh_clase] run return run tellraw @s [{"text": "Primero elige una clase. ", "color": "red"}, {"text": "Sin clase no se puede empezar.", "color": "gray"}]
# Obligatorio: todos con clase y todos listos
execute if entity @a[tag=sh_lobby,tag=!sh_clase] run return run tellraw @a [{"text": "No se puede empezar. Sin clase: ", "color": "red"}, {"selector": "@a[tag=sh_lobby,tag=!sh_clase]", "color": "gold"}]
tag @s add sh_ok
execute if entity @a[tag=sh_lobby,tag=!sh_ok] run return run tellraw @a [{"text": "No se puede empezar. Falta que marque ESTOY LISTO: ", "color": "red"}, {"selector": "@a[tag=sh_lobby,tag=!sh_ok]", "color": "gold"}]
scoreboard players set #cuenta sh_juego 100
