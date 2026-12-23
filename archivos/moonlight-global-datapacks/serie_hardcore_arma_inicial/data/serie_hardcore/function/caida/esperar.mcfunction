# Pantalla negra hasta que el terreno este generado (maximo 40 s)
scoreboard players add #carga sh_juego 1
execute as @a[tag=sh_cine] run function serie_hardcore:caida/pantalla_carga
function serie_hardcore:caida/reunido with storage serie_hardcore:caida c
execute if score #carga sh_juego matches 20.. run function serie_hardcore:caida/comprobar with storage serie_hardcore:caida c
execute if score #listo sh_juego matches 50 run function serie_hardcore:caida/crear with storage serie_hardcore:caida c
execute if score #listo sh_juego matches 70.. run function serie_hardcore:caida/empezar
execute if score #carga sh_juego matches 800 if score #listo sh_juego matches ..49 run scoreboard players set #listo sh_juego 49
