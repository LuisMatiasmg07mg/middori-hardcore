# Quema lo que hay encima y abre un crater poco profundo; solo toca terreno natural
fill ~-2 ~ ~-2 ~2 ~14 ~2 minecraft:air replace #serie_hardcore:quemable
# La arena se funde para que no se desplome sobre el jugador
fill ~-4 ~-3 ~-4 ~4 ~6 ~4 minecraft:sandstone replace #minecraft:sand
fill ~-4 ~-3 ~-4 ~4 ~6 ~4 minecraft:cobblestone replace minecraft:gravel
fill ~-1 ~3 ~-2 ~1 ~3 ~-2 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~3 ~-1 ~2 ~3 ~-1 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~3 ~0 ~2 ~3 ~0 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~3 ~1 ~2 ~3 ~1 minecraft:air replace #serie_hardcore:terreno
fill ~-1 ~3 ~2 ~1 ~3 ~2 minecraft:air replace #serie_hardcore:terreno
fill ~-1 ~2 ~-2 ~1 ~2 ~-2 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~2 ~-1 ~2 ~2 ~-1 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~2 ~0 ~2 ~2 ~0 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~2 ~1 ~2 ~2 ~1 minecraft:air replace #serie_hardcore:terreno
fill ~-1 ~2 ~2 ~1 ~2 ~2 minecraft:air replace #serie_hardcore:terreno
fill ~-1 ~1 ~-2 ~1 ~1 ~-2 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~1 ~-1 ~2 ~1 ~-1 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~1 ~0 ~2 ~1 ~0 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~1 ~1 ~2 ~1 ~1 minecraft:air replace #serie_hardcore:terreno
fill ~-1 ~1 ~2 ~1 ~1 ~2 minecraft:air replace #serie_hardcore:terreno
fill ~-1 ~0 ~-2 ~1 ~0 ~-2 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~0 ~-1 ~2 ~0 ~-1 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~0 ~0 ~2 ~0 ~0 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~0 ~1 ~2 ~0 ~1 minecraft:air replace #serie_hardcore:terreno
fill ~-1 ~0 ~2 ~1 ~0 ~2 minecraft:air replace #serie_hardcore:terreno
fill ~-1 ~-2 ~-2 ~1 ~-2 ~-2 minecraft:blackstone replace #serie_hardcore:hueco
fill ~-2 ~-2 ~-1 ~2 ~-2 ~-1 minecraft:blackstone replace #serie_hardcore:hueco
fill ~-2 ~-2 ~0 ~2 ~-2 ~0 minecraft:blackstone replace #serie_hardcore:hueco
fill ~-2 ~-2 ~1 ~2 ~-2 ~1 minecraft:blackstone replace #serie_hardcore:hueco
fill ~-1 ~-2 ~2 ~1 ~-2 ~2 minecraft:blackstone replace #serie_hardcore:hueco
fill ~-1 ~-1 ~-3 ~1 ~-1 ~-3 minecraft:coarse_dirt replace #serie_hardcore:terreno
fill ~-2 ~-1 ~-2 ~2 ~-1 ~-2 minecraft:coarse_dirt replace #serie_hardcore:terreno
fill ~-3 ~-1 ~-1 ~3 ~-1 ~-1 minecraft:coarse_dirt replace #serie_hardcore:terreno
fill ~-3 ~-1 ~0 ~3 ~-1 ~0 minecraft:coarse_dirt replace #serie_hardcore:terreno
fill ~-3 ~-1 ~1 ~3 ~-1 ~1 minecraft:coarse_dirt replace #serie_hardcore:terreno
fill ~-2 ~-1 ~2 ~2 ~-1 ~2 minecraft:coarse_dirt replace #serie_hardcore:terreno
fill ~-1 ~-1 ~3 ~1 ~-1 ~3 minecraft:coarse_dirt replace #serie_hardcore:terreno
fill ~-0 ~-1 ~-3 ~0 ~-1 ~-3 minecraft:cobbled_deepslate replace #serie_hardcore:terreno
fill ~-2 ~-1 ~-2 ~2 ~-1 ~-2 minecraft:cobbled_deepslate replace #serie_hardcore:terreno
fill ~-2 ~-1 ~-1 ~2 ~-1 ~-1 minecraft:cobbled_deepslate replace #serie_hardcore:terreno
fill ~-3 ~-1 ~0 ~3 ~-1 ~0 minecraft:cobbled_deepslate replace #serie_hardcore:terreno
fill ~-2 ~-1 ~1 ~2 ~-1 ~1 minecraft:cobbled_deepslate replace #serie_hardcore:terreno
fill ~-2 ~-1 ~2 ~2 ~-1 ~2 minecraft:cobbled_deepslate replace #serie_hardcore:terreno
fill ~-0 ~-1 ~3 ~0 ~-1 ~3 minecraft:cobbled_deepslate replace #serie_hardcore:terreno
fill ~-1 ~-2 ~-2 ~1 ~-2 ~-2 minecraft:blackstone replace #serie_hardcore:terreno
fill ~-2 ~-2 ~-1 ~2 ~-2 ~-1 minecraft:blackstone replace #serie_hardcore:terreno
fill ~-2 ~-2 ~0 ~2 ~-2 ~0 minecraft:blackstone replace #serie_hardcore:terreno
fill ~-2 ~-2 ~1 ~2 ~-2 ~1 minecraft:blackstone replace #serie_hardcore:terreno
fill ~-1 ~-2 ~2 ~1 ~-2 ~2 minecraft:blackstone replace #serie_hardcore:terreno
fill ~-1 ~-1 ~-2 ~1 ~-1 ~-2 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~-1 ~-1 ~2 ~-1 ~-1 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~-1 ~0 ~2 ~-1 ~0 minecraft:air replace #serie_hardcore:terreno
fill ~-2 ~-1 ~1 ~2 ~-1 ~1 minecraft:air replace #serie_hardcore:terreno
fill ~-1 ~-1 ~2 ~1 ~-1 ~2 minecraft:air replace #serie_hardcore:terreno
execute positioned ~0.2 ~-1 ~2.7 if block ~ ~ ~ #serie_hardcore:terreno run setblock ~ ~ ~ minecraft:smooth_basalt
execute positioned ~-2.6 ~-1 ~0.4 if block ~ ~ ~ #serie_hardcore:terreno run setblock ~ ~ ~ minecraft:blackstone
execute positioned ~-3.5 ~-1 ~2.5 if block ~ ~ ~ #serie_hardcore:terreno run setblock ~ ~ ~ minecraft:blackstone
execute positioned ~0.6 ~-1 ~3.5 if block ~ ~ ~ #serie_hardcore:terreno run setblock ~ ~ ~ minecraft:smooth_basalt
execute positioned ~0.7 ~-1 ~-4.0 if block ~ ~ ~ #serie_hardcore:terreno run setblock ~ ~ ~ minecraft:smooth_basalt
execute positioned ~0.9 ~-1 ~4.2 if block ~ ~ ~ #serie_hardcore:terreno run setblock ~ ~ ~ minecraft:tuff
execute positioned ~1.4 ~-1 ~-3.8 if block ~ ~ ~ #serie_hardcore:terreno run setblock ~ ~ ~ minecraft:blackstone
execute positioned ~1.6 ~-1 ~2.6 if block ~ ~ ~ #serie_hardcore:terreno run setblock ~ ~ ~ minecraft:tuff
execute positioned ~4.0 ~-1 ~-1.0 if block ~ ~ ~ #serie_hardcore:terreno run setblock ~ ~ ~ minecraft:smooth_basalt
setblock ~1 ~-2 ~ minecraft:smooth_basalt
setblock ~-1 ~-2 ~1 minecraft:smooth_basalt
