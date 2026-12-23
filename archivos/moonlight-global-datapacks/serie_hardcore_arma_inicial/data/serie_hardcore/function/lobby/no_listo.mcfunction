tag @s remove sh_ok
tellraw @a [{"selector": "@s", "color": "gold"}, {"text": " ya no está listo", "color": "gray"}]
execute if score #cuenta sh_juego matches 0.. run title @a title {"text": "", "color": "white"}
scoreboard players set #cuenta sh_juego -1
