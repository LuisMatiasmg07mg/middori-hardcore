# Mira si desde aqui se ve el punto de caida
execute positioned ~ ~5 ~ facing entity @e[type=marker,tag=sh_c,limit=1] feet run summon marker ~ ~ ~ {Tags:["sh_caida","sh_cand"]}
scoreboard players set #pasos sh_juego 0
execute positioned ~ ~5 ~ facing entity @e[type=marker,tag=sh_c,limit=1] feet run function serie_hardcore:caida/rayo
execute if score #cam sh_juego matches 1 at @e[type=marker,tag=sh_cand,limit=1] facing entity @e[type=marker,tag=sh_c,limit=1] feet as @e[type=marker,tag=sh_cand,limit=1] rotated ~ -20 run function serie_hardcore:caida/camara2
kill @e[type=marker,tag=sh_cand]
