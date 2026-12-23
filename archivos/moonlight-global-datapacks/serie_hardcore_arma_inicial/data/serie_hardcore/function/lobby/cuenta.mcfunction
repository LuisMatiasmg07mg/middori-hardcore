# Si entra alguien nuevo o alguien se queda sin clase, se cancela
execute if entity @a[tag=!sh_ok] run return run function serie_hardcore:lobby/cancelar
execute if score #cuenta sh_juego matches 100 run title @a times 0 25 5
execute if score #cuenta sh_juego matches 100 run title @a subtitle {"text": "Prepárate para caer", "color": "gray"}
execute if score #cuenta sh_juego matches 100 run title @a title {"text": "5", "color": "gold", "bold": true}
execute if score #cuenta sh_juego matches 100 as @a at @s run playsound minecraft:block.note_block.bass master @s ~ ~ ~ 1 0.6
execute if score #cuenta sh_juego matches 80 run title @a title {"text": "4", "color": "gold", "bold": true}
execute if score #cuenta sh_juego matches 80 as @a at @s run playsound minecraft:block.note_block.bass master @s ~ ~ ~ 1 0.8
execute if score #cuenta sh_juego matches 60 run title @a title {"text": "3", "color": "gold", "bold": true}
execute if score #cuenta sh_juego matches 60 as @a at @s run playsound minecraft:block.note_block.bass master @s ~ ~ ~ 1 1.0
execute if score #cuenta sh_juego matches 40 run title @a title {"text": "2", "color": "red", "bold": true}
execute if score #cuenta sh_juego matches 40 as @a at @s run playsound minecraft:block.note_block.bass master @s ~ ~ ~ 1 1.2
execute if score #cuenta sh_juego matches 20 run title @a title {"text": "1", "color": "red", "bold": true}
execute if score #cuenta sh_juego matches 20 as @a at @s run playsound minecraft:block.note_block.bass master @s ~ ~ ~ 1 1.4
execute if score #cuenta sh_juego matches 0 run return run function serie_hardcore:lobby/lanzar
scoreboard players remove #cuenta sh_juego 1
