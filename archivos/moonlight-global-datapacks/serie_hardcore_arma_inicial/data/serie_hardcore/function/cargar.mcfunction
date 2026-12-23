scoreboard objectives add sh_juego dummy
# Si sh_espera ya existia, el mundo es anterior al lobby (la hora no sirve: el mod de reinicio guarda siempre 0)
execute store success score #nuevo sh_juego run scoreboard objectives add sh_espera dummy
scoreboard objectives add sh_muerte dummy
scoreboard objectives add sh_id dummy
scoreboard objectives add sh_mus dummy
scoreboard players reset * sh_mus
scoreboard objectives add sh_t dummy
scoreboard players set #t sh_muerte -1
team add sh_rojo
scoreboard objectives add sh_cl dummy
scoreboard objectives add sh_kit dummy
scoreboard objectives add sh_exp dummy
team modify sh_rojo friendlyFire false
team modify sh_rojo color red
# Si se cerro el mundo a mitad de la caida, se repite al volver
function serie_hardcore:caida/limpiar
scoreboard players set #cuenta sh_juego -1
execute unless score #estado sh_juego matches 0.. run function serie_hardcore:inicializar
