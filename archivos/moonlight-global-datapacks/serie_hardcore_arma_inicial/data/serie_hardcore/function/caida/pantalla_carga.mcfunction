# @s; se renueva cada segundo
execute store result score #seg sh_juego run time query gametime
scoreboard players set #20 sh_juego 20
scoreboard players operation #seg sh_juego %= #20 sh_juego
execute if score #seg sh_juego matches 0 run function serie_hardcore:caida/negro
