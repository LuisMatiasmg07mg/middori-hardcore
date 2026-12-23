# estado 0 = lobby (mundo recien creado), 1 = partida en marcha
scoreboard players set #estado sh_juego 0
scoreboard players set #lobby sh_juego 0
scoreboard players set #pg sh_juego 0
scoreboard players set #viejo sh_juego 0
# Mundos que ya existian antes de anadir el lobby: siguen como estaban
execute if score #nuevo sh_juego matches 0 run scoreboard players set #viejo sh_juego 1
execute if score #nuevo sh_juego matches 0 run scoreboard players set #estado sh_juego 1
