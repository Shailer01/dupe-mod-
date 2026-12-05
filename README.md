# Item Duper Client (GUI de prueba)

Proyecto para Minecraft 1.21.1 + NeoForge 21.1.x, Java 21.

## Qué incluye
- Abre/cierra una pantalla con F6.
- Recorre los objetos no vacíos del inventario.
- Permite elegir una cantidad de 1 a 64.
- Registra una simulación local del intento.

## Límite importante
Este es un mod exclusivamente cliente. La acción "Simular intento" NO duplica objetos, no altera el inventario y no envía paquetes al servidor. Un cliente no puede imponer cambios al inventario de un servidor: el servidor es la autoridad sobre los objetos. La pantalla sirve como base funcional para interfaz y pruebas locales.

## Compilar
1. Instala un JDK 21.
2. Abre esta carpeta con IntelliJ IDEA o desde una terminal con Gradle instalado.
3. Ejecuta `gradle build`.
4. El JAR se genera en `build/libs/`.

Para usarlo, coloca el JAR compilado en la carpeta `mods` del perfil NeoForge 1.21.1. No se instala en Aternos porque es un mod de cliente.
