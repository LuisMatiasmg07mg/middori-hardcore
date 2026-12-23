# Semilla nueva: otra vez lobby, clase y confirmacion del anfitrion
scoreboard players set #estado sh_juego 0
scoreboard players set #viejo sh_juego 0
scoreboard players set #cuenta sh_juego -1
scoreboard players set #pg sh_juego 0
execute unless entity @a[tag=sh_host] run scoreboard players set #host sh_juego 0
tag @a remove sh_ok
function serie_hardcore:caida/centro
