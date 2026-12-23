scoreboard players set #seg sh_juego 0
execute in hardcoreworldreset:limbo positioned 1000 100 1000 run kill @e[type=item,distance=..60]
execute as @a[tag=sh_lobby,tag=sh_arma] store result score @s sh_kit run clear @s *[minecraft:custom_data~{sh_kit:1b}] 0
execute as @a[tag=sh_lobby,tag=sh_arma] unless score @s sh_kit = @s sh_exp run scoreboard players set @s sh_cl 0
effect give @a[tag=sh_lobby] minecraft:instant_health 1 0 true
execute in hardcoreworldreset:limbo positioned 1008.5 101 1004.5 unless entity @e[type=dummmmmmy:target_dummy,distance=..1.5] run function serie_hardcore:lobby/muneco {x:"1008.5",z:"1004.5",r:"90"}
execute in hardcoreworldreset:limbo positioned 992.5 101 1004.5 unless entity @e[type=dummmmmmy:target_dummy,distance=..1.5] run function serie_hardcore:lobby/muneco {x:"992.5",z:"1004.5",r:"-90"}
