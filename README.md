# TSMPUnicorn (plugin propio)

Plugin simple para Paper/Purpur que hace lo que necesitas sin funciones premium:

- Cuando un jugador mata un **caballo**, hay chance configurable de dropear **Cuerno de Unicornio** (por defecto 10% + 5% por nivel de Looting).
- Comando para darte los ítems TSMP con nombre, lore y **CustomModelData** correctos (para que el resource pack los muestre).

## Comando
`/tsmpunicorn give <jugador> <horn|sword|pickaxe|axe|shovel|hoe|helmet|chestplate|leggings|boots> [cantidad]`

Ejemplos:
- `/tsmpunicorn give Thais horn 1`
- `/tsmpunicorn give Thais sword 1`

Permiso: `tsmpunicorn.give` (op por defecto)

## Config (`plugins/TSMPUnicorn/config.yml`)
```yml
drop-chance: 0.10
looting-bonus-per-level: 0.05
require-player-kill: true
```

## Instalar
1. Compila el `.jar` (GitHub Actions o Maven local).
2. Súbelo a `plugins/`.
3. Reinicia el servidor.
4. **Importante:** elimina/desactiva el drop viejo de ExecutableItems/datapack para que no salga el cuerno de cabra al 100%.

## Compilar
- GitHub Actions: sube esta carpeta como repo y ejecuta el workflow `Build TSMPUnicorn`.
- Local (Java 21 + Maven): `mvn clean package` → `target/tsmp-unicorn-1.0.0.jar`

## Nota texturas
Este plugin solo da el ítem con CMD/nombre correcto. Para ver las texturas custom necesitas el resource pack (TSMP-Java.zip / TSMP-Bedrock.mcpack + mapping de Geyser).
