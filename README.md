# Concurso de Programación 2025.I

Tres ejercicios de consola en Java, con ejemplos de NetBeans y un JAR para ejecutarlos con tus propios datos.

- **Venta** · Aplica un descuento del 25 % si el importe supera S/ 150 000 y calcula el IGV del 18 % sobre el subtotal. El descuento y el IGV se redondean al céntimo más cercano, con los empates hacia arriba.
- **Notas** · Devuelve la mayor de cuatro notas enteras de 32 bits.
- **Binario** · Convierte enteros decimales a binario, incluidos el cero y los negativos con signo.

## Uso

Descarga el JAR de [GitHub Releases](https://github.com/James20i789/ConcursoProgramacion-2025.I/releases) y ejecútalo con Java 21 o posterior.

```bash
java -jar concurso-programacion.jar venta 15000000
java -jar concurso-programacion.jar notas 15 18 12 17
java -jar concurso-programacion.jar binario 25
```

Usa un punto para los decimales de `venta`. Ejecuta el JAR con `--help` para ver los argumentos.

Para compilar y probar desde el repositorio, ejecuta `ant -f build-cli.xml verify` con JDK 21 y Apache Ant. El JAR y su suma SHA-256 se generan en `dist/`.

## Hecho por

<a href="https://github.com/James20i789"><img src="https://avatars.githubusercontent.com/u/197356014?v=4" width="64" height="64" alt="Avatar de James Rios"></a>

© 2026 **James Rios** · Desarrollo del Concurso de Programación 2025.I - Laboratorio.

Programador en desarrollo · [@James20i789 en GitHub](https://github.com/James20i789) · [Instagram](https://www.instagram.com/jamechouu.rs__/) · [Facebook](https://web.facebook.com/james.alfredo.3979489/)
