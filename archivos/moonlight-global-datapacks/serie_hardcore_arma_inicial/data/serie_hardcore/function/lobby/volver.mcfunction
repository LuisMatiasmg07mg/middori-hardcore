# @s sin clase. Si no queda nadie jugando (reinicio tras morir) la partida entera vuelve al lobby
execute unless entity @a[tag=sh_nacido] if entity @a[tag=sh_cola,tag=!sh_clase,scores={sh_espera=41..}] run return 0
execute unless entity @a[tag=sh_nacido] if score #estado sh_juego matches 1 run function serie_hardcore:lobby/reabrir
tag @s remove sh_cola
tag @s add sh_entra
title @s clear
