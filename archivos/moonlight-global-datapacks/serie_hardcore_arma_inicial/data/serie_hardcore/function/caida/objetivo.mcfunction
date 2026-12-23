tag @s add sh_caida
tag @s add sh_obj
scoreboard players operation @s sh_id = #i sh_id
# Separados de salida: sobre el mar spreadplayers no encuentra sitio y los dejaria a todos en el mismo punto
scoreboard players operation #r sh_juego = #i sh_id
scoreboard players set #8 sh_juego 8
scoreboard players operation #r sh_juego %= #8 sh_juego
execute if score #r sh_juego matches 1 at @s run tp @s ~3 ~ ~0
execute if score #r sh_juego matches 2 at @s run tp @s ~-3 ~ ~0
execute if score #r sh_juego matches 3 at @s run tp @s ~0 ~ ~4
execute if score #r sh_juego matches 4 at @s run tp @s ~0 ~ ~-4
execute if score #r sh_juego matches 5 at @s run tp @s ~5 ~ ~5
execute if score #r sh_juego matches 6 at @s run tp @s ~-5 ~ ~-5
execute if score #r sh_juego matches 7 at @s run tp @s ~5 ~ ~-5
