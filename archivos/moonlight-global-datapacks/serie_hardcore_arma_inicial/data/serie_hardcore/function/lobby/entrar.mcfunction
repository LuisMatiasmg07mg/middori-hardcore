# La cancion empieza de cero (tambien al reconectar)
scoreboard players set @s sh_mus 0
# El primero en entrar es el anfitrion
execute unless data storage serie_hardcore:caida c.x run function serie_hardcore:caida/centro
execute if score #estado sh_juego matches 0 unless score #host sh_juego matches 1 run tag @s add sh_host
execute if score #estado sh_juego matches 0 run scoreboard players set #host sh_juego 1
tag @s remove sh_entra
tag @s add sh_lobby
tag @s remove sh_ok
clear @s *[minecraft:custom_data~{sh_kit:1b}]
scoreboard players reset @s sh_cl
tag @s remove sh_arma
gamemode adventure @s
execute in hardcoreworldreset:limbo run tp @s 1000.5 101 1006.5 180 -8
title @s times 10 60 20
title @s subtitle {"text": "Elige tu clase para poder jugar", "color": "gray"}
title @s title {"text": "LOBBY", "color": "gold", "bold": true}
tellraw @s[tag=sh_host] [{"text": "Eres el anfitrión. ", "color": "gold"}, {"text": "Invita a tus amigos y pulsa COMENZAR cuando todos tengan clase y estén listos.", "color": "gray"}]
execute if score #estado sh_juego matches 1 run tellraw @s [{"text": "La partida ya empezó. ", "color": "gold"}, {"text": "Elige tu clase y pulsa ESTOY LISTO para caer junto a los demás.", "color": "gray"}]
execute at @s run playsound minecraft:block.beacon.activate master @s ~ ~ ~ 0.6 0.8
tellraw @s [{"text":"Pulsa TAB ","color":"gold"},{"text":"para ver a la gente e invitarla a tu party.","color":"gray"}]
