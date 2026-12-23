# En el lobby se entrega el equipo de practica; en el mundo, el de verdad
tag @s add sh_arma
execute if entity @s[tag=sh_lobby] run return run loot give @s loot serie_hardcore:practica/arcane_wizard
loot give @s loot serie_hardcore:arma/arcane_wizard
