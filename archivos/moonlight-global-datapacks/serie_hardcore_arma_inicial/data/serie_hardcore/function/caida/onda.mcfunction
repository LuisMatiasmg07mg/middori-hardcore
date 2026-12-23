# Onda expansiva: un anillo de polvo que se abre
scoreboard players add @s sh_t 1
execute if score @s sh_t matches 1 run function serie_hardcore:caida/onda1
execute if score @s sh_t matches 2 run function serie_hardcore:caida/onda2
execute if score @s sh_t matches 3 run function serie_hardcore:caida/onda3
execute if score @s sh_t matches 4 run function serie_hardcore:caida/onda4
execute if score @s sh_t matches 5 run function serie_hardcore:caida/onda5
execute if score @s sh_t matches 6 run function serie_hardcore:caida/onda6
execute if score @s sh_t matches 7 run function serie_hardcore:caida/onda7
execute if score @s sh_t matches 8 run function serie_hardcore:caida/onda8
execute if score @s sh_t matches 9.. run kill @s
