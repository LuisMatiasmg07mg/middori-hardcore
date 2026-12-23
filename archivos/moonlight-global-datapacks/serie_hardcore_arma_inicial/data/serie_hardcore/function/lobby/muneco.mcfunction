$kill @e[type=dummmmmmy:target_dummy,x=$(x),y=101,z=$(z),distance=1.5..5]
$execute positioned $(x) 103.6 $(z) run kill @e[type=text_display,tag=sh_muneco,distance=..1]
$summon dummmmmmy:target_dummy $(x) 101 $(z) {Rotation:[$(r)f,0f],PersistenceRequired:1b,CustomName:'"Muñeco de prueba"',Tags:["sh_lob"]}
$summon text_display $(x) 103.6 $(z) {Tags:["sh_lob","sh_muneco"],billboard:"center",background:0,text:'[{"text":"MUÑECO DE PRUEBA","color":"gold","bold":true},{"text":"\\nPrueba aquí tu clase: nada se gasta","color":"gray","bold":false}]',transformation:{translation:[0f,0f,0f],left_rotation:[0f,0f,0f,1f],right_rotation:[0f,0f,0f,1f],scale:[0.7f,0.7f,0.7f]}}
