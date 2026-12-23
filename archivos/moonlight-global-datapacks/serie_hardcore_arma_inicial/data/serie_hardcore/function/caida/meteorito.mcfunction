# @s = jugador
scoreboard players add #i sh_id 1
scoreboard players operation @s sh_id = #i sh_id
execute at @e[type=marker,tag=sh_c,limit=1] summon marker run function serie_hardcore:caida/objetivo
function serie_hardcore:caida/roca
loot replace entity @e[type=skeleton,tag=sh_cara_nueva,limit=1] armor.head loot serie_hardcore:cabeza
team join sh_rojo @e[type=skeleton,tag=sh_cara_nueva]
tag @e[type=skeleton,tag=sh_cara_nueva] remove sh_cara_nueva
