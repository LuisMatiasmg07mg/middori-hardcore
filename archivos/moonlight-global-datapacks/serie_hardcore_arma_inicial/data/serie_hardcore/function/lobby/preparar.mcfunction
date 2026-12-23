execute in hardcoreworldreset:limbo run forceload add 984 984 1016 1016
execute if score #lobby sh_juego matches 0 in hardcoreworldreset:limbo if loaded 986 100 986 if loaded 1014 100 1014 if loaded 986 100 1014 if loaded 1014 100 986 run function serie_hardcore:lobby/construir
effect give @a[tag=sh_entra] minecraft:resistance 5 4 true
execute if score #lobby sh_juego matches 1 as @a[tag=sh_entra] at @s run function serie_hardcore:lobby/entrar
