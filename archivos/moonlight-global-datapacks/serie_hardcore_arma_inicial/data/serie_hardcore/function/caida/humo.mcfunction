scoreboard players remove #humo sh_juego 1
execute at @e[type=marker,tag=sh_humo] positioned ~ ~ ~ if predicate {condition:"minecraft:random_chance",chance:0.12} run particle minecraft:campfire_cosy_smoke ~ ~0.3 ~ 2.4 0.1 2.4 0.004 1 force
execute at @e[type=marker,tag=sh_humo] run particle minecraft:flame ~ ~0.2 ~ 2 0.1 2 0.005 1
execute if score #humo sh_juego matches 0 run kill @e[type=marker,tag=sh_humo]
