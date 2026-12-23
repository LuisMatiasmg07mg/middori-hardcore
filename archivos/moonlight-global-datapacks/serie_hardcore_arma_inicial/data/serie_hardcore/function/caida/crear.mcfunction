# Un meteorito por jugador, repartidos alrededor del centro
kill @e[tag=sh_caida]
scoreboard players set #i sh_id 0
$execute in minecraft:overworld positioned $(x) $(y) $(z) positioned over motion_blocking_no_leaves run summon marker ~ ~ ~ {Tags:["sh_caida","sh_c"]}
execute as @a[tag=sh_cine] run function serie_hardcore:caida/meteorito
$execute in minecraft:overworld run spreadplayers $(x) $(z) 4 10 false @e[type=marker,tag=sh_obj]
execute as @e[type=marker,tag=sh_obj] at @s positioned over motion_blocking_no_leaves run function serie_hardcore:caida/bajar
# Grupo ya situado: el centro pasa a ser el del primer punto de caida
execute as @e[type=marker,tag=sh_c,limit=1] at @s positioned over motion_blocking_no_leaves run tp @s ~ ~ ~
