tag @s remove sh_vivo
# Si alguien estaba cayendo, se corta: el mundo se va a borrar
execute if score #cine sh_juego matches 0.. run function serie_hardcore:caida/abortar
execute unless score #t sh_muerte matches 0.. run scoreboard players set #t sh_muerte 0
