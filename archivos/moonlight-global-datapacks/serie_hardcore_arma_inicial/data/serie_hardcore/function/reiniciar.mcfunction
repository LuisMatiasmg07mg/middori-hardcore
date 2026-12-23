stopsound @s record serie_hardcore:lobby
tag @s remove sh_arma
scoreboard players reset @s sh_cl
tag @s remove sh_clase
tag @s remove sh_ok
tag @s remove sh_nacido
tag @s remove sh_cine
tag @s remove sh_lobby
tag @s remove sh_cae
tag @s remove sh_piso
attribute @s minecraft:generic.gravity base set 0.08
attribute @s minecraft:generic.fall_damage_multiplier base set 1
effect clear @s
team leave @s
tag @s add sh_cola
# Margen tras volver, para que el borrado de inventario no se lleve el arma
scoreboard players set @s sh_espera 100
# Pantalla de carga mientras se borra y se genera el mundo
execute if score #t sh_muerte matches -1 run function serie_hardcore:caida/pantalla_carga
