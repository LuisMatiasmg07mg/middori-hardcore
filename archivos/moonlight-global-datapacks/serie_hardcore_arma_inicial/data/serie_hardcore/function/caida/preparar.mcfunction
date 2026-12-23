scoreboard players set #cine sh_juego 0
scoreboard players set #carga sh_juego 0
scoreboard players set #listo sh_juego 0
execute as @a[tag=sh_cola,tag=sh_clase] at @s if dimension minecraft:overworld run tag @s add sh_cine
tag @a[tag=sh_cine] remove sh_cola
gamemode spectator @a[tag=sh_cine]
# Centro: junto a un jugador que ya este en el mundo; si no hay, donde aparecio el grupo
tag @a remove sh_ancla
execute as @a[tag=sh_nacido,tag=!sh_cine,gamemode=!spectator] at @s if dimension minecraft:overworld run tag @s add sh_ancla
execute store result score #anclas sh_juego if entity @a[tag=sh_ancla]
execute if score #anclas sh_juego matches 0 run tag @a[tag=sh_cine,limit=1] add sh_ancla
execute as @a[tag=sh_ancla,limit=1,sort=random] run function serie_hardcore:caida/centro
tag @a remove sh_ancla
execute as @a[tag=sh_cine] run function serie_hardcore:caida/negro
function serie_hardcore:caida/reunir with storage serie_hardcore:caida c
