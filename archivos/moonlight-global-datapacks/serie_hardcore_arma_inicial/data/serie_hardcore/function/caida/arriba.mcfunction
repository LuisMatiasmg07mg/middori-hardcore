# Alturas escalonadas para no caer todos en el mismo instante
scoreboard players operation #h sh_juego = @s sh_id
scoreboard players set #4 sh_juego 4
scoreboard players operation #h sh_juego %= #4 sh_juego
execute if score #h sh_juego matches 0 run tp @a[tag=sh_yo,limit=1] ~ ~150 ~ ~ 35
execute if score #h sh_juego matches 1 run tp @a[tag=sh_yo,limit=1] ~ ~155 ~ ~ 35
execute if score #h sh_juego matches 2 run tp @a[tag=sh_yo,limit=1] ~ ~160 ~ ~ 35
execute if score #h sh_juego matches 3 run tp @a[tag=sh_yo,limit=1] ~ ~165 ~ ~ 35
