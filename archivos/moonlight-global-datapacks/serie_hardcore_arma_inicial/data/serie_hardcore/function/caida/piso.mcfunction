scoreboard players remove @s sh_t 1
# Temblor corto de camara
execute if score @s sh_t matches 52..59 at @s run function serie_hardcore:caida/temblor
execute if score @s sh_t matches ..0 run attribute @s minecraft:generic.fall_damage_multiplier base set 1
execute if score @s sh_t matches ..0 run tag @s remove sh_piso
