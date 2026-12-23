# --- Limbo (reinicio del mundo): se olvida la entrega anterior y se pide una caida nueva
execute as @a[gamemode=spectator] at @s if dimension hardcoreworldreset:limbo run function serie_hardcore:reiniciar
# --- Lobby
# Mundo anterior al lobby: quien ya tiene clase sigue donde estaba; quien no, pasa por el lobby
execute if score #viejo sh_juego matches 1 as @a[tag=!sh_nacido,tag=!sh_cola,tag=!sh_lobby,tag=!sh_cine] run function serie_hardcore:lobby/clase
execute if score #viejo sh_juego matches 1 run tag @a[tag=sh_clase,tag=!sh_cola,tag=!sh_lobby,tag=!sh_cine] add sh_nacido
execute if score #estado sh_juego matches 0 run tag @a[tag=!sh_lobby] add sh_entra
execute if score #estado sh_juego matches 1 if score #t sh_muerte matches -1 run tag @a[tag=!sh_nacido,tag=!sh_cola,tag=!sh_cine,tag=!sh_lobby] add sh_entra
execute if entity @a[tag=sh_entra] run function serie_hardcore:lobby/preparar
execute if entity @a[tag=sh_lobby] run function serie_hardcore:lobby/activo
# --- Caida
execute if score #cine sh_juego matches -1 run tag @a[tag=sh_cine] add sh_cola
execute if score #cine sh_juego matches -1 run tag @a[tag=sh_cine] remove sh_cine
scoreboard players set #hay sh_juego 0
# Control unico: nadie cae sin clase elegida en el lobby
execute if score #t sh_muerte matches -1 as @a[tag=sh_cola,tag=!sh_clase] at @s if dimension minecraft:overworld run function serie_hardcore:lobby/esperar
execute if score #cine sh_juego matches -1 if score #t sh_muerte matches -1 as @a[tag=sh_cola,tag=!sh_clase,scores={sh_espera=..40}] at @s if dimension minecraft:overworld run function serie_hardcore:lobby/volver
execute if score #cine sh_juego matches -1 if score #t sh_muerte matches -1 as @a[tag=sh_cola,tag=sh_clase] at @s if dimension minecraft:overworld run scoreboard players set #hay sh_juego 1
execute if entity @a[tag=sh_cae] run scoreboard players set #hay sh_juego 0
execute if score #hay sh_juego matches 1 run function serie_hardcore:caida/preparar
execute if score #cine sh_juego matches 0.. run function serie_hardcore:caida/tick
execute as @a[tag=sh_cae] at @s run function serie_hardcore:caida/cayendo
execute as @a[tag=sh_piso] run function serie_hardcore:caida/piso
execute as @a[tag=sh_mano,tag=!sh_cae] run function serie_hardcore:caida/mano_fin
execute unless entity @a[tag=sh_cae] run kill @e[tag=sh_rayo]
execute unless entity @a[tag=sh_cae] if score #cine sh_juego matches -1 run kill @e[type=block_display,tag=sh_haz]
execute if score #humo sh_juego matches 1.. run function serie_hardcore:caida/humo
execute as @e[type=marker,tag=sh_onda] at @s run function serie_hardcore:caida/onda
# --- Arma inicial: quien aun no la recibio en este intento
scoreboard players remove @a[scores={sh_espera=1..}] sh_espera 1
execute as @a[tag=!sh_arma,gamemode=!spectator] unless score @s sh_espera matches 1.. run function serie_hardcore:comprobar
# --- Muerte: el mod de reinicio pasa a espectador a quien muere
execute as @a[tag=sh_vivo,tag=!sh_cola,tag=!sh_cine,gamemode=spectator] at @s unless dimension hardcoreworldreset:limbo run function serie_hardcore:muerte/morir
tag @a[tag=!sh_vivo,gamemode=survival] add sh_vivo
execute if score #t sh_muerte matches 0.. run function serie_hardcore:muerte/animar
