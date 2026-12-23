# Sin clase no se puede estar listo. #c = numero de la clase elegida
scoreboard players set #c sh_juego 0
execute if data entity @s Inventory[{components:{"rpgclassselection:class_state":{activeClassState:{activeClassIdentifier:"rpgclassselection:archer"}}}}] run scoreboard players set #c sh_juego 1
execute if data entity @s Inventory[{components:{"rpgclassselection:class_state":{activeClassState:{activeClassIdentifier:"rpgclassselection:rogue"}}}}] run scoreboard players set #c sh_juego 2
execute if data entity @s Inventory[{components:{"rpgclassselection:class_state":{activeClassState:{activeClassIdentifier:"rpgclassselection:warrior"}}}}] run scoreboard players set #c sh_juego 3
execute if data entity @s Inventory[{components:{"rpgclassselection:class_state":{activeClassState:{activeClassIdentifier:"rpgclassselection:paladin"}}}}] run scoreboard players set #c sh_juego 4
execute if data entity @s Inventory[{components:{"rpgclassselection:class_state":{activeClassState:{activeClassIdentifier:"rpgclassselection:priest"}}}}] run scoreboard players set #c sh_juego 5
execute if data entity @s Inventory[{components:{"rpgclassselection:class_state":{activeClassState:{activeClassIdentifier:"rpgclassselection:fire_wizard"}}}}] run scoreboard players set #c sh_juego 6
execute if data entity @s Inventory[{components:{"rpgclassselection:class_state":{activeClassState:{activeClassIdentifier:"rpgclassselection:arcane_wizard"}}}}] run scoreboard players set #c sh_juego 7
execute if data entity @s Inventory[{components:{"rpgclassselection:class_state":{activeClassState:{activeClassIdentifier:"rpgclassselection:frost_wizard"}}}}] run scoreboard players set #c sh_juego 8
execute if score #c sh_juego matches 0 run tag @s remove sh_clase
execute if score #c sh_juego matches 1.. run tag @s add sh_clase
execute if entity @s[tag=sh_lobby] unless score @s sh_cl = #c sh_juego run function serie_hardcore:lobby/cambio
execute if entity @s[tag=sh_ok,tag=!sh_clase] run function serie_hardcore:lobby/no_listo
