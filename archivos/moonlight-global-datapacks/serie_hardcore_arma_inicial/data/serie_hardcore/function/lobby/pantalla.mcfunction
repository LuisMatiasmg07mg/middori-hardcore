scoreboard players set #pulso sh_juego 0
bossbar add serie_hardcore:lobby ""
bossbar set serie_hardcore:lobby color yellow
execute if score #estado sh_juego matches 0 run bossbar set serie_hardcore:lobby players @a[tag=sh_lobby]
execute store result bossbar serie_hardcore:lobby max run scoreboard players get #total sh_juego
execute store result bossbar serie_hardcore:lobby value run scoreboard players get #ok sh_juego
bossbar set serie_hardcore:lobby name [{"text": "Listos ", "color": "gold"}, {"score": {"name": "#ok", "objective": "sh_juego"}, "color": "white"}, {"text": " de ", "color": "gold"}, {"score": {"name": "#total", "objective": "sh_juego"}, "color": "white"}]
data modify entity @e[type=text_display,tag=sh_lista,limit=1] text set value '[{"text": "Listos: ", "color": "green"}, {"selector": "@a[tag=sh_lobby,tag=sh_ok]", "color": "white"}, {"text": "\\nCon clase: ", "color": "gold"}, {"selector": "@a[tag=sh_lobby,tag=sh_clase,tag=!sh_ok]", "color": "white"}, {"text": "\\nSin clase: ", "color": "red"}, {"selector": "@a[tag=sh_lobby,tag=!sh_clase]", "color": "gray"}]'
title @a[tag=sh_lobby,tag=!sh_clase] actionbar [{"text": "Tienes que elegir una clase: ", "color": "red"}, {"text": "clic derecho en la biblioteca", "color": "gray"}]
title @a[tag=sh_lobby,tag=sh_clase,tag=!sh_ok] actionbar [{"text": "Clase elegida. ", "color": "green"}, {"text": "Clic derecho en ESTOY LISTO", "color": "gray"}]
execute in hardcoreworldreset:limbo positioned 1000.5 108 997.5 run particle minecraft:lava ~ ~ ~ 1.5 0.2 1.5 0 2
execute in hardcoreworldreset:limbo positioned 1000.5 112 997.5 run particle minecraft:flame ~ ~ ~ 2.6 2.6 2.6 0.01 14
