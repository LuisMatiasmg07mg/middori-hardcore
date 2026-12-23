# A la altura exacta de la ultima toma, un poco escalonados para no llegar todos en el mismo instante
scoreboard players operation #h sh_juego = @s sh_id
scoreboard players set #4 sh_juego 4
scoreboard players operation #h sh_juego %= #4 sh_juego
function serie_hardcore:caida/arriba2 with storage serie_hardcore:caida o
