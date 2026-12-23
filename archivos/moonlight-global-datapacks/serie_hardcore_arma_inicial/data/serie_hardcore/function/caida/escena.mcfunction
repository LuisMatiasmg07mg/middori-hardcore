# PLANO A: desde el suelo, la camara baja siguiendo las lineas rojas
execute if score #cine sh_juego matches 1 at @e[type=marker,tag=sh_plano,limit=1] rotated ~ -68 summon armor_stand run function serie_hardcore:caida/camara2b
execute if score #cine sh_juego matches 2 as @e[type=item_display,tag=sh_met] on passengers if entity @s[tag=sh_fig] at @s facing entity @e[type=armor_stand,tag=sh_cam2,limit=1] feet rotated ~ 0 run tp @s ~ ~ ~ ~ ~
# Al subir al cielo se vuelve a fijar la camara: si no, el cliente se cree bajo el nivel del mar y pinta negro el horizonte
execute if score #cine sh_juego matches 83 as @a[tag=sh_cine] run spectate
execute if score #cine sh_juego matches 3.. as @a[tag=sh_cine] run spectate @e[type=armor_stand,tag=sh_cam2,limit=1] @s
# La musica de Minecraft se calla para que solo se oiga la de la escena
execute if score #cine sh_juego matches 1.. run stopsound @a[tag=sh_cine] music
execute if score #cine sh_juego matches 6 as @a[tag=sh_cine] at @s run playsound serie_hardcore:caida master @s ~ ~ ~ 1 1 1
execute if score #cine sh_juego matches 14 run title @a[tag=sh_cine] times 0 0 16
execute if score #cine sh_juego matches 14 run title @a[tag=sh_cine] subtitle ""
execute if score #cine sh_juego matches 14 run title @a[tag=sh_cine] title {"text": "\ue002", "font": "serie_hardcore:cine", "color": "white"}
execute if score #cine sh_juego matches 14 as @a[tag=sh_cine] at @s run playsound serie_hardcore:silbido master @s ~ ~ ~ 0.4 1 0.4
execute if score #cine sh_juego matches 14..78 as @e[type=armor_stand,tag=sh_cam2,limit=1] at @s run tp @s ~ ~ ~ ~ ~0.68
execute if score #cine sh_juego matches 31 run function serie_hardcore:caida/barras
execute if score #cine sh_juego matches 66 as @a[tag=sh_cine] at @s run playsound serie_hardcore:pasada master @s ~ ~ ~ 0.7 1 0.7
execute as @e[type=item_display,tag=sh_met] at @s run function serie_hardcore:caida/volar
# PLANO B: por encima del grupo, mirando al suelo mientras se alejan en picado
execute if score #cine sh_juego matches 78 run title @a[tag=sh_cine] times 0 12 0
execute if score #cine sh_juego matches 78 run title @a[tag=sh_cine] title {"text": "\ue002", "font": "serie_hardcore:cine", "color": "white"}
execute if score #cine sh_juego matches 86 run function serie_hardcore:caida/barras
execute if score #cine sh_juego matches 82 run function serie_hardcore:caida/plano2
execute if score #cine sh_juego matches 82 as @a[tag=sh_cine] at @s run playsound serie_hardcore:viento_alto master @s ~ ~ ~ 0.6 1 0.6
execute if score #cine sh_juego matches 82 as @e[type=item_display,tag=sh_met] at @s run tp @s ~ ~4 ~
execute if score #cine sh_juego matches 82 at @e[type=marker,tag=sh_orb,limit=1] as @e[type=armor_stand,tag=sh_cam2,limit=1] positioned ~ ~14 ~-7 rotated 0 57 run tp @s ~ ~-28.44 ~ ~ ~
execute if score #cine sh_juego matches 83..155 as @e[type=item_display,tag=sh_met] at @s run tp @s ~ ~-0.9 ~
execute if score #cine sh_juego matches 83..155 as @e[type=armor_stand,tag=sh_cam2,limit=1] at @s run tp @s ~ ~-0.5 ~ ~0.45 ~0.3
execute if score #cine sh_juego matches 84 as @a[tag=sh_cine] at @s run playsound serie_hardcore:pasada master @s ~ ~ ~ 0.6 0.85 0.6
# PLANO C: la camara quieta los ve venir, pasan rozando y se pierden abajo
execute if score #cine sh_juego matches 152 run title @a[tag=sh_cine] times 0 12 0
execute if score #cine sh_juego matches 152 run title @a[tag=sh_cine] title {"text": "\ue002", "font": "serie_hardcore:cine", "color": "white"}
execute if score #cine sh_juego matches 160 run function serie_hardcore:caida/barras
execute if score #cine sh_juego matches 156 as @e[type=item_display,tag=sh_met] run function serie_hardcore:caida/colocar
execute if score #cine sh_juego matches 156 at @e[type=marker,tag=sh_orb,limit=1] run summon marker ~ ~1 ~ {Tags:["sh_caida","sh_foco"]}
execute if score #cine sh_juego matches 156 as @e[type=item_display,tag=sh_met] at @s run tp @s ~ ~40 ~
execute if score #cine sh_juego matches 156 as @e[type=marker,tag=sh_foco] at @s run tp @s ~ ~40 ~
execute if score #cine sh_juego matches 157..211 as @e[type=item_display,tag=sh_met] at @s run tp @s ~ ~-1.5 ~
execute if score #cine sh_juego matches 157..211 as @e[type=marker,tag=sh_foco] at @s run tp @s ~ ~-1.5 ~
execute if score #cine sh_juego matches 156..211 at @e[type=marker,tag=sh_orb,limit=1] as @e[type=armor_stand,tag=sh_cam2,limit=1] positioned ~3 ~ ~-7 facing entity @e[type=marker,tag=sh_foco,limit=1] feet run tp @s ~ ~-28.44 ~ ~ ~
execute if score #cine sh_juego matches 169 as @a[tag=sh_cine] at @s run playsound serie_hardcore:pasada master @s ~ ~ ~ 1 1 1
# PLANO E: recorre las caras de todos, uno por uno
execute if score #cine sh_juego matches 208 run title @a[tag=sh_cine] times 0 12 0
execute if score #cine sh_juego matches 208 run title @a[tag=sh_cine] title {"text": "\ue002", "font": "serie_hardcore:cine", "color": "white"}
execute if score #cine sh_juego matches 216 run function serie_hardcore:caida/barras
execute if score #cine sh_juego matches 212 as @e[type=item_display,tag=sh_met] run function serie_hardcore:caida/colocar
execute if score #cine sh_juego matches 212..289 run function serie_hardcore:caida/caras
execute if score #cine sh_juego matches 214 as @a[tag=sh_cine] at @s run playsound serie_hardcore:pasada master @s ~ ~ ~ 0.6 1.15 0.6
# PLANO D: gira alrededor del grupo y se acerca
execute if score #cine sh_juego matches 286 run title @a[tag=sh_cine] times 0 12 0
execute if score #cine sh_juego matches 286 run title @a[tag=sh_cine] title {"text": "\ue002", "font": "serie_hardcore:cine", "color": "white"}
execute if score #cine sh_juego matches 294 run function serie_hardcore:caida/barras
execute if score #cine sh_juego matches 290 as @e[type=item_display,tag=sh_met] run function serie_hardcore:caida/colocar
execute if score #cine sh_juego matches 290.. run function serie_hardcore:caida/orbita
execute if score #cine sh_juego matches 292 as @a[tag=sh_cine] at @s run playsound serie_hardcore:pasada master @s ~ ~ ~ 0.6 0.95 0.6
execute if score #cine sh_juego matches 82.. run function serie_hardcore:caida/lineas_tick
# Fogonazo y a la caida real
execute if score #cine sh_juego matches 374 as @a[tag=sh_cine] at @s run playsound serie_hardcore:pasada master @s ~ ~ ~ 1 0.9 1
execute if score #cine sh_juego matches 388 run title @a[tag=sh_cine] times 0 6 14
execute if score #cine sh_juego matches 388 run title @a[tag=sh_cine] title {"text": "\ue003", "font": "serie_hardcore:cine", "color": "#ffd9c8"}
execute if score #cine sh_juego matches 390 run return run function serie_hardcore:caida/soltar
scoreboard players add #cine sh_juego 1
