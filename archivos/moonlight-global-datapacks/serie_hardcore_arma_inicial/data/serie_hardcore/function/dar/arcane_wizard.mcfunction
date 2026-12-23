# En el lobby se entrega el equipo de practica; en el mundo, el de verdad
tag @s add sh_arma
tag @s remove sh_mana1
tag @s remove sh_mana2
tag @s add sh_mana1
tag @s add sh_ct
execute if entity @s[tag=sh_lobby] run return run loot give @s loot serie_hardcore:practica/arcane_wizard
loot give @s loot serie_hardcore:arma/arcane_wizard
