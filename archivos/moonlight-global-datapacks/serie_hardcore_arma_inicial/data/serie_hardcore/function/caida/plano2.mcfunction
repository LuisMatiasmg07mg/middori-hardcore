execute at @e[type=marker,tag=sh_c,limit=1] run summon marker ~ ~556 ~ {Tags:["sh_caida","sh_orb"],Rotation:[-55f,-10f]}
scoreboard players set #radio sh_juego 1500
execute as @e[type=item_display,tag=sh_met] run function serie_hardcore:caida/colocar
execute at @e[type=marker,tag=sh_orb,limit=1] run function serie_hardcore:caida/lineas
