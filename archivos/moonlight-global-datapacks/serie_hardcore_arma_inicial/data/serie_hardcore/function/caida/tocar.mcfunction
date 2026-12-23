# Si toca copas de arboles las quema y sigue bajando (solo cuando cae el grupo entero)
execute if score #anclas sh_juego matches 0 if score @s sh_t matches ..500 if block ~ ~-0.6 ~ #serie_hardcore:copa run return run fill ~-2 ~-20 ~-2 ~2 ~2 ~2 minecraft:air replace #serie_hardcore:quemable
function serie_hardcore:caida/impacto
