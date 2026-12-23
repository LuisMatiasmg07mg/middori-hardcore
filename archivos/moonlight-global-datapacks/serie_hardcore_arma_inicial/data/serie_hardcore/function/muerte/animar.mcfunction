# Animacion de muerte: 5 s, lo que tarda el mod en borrar el mundo
execute if score #t sh_muerte matches 0 run function serie_hardcore:muerte/levantar
execute if score #t sh_muerte matches 0 run title @a times 10 90 20
execute if score #t sh_muerte matches 0 run title @a subtitle {"text": "\ue100\uf801\ue101\uf801\ue102\uf801\ue103\uf801\ue104", "font": "serie_hardcore:muerte", "color": "#000000"}
execute if score #t sh_muerte matches 0 run title @a title {"text": "\ue000", "font": "serie_hardcore:muerte", "color": "white"}
execute if score #t sh_muerte matches 0 as @a at @s run playsound serie_hardcore:you_died master @s ~ ~ ~ 1 1 1
execute if score #t sh_muerte matches 6 run title @a subtitle {"text": "\ue100\uf801\ue101\uf801\ue102\uf801\ue103\uf801\ue104", "font": "serie_hardcore:muerte", "color": "#1c1c1c"}
execute if score #t sh_muerte matches 8 run title @a subtitle {"text": "\ue105\uf801\ue106\uf801\ue107\uf801\ue108\uf801\ue109", "font": "serie_hardcore:muerte", "color": "#393939"}
execute if score #t sh_muerte matches 10 run title @a subtitle {"text": "\ue10a\uf801\ue10b\uf801\ue10c\uf801\ue10d\uf801\ue10e", "font": "serie_hardcore:muerte", "color": "#555555"}
execute if score #t sh_muerte matches 12 run title @a subtitle {"text": "\ue10f\uf801\ue110\uf801\ue111\uf801\ue112\uf801\ue113", "font": "serie_hardcore:muerte", "color": "#717171"}
execute if score #t sh_muerte matches 14 run title @a subtitle {"text": "\ue114\uf801\ue115\uf801\ue116\uf801\ue117\uf801\ue118", "font": "serie_hardcore:muerte", "color": "#8e8e8e"}
execute if score #t sh_muerte matches 16 run title @a subtitle {"text": "\ue119\uf801\ue11a\uf801\ue11b\uf801\ue11c\uf801\ue11d", "font": "serie_hardcore:muerte", "color": "#aaaaaa"}
execute if score #t sh_muerte matches 18 run title @a subtitle {"text": "\ue11e\uf801\ue11f\uf801\ue120\uf801\ue121\uf801\ue122", "font": "serie_hardcore:muerte", "color": "#c6c6c6"}
execute if score #t sh_muerte matches 20 run title @a subtitle {"text": "\ue123\uf801\ue124\uf801\ue125\uf801\ue126\uf801\ue127", "font": "serie_hardcore:muerte", "color": "#e3e3e3"}
execute if score #t sh_muerte matches 22 run title @a subtitle {"text": "\ue128\uf801\ue129\uf801\ue12a\uf801\ue12b\uf801\ue12c", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 24 run title @a subtitle {"text": "\ue12d\uf801\ue12e\uf801\ue12f\uf801\ue130\uf801\ue131", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 26 run title @a subtitle {"text": "\ue132\uf801\ue133\uf801\ue134\uf801\ue135\uf801\ue136", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 28 run title @a subtitle {"text": "\ue137\uf801\ue138\uf801\ue139\uf801\ue13a\uf801\ue13b", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 30 run title @a subtitle {"text": "\ue13c\uf801\ue13d\uf801\ue13e\uf801\ue13f\uf801\ue140", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 32 run title @a subtitle {"text": "\ue141\uf801\ue142\uf801\ue143\uf801\ue144\uf801\ue145", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 34 run title @a subtitle {"text": "\ue146\uf801\ue147\uf801\ue148\uf801\ue149\uf801\ue14a", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 36 run title @a subtitle {"text": "\ue14b\uf801\ue14c\uf801\ue14d\uf801\ue14e\uf801\ue14f", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 38 run title @a subtitle {"text": "\ue150\uf801\ue151\uf801\ue152\uf801\ue153\uf801\ue154", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 40 run title @a subtitle {"text": "\ue155\uf801\ue156\uf801\ue157\uf801\ue158\uf801\ue159", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 42 run title @a subtitle {"text": "\ue15a\uf801\ue15b\uf801\ue15c\uf801\ue15d\uf801\ue15e", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 44 run title @a subtitle {"text": "\ue15f\uf801\ue160\uf801\ue161\uf801\ue162\uf801\ue163", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 46 run title @a subtitle {"text": "\ue164\uf801\ue165\uf801\ue166\uf801\ue167\uf801\ue168", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 48 run title @a subtitle {"text": "\ue169\uf801\ue16a\uf801\ue16b\uf801\ue16c\uf801\ue16d", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 50 run title @a subtitle {"text": "\ue16e\uf801\ue16f\uf801\ue170\uf801\ue171\uf801\ue172", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 52 run title @a subtitle {"text": "\ue173\uf801\ue174\uf801\ue175\uf801\ue176\uf801\ue177", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 54 run title @a subtitle {"text": "\ue178\uf801\ue179\uf801\ue17a\uf801\ue17b\uf801\ue17c", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 56 run title @a subtitle {"text": "\ue17d\uf801\ue17e\uf801\ue17f\uf801\ue180\uf801\ue181", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 58 run title @a subtitle {"text": "\ue182\uf801\ue183\uf801\ue184\uf801\ue185\uf801\ue186", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 60 run title @a subtitle {"text": "\ue187\uf801\ue188\uf801\ue189\uf801\ue18a\uf801\ue18b", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 62 run title @a subtitle {"text": "\ue18c\uf801\ue18d\uf801\ue18e\uf801\ue18f\uf801\ue190", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 64 run title @a subtitle {"text": "\ue191\uf801\ue192\uf801\ue193\uf801\ue194\uf801\ue195", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 66 run title @a subtitle {"text": "\ue196\uf801\ue197\uf801\ue198\uf801\ue199\uf801\ue19a", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 68 run title @a subtitle {"text": "\ue19b\uf801\ue19c\uf801\ue19d\uf801\ue19e\uf801\ue19f", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 70 run title @a subtitle {"text": "\ue1a0\uf801\ue1a1\uf801\ue1a2\uf801\ue1a3\uf801\ue1a4", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 72 run title @a subtitle {"text": "\ue1a5\uf801\ue1a6\uf801\ue1a7\uf801\ue1a8\uf801\ue1a9", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 74 run title @a subtitle {"text": "\ue1aa\uf801\ue1ab\uf801\ue1ac\uf801\ue1ad\uf801\ue1ae", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 76 run title @a subtitle {"text": "\ue1af\uf801\ue1b0\uf801\ue1b1\uf801\ue1b2\uf801\ue1b3", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 78 run title @a subtitle {"text": "\ue1b4\uf801\ue1b5\uf801\ue1b6\uf801\ue1b7\uf801\ue1b8", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 80 run title @a subtitle {"text": "\ue1b9\uf801\ue1ba\uf801\ue1bb\uf801\ue1bc\uf801\ue1bd", "font": "serie_hardcore:muerte", "color": "#ffffff"}
execute if score #t sh_muerte matches 82 run title @a subtitle {"text": "\ue1be\uf801\ue1bf\uf801\ue1c0\uf801\ue1c1\uf801\ue1c2", "font": "serie_hardcore:muerte", "color": "#dbdbdb"}
execute if score #t sh_muerte matches 84 run title @a subtitle {"text": "\ue1c3\uf801\ue1c4\uf801\ue1c5\uf801\ue1c6\uf801\ue1c7", "font": "serie_hardcore:muerte", "color": "#b6b6b6"}
execute if score #t sh_muerte matches 86 run title @a subtitle {"text": "\ue1c8\uf801\ue1c9\uf801\ue1ca\uf801\ue1cb\uf801\ue1cc", "font": "serie_hardcore:muerte", "color": "#929292"}
execute if score #t sh_muerte matches 88 run title @a subtitle {"text": "\ue1cd\uf801\ue1ce\uf801\ue1cf\uf801\ue1d0\uf801\ue1d1", "font": "serie_hardcore:muerte", "color": "#6d6d6d"}
execute if score #t sh_muerte matches 90 run title @a subtitle {"text": "\ue1d2\uf801\ue1d3\uf801\ue1d4\uf801\ue1d5\uf801\ue1d6", "font": "serie_hardcore:muerte", "color": "#494949"}
execute if score #t sh_muerte matches 92 run title @a subtitle {"text": "\ue1d7\uf801\ue1d8\uf801\ue1d9\uf801\ue1da\uf801\ue1db", "font": "serie_hardcore:muerte", "color": "#242424"}
execute if score #t sh_muerte matches 94 run title @a subtitle {"text": "\ue100\uf801\ue101\uf801\ue102\uf801\ue103\uf801\ue104", "font": "serie_hardcore:muerte", "color": "#000000"}
execute if score #t sh_muerte matches 130 run title @a reset
scoreboard players add #t sh_muerte 1
execute if score #t sh_muerte matches 131.. run scoreboard players set #t sh_muerte -1
