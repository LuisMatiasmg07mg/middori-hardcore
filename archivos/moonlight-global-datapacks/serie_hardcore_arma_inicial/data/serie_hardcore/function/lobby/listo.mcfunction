# Alterna listo / no listo
execute unless entity @s[tag=sh_lobby] run return 0
execute unless entity @s[tag=sh_clase] run return run tellraw @s [{"text": "Primero elige una clase. ", "color": "red"}, {"text": "Sin clase no se puede empezar.", "color": "gray"}]
# Partida ya empezada: cae directamente junto a los demas
execute if score #estado sh_juego matches 1 run return run function serie_hardcore:lobby/salir
execute if entity @s[tag=sh_ok] run return run function serie_hardcore:lobby/no_listo
tag @s add sh_ok
tellraw @a [{"selector": "@s", "color": "gold"}, {"text": " está listo", "color": "green"}]
execute at @s run playsound minecraft:entity.experience_orb.pickup master @a ~ ~ ~ 1 1.2
