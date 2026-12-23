# El mod "nucleo" la toca en bucle, en su propio canal de volumen, mientras llegue este aviso
scoreboard players add @s sh_mus 1
execute if score @s sh_mus matches 40.. run playsound serie_hardcore:lobby record @s ~ ~ ~ 1 1 1
execute if score @s sh_mus matches 40.. run scoreboard players set @s sh_mus 0
