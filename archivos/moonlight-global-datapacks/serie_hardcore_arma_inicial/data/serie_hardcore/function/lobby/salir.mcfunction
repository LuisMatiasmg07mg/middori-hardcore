stopsound @s record serie_hardcore:lobby
clear @s *[minecraft:custom_data~{sh_kit:1b}]
tag @s remove sh_arma
scoreboard players reset @s sh_cl
tag @s remove sh_lobby
tag @s remove sh_ok
tag @s add sh_cola
title @s actionbar ""
gamemode spectator @s
function serie_hardcore:caida/negro
function serie_hardcore:caida/al_mundo with storage serie_hardcore:caida c
