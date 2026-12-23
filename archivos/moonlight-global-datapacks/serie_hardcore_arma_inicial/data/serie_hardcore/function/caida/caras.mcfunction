# x de la camara en centesimas: de -(150n+100) a +(150n+100), n = jugadores
scoreboard players operation #t2 sh_juego = #cine sh_juego
scoreboard players remove #t2 sh_juego 212
scoreboard players set #300 sh_juego 300
scoreboard players set #2 sh_juego 2
scoreboard players set #dur sh_juego 78
scoreboard players operation #an sh_juego = #i sh_id
scoreboard players operation #an sh_juego *= #300 sh_juego
scoreboard players add #an sh_juego 200
scoreboard players operation #px sh_juego = #an sh_juego
scoreboard players operation #px sh_juego *= #t2 sh_juego
scoreboard players operation #px sh_juego /= #dur sh_juego
scoreboard players operation #an sh_juego /= #2 sh_juego
scoreboard players operation #px sh_juego -= #an sh_juego
execute store result storage serie_hardcore:caida o.p double 0.01 run scoreboard players get #px sh_juego
execute at @e[type=marker,tag=sh_orb,limit=1] as @e[type=armor_stand,tag=sh_cam2,limit=1] run function serie_hardcore:caida/caras2 with storage serie_hardcore:caida o
