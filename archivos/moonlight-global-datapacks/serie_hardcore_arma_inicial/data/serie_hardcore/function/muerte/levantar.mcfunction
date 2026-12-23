# Cierra la pantalla de derribado de Hardcore Revival, que taparia la animacion
execute as @a if data entity @s BalmData.HardcoreRevivalData{KnockedOut:1b} run revive @s true
