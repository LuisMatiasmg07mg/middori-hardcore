scoreboard players set #cine sh_juego 1
# Amanecer solo si cae el grupo entero (no se toca la hora de una partida en marcha)
execute if score #anclas sh_juego matches 0 run time set 23250
execute if score #anclas sh_juego matches 0 run weather clear
