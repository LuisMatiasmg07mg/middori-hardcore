# Postura de cabeza: Better Combat la toma del objeto en la mano. Con la mano vacia se usa uno invisible y temporal
tag @s add sh_mano
execute unless items entity @s weapon.mainhand * run return run item replace entity @s weapon.mainhand with minecraft:debug_stick[custom_data={sh_cabeza:1b},bettercombat:preset_id="serie_hardcore:caida",custom_model_data=7701,item_name='""',hide_tooltip={}]
item modify entity @s weapon.mainhand {function:"minecraft:set_components",components:{"bettercombat:preset_id":"serie_hardcore:caida"}}
