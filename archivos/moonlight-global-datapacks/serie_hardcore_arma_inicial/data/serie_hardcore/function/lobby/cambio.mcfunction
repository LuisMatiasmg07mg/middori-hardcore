# Clase nueva: fuera el arma y las runas de la anterior; comprobar.mcfunction entrega las nuevas
scoreboard players operation @s sh_cl = #c sh_juego
clear @s *[minecraft:custom_data~{sh_kit:1b}]
scoreboard players set @s sh_exp 17
execute if score @s sh_cl matches 2..3 run scoreboard players set @s sh_exp 1
execute if score @s sh_cl matches 4 run scoreboard players set @s sh_exp 9
tag @s remove sh_arma
tag @s remove sh_mana1
tag @s remove sh_mana2
tag @s remove sh_ct
