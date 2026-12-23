# Un solo descenso: cada escena ocurre mas abajo que la anterior y la ultima termina donde empieza la caida real
execute if score #cine sh_juego matches 1 run function serie_hardcore:caida/plano2
execute if score #cine sh_juego matches 1 at @e[type=marker,tag=sh_orb,limit=1] summon armor_stand run function serie_hardcore:caida/camara2b
execute if score #cine sh_juego matches 2..109 as @e[tag=sh_caida,tag=!sh_cam2,tag=!sh_c,tag=!sh_obj,tag=!sh_fig,tag=!sh_haz,type=!armor_stand] at @s run tp @s ~ ~-0.4 ~
execute if score #cine sh_juego matches 110..189 as @e[tag=sh_caida,tag=!sh_cam2,tag=!sh_c,tag=!sh_obj,tag=!sh_fig,tag=!sh_haz,type=!armor_stand] at @s run tp @s ~ ~-0.5 ~
execute if score #cine sh_juego matches 190..249 as @e[tag=sh_caida,tag=!sh_cam2,tag=!sh_c,tag=!sh_obj,tag=!sh_fig,tag=!sh_haz,type=!armor_stand] at @s run tp @s ~ ~-0.7 ~
execute if score #cine sh_juego matches 250..390 as @e[tag=sh_caida,tag=!sh_cam2,tag=!sh_c,tag=!sh_obj,tag=!sh_fig,tag=!sh_haz,type=!armor_stand] at @s run tp @s ~ ~-1.1 ~
# La camara se vuelve a fijar ya arriba: si no, el cliente se cree bajo el nivel del mar y pinta negro el horizonte
execute if score #cine sh_juego matches 6 as @a[tag=sh_cine] run spectate
execute if score #cine sh_juego matches 3.. as @a[tag=sh_cine] run spectate @e[type=armor_stand,tag=sh_cam2,limit=1] @s
execute if score #cine sh_juego matches 1.. run stopsound @a[tag=sh_cine] music
execute if score #cine sh_juego matches 6 as @a[tag=sh_cine] at @s run playsound serie_hardcore:caida master @s ~ ~ ~ 1 1 1
execute if score #cine sh_juego matches 14 run title @a[tag=sh_cine] times 0 0 16
execute if score #cine sh_juego matches 14 run title @a[tag=sh_cine] subtitle ""
execute if score #cine sh_juego matches 14 run title @a[tag=sh_cine] title {"text": "\ue002", "font": "serie_hardcore:cine", "color": "white"}
execute if score #cine sh_juego matches 14 as @a[tag=sh_cine] at @s run playsound serie_hardcore:silbido master @s ~ ~ ~ 0.4 1 0.4
execute if score #cine sh_juego matches 31 run function serie_hardcore:caida/barras
execute as @e[type=item_display,tag=sh_met] at @s run function serie_hardcore:caida/volar
execute if score #cine sh_juego matches 1.. run function serie_hardcore:caida/lineas_tick
# 1. Muy arriba: gira alrededor del grupo y se acerca
execute if score #cine sh_juego matches 1..109 run function serie_hardcore:caida/orbita
execute if score #cine sh_juego matches 14 as @a[tag=sh_cine] at @s run playsound serie_hardcore:viento_alto master @s ~ ~ ~ 0.6 1 0.6
# 2. Recorre las caras de todos, uno por uno
execute if score #cine sh_juego matches 106 run title @a[tag=sh_cine] times 0 12 0
execute if score #cine sh_juego matches 106 run title @a[tag=sh_cine] title {"text": "\ue002", "font": "serie_hardcore:cine", "color": "white"}
execute if score #cine sh_juego matches 114 run function serie_hardcore:caida/barras
execute if score #cine sh_juego matches 110..189 run function serie_hardcore:caida/caras
execute if score #cine sh_juego matches 112 as @a[tag=sh_cine] at @s run playsound serie_hardcore:pasada master @s ~ ~ ~ 0.6 1.15 0.6
# 3. Pasan rozando la camara y se pierden abajo
execute if score #cine sh_juego matches 186 run title @a[tag=sh_cine] times 0 12 0
execute if score #cine sh_juego matches 186 run title @a[tag=sh_cine] title {"text": "\ue002", "font": "serie_hardcore:cine", "color": "white"}
execute if score #cine sh_juego matches 194 run function serie_hardcore:caida/barras
# La camara se adelanta y los espera mas abajo: el grupo nunca vuelve a subir
execute if score #cine sh_juego matches 190 as @e[tag=sh_caida,tag=!sh_cam2,tag=!sh_c,tag=!sh_obj,tag=!sh_fig,tag=!sh_haz,tag=!sh_met,type=!armor_stand] at @s run tp @s ~ ~-40 ~
execute if score #cine sh_juego matches 190 at @e[type=marker,tag=sh_orb,limit=1] run summon marker ~ ~41 ~ {Tags:["sh_caida","sh_foco"]}
execute if score #cine sh_juego matches 191..249 as @e[type=item_display,tag=sh_met] at @s run tp @s ~ ~-1.5 ~
execute if score #cine sh_juego matches 191..249 as @e[type=marker,tag=sh_foco] at @s run tp @s ~ ~-1.5 ~
execute if score #cine sh_juego matches 190..249 at @e[type=marker,tag=sh_orb,limit=1] as @e[type=armor_stand,tag=sh_cam2,limit=1] positioned ~3 ~ ~-7 facing entity @e[type=marker,tag=sh_foco,limit=1] feet run tp @s ~ ~-28.44 ~ ~ ~
execute if score #cine sh_juego matches 203 as @a[tag=sh_cine] at @s run playsound serie_hardcore:pasada master @s ~ ~ ~ 1 1 1
# 4. En picado hacia el suelo, vistos desde encima
execute if score #cine sh_juego matches 246 run title @a[tag=sh_cine] times 0 12 0
execute if score #cine sh_juego matches 246 run title @a[tag=sh_cine] title {"text": "\ue002", "font": "serie_hardcore:cine", "color": "white"}
execute if score #cine sh_juego matches 254 run function serie_hardcore:caida/barras
execute if score #cine sh_juego matches 250 as @e[tag=sh_caida,tag=!sh_cam2,tag=!sh_c,tag=!sh_obj,tag=!sh_fig,tag=!sh_haz,tag=!sh_met,type=!armor_stand] at @s run tp @s ~ ~-36 ~
execute if score #cine sh_juego matches 250 as @e[type=item_display,tag=sh_met] run function serie_hardcore:caida/colocar
execute if score #cine sh_juego matches 250 at @e[type=marker,tag=sh_orb,limit=1] as @e[type=armor_stand,tag=sh_cam2,limit=1] positioned ~ ~14 ~-7 rotated 0 57 run tp @s ~ ~-28.44 ~ ~ ~
execute if score #cine sh_juego matches 251..390 as @e[type=armor_stand,tag=sh_cam2,limit=1] at @s run tp @s ~ ~-0.95 ~ ~0.25 ~0.15
execute if score #cine sh_juego matches 336 as @a[tag=sh_cine] at @s run playsound serie_hardcore:viento_alto master @s ~ ~ ~ 0.6 1 0.6
execute if score #cine sh_juego matches 252 as @a[tag=sh_cine] at @s run playsound serie_hardcore:pasada master @s ~ ~ ~ 0.6 0.85 0.6
# Fogonazo y a la caida real, a la misma altura
execute if score #cine sh_juego matches 374 as @a[tag=sh_cine] at @s run playsound serie_hardcore:pasada master @s ~ ~ ~ 1 0.9 1
execute if score #cine sh_juego matches 388 run title @a[tag=sh_cine] times 0 6 14
execute if score #cine sh_juego matches 388 run title @a[tag=sh_cine] title {"text": "\ue003", "font": "serie_hardcore:cine", "color": "#ffd9c8"}
execute if score #cine sh_juego matches 390 run return run function serie_hardcore:caida/soltar
scoreboard players add #cine sh_juego 1
