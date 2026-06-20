# Analizador de Datos Cuantitativos en Java

Aplicación de consola desarrollada en Java para registrar datos numéricos, calcular estadística descriptiva y consultar conceptos básicos de recolección y análisis de datos cuantitativos.

El proyecto integra contenido de metodología de investigación con programación en Java. Su propósito es mostrar cómo una lectura académica sobre recolección y análisis de datos puede transformarse en una herramienta funcional de consola.

---

## Objetivo del proyecto

Crear una aplicación que permita capturar datos cuantitativos y obtener medidas estadísticas básicas para apoyar el análisis inicial de una muestra.

El programa también incluye apartados de consulta sobre instrumentos de medición, requisitos de calidad y tipos de análisis cuantitativo.

---

## Tecnologías utilizadas

- Java
- JDK
- Programación orientada a objetos
- Consola / Terminal
- Visual Studio Code

---

## Estructura del repositorio

```text
analizador-datos-cuantitativos-java/
├── src/
│   └── AnalizadorDatosCuantitativos.java
├── README.md
└── .gitignore
```

---

## Archivo principal

```text
src/AnalizadorDatosCuantitativos.java
```

Este archivo contiene la aplicación completa.  
El programa está organizado con métodos para separar el registro de datos, los cálculos estadísticos, las consultas teóricas y la exportación del resumen.

---

## Funciones principales

### Registro de datos numéricos

Permite ingresar valores uno por uno desde la consola.

El usuario puede escribir:

```text
FIN
```

para terminar el registro.

---

### Estadística descriptiva

El sistema calcula:

- Cantidad de datos
- Media
- Mediana
- Moda
- Valor mínimo
- Valor máximo
- Rango
- Varianza muestral
- Desviación estándar muestral
- Distribución de frecuencias

---

### Puntuaciones z

Calcula la puntuación z de cada dato registrado mediante la fórmula:

```text
z = (x - media) / desviación estándar
```

Esto permite observar qué tan alejado se encuentra cada valor respecto al promedio de la muestra.

---

### Consulta de fases de recolección de datos

Incluye una síntesis de las fases para construir y aplicar instrumentos de medición:

- Redefinir variables y participantes
- Revisar literatura
- Identificar indicadores
- Tomar decisiones sobre el instrumento
- Construir el instrumento
- Aplicar prueba piloto
- Elaborar versión final
- Entrenar al personal
- Obtener autorizaciones
- Administrar el instrumento

---

### Consulta de requisitos de un instrumento

Presenta los tres requisitos principales de un instrumento de medición:

- Confiabilidad
- Validez
- Objetividad

---

### Consulta de tipos de análisis cuantitativo

Incluye una explicación breve de:

- Estadística descriptiva
- Estadística inferencial
- Análisis paramétrico
- Análisis no paramétrico
- Análisis multivariado

---

### Exportación de resumen

La opción de exportación genera un archivo llamado:

```text
resumen_analisis_cuantitativo.txt
```

El archivo incluye los datos registrados, las medidas estadísticas y las puntuaciones z.

---

## Menú principal

Al ejecutar el programa se muestra el siguiente menú:

```text
=================================================
       ANALIZADOR DE DATOS CUANTITATIVOS
=================================================
1. Registrar datos numéricos
2. Ver estadística descriptiva
3. Calcular puntuaciones z
4. Consultar fases de recolección de datos
5. Consultar requisitos de un instrumento
6. Consultar tipos de análisis cuantitativo
7. Exportar resumen
0. Salir
=================================================
```

---

## Ejecución en Visual Studio Code

Abre la carpeta del proyecto en VSCode.

Desde la terminal integrada, entra a la carpeta `src`:

```bash
cd src
```

Compila el archivo principal:

```bash
javac AnalizadorDatosCuantitativos.java
```

Ejecuta el programa:

```bash
java AnalizadorDatosCuantitativos
```

---

## Ejecución desde terminal

Desde la raíz del proyecto:

```bash
cd src
javac AnalizadorDatosCuantitativos.java
java AnalizadorDatosCuantitativos
```

---

## Ejemplo de uso

Datos ingresados:

```text
8
9
10
10
7
6
FIN
```

Resultado esperado:

```text
Cantidad de datos: 6
Media: 8.3333
Mediana: 8.5000
Moda: [10.0] (frecuencia: 2)
Mínimo: 6.0000
Máximo: 10.0000
Rango: 4.0000
```

---

## Enfoque académico

Este proyecto toma como base conceptos de recolección y análisis de datos cuantitativos.

La parte teórica se transforma en una aplicación práctica que permite capturar datos, analizarlos y generar un resumen desde consola.

---

## Autora

**Sofía Pacheco**  
GitHub: [SofiPv](https://github.com/SofiPv)

---

## Licencia

Este proyecto se distribuye bajo licencia MIT.
