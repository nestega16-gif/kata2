# Kata 2 — Entrada, salida y carga de datos

**Asignatura:** Ingeniería del Software 2 (ULPGC)
**Rama evaluable:** `main` (contiene la tercera iteración)
**Vídeo explicativo (≤ 7 min):** [ENLACE AL VÍDEO PENDIENTE](https://PENDIENTE)

## 1. Objetivo de la entrega

El programa lee un conjunto de empleados en formato TSV desde un `InputStream`, convierte cada fila en una entidad `Employee` y genera:

- un **resumen**: el salario medio agrupado por departamento;
- una **copia normalizada** del dataset en TSV.

La lógica de parseo es la misma para todos los orígenes de entrada. Cada origen solo se encarga de abrir su `InputStream`.

## 2. Requisitos y dependencias

| Elemento | Versión |
|---|---|
| JDK | **25 o superior** (el `pom.xml` compila con nivel 27). `Main` usa `static void main()` sin argumentos (JEP 512), que necesita JDK 25+. |
| Maven | 3.9+ |
| JUnit | Jupiter 5.11.4 (solo `test`) |

No hay más dependencias externas.

## 3. Cómo compilar, probar y ejecutar

Todos los comandos se lanzan desde la **raíz del repositorio**. Las rutas de entrada y salida son relativas a ella.

```bash
# Compilar y ejecutar los tests
mvn clean test

# Ejecutar el programa
mvn clean compile
java -cp target/classes software.ulpgc.katas.Main
```

También se puede ejecutar `Main` desde IntelliJ IDEA, siempre que el *working directory* sea la raíz del proyecto.

La segunda entrada se descarga de Internet, así que necesita conexión. Los tests **no** dependen de la red: simulan la URL con `file://`.

## 4. Datos de entrada

| Origen | Ubicación | Adaptador |
|---|---|---|
| Fichero local | `src/main/resources/employee-in.tsv` (30 empleados, 10 departamentos) | `FileEmployeeReader` → `FileInputStream` |
| URL (repositorio de GitHub con datos TSV para la kata) | `https://raw.githubusercontent.com/nestega16-gif/dataContainer/refs/heads/main/employee.tsv` | `UrlEmployeeReader` → `URL.openStream()` |

Formato: TSV en UTF-8 con cabecera.

```
name	birthdate	gender	department	salary
Ana García López	1985-03-12	Female	Sales	32000
```

| Columna | Tipo en el dominio | Regla de parseo |
|---|---|---|
| `name` | `String` | Se copia tal cual |
| `birthdate` | `LocalDate` | ISO `yyyy-MM-dd`. Una fecha inválida invalida la fila |
| `gender` | `Gender` | `male` / `female` sin distinguir mayúsculas; cualquier otro valor da `Unknown` |
| `department` | `String` | Se copia tal cual (sí distingue mayúsculas) |
| `salary` | `long` | Entero. Un valor no numérico invalida la fila |

## 5. Flujo del programa

`Main` solo conecta las piezas; no contiene parseo.

```
Fichero local ──FileInputStream──┐
                                 ├──► TsvEmployeeReader ──► List<Employee> ──► SummaryEmployeeWriter ──► employee-sumary.txt
URL (GitHub) ──url.openStream()──┘           │                              └─► FileEmployeeWriter   ──► employee-out.tsv
                                       TsvParser (fila → Employee)
```

1. **Fichero local → resumen:** `FileEmployeeReader` → `SummaryEmployeeWriter` → `src/main/resources/employee-sumary.txt`.
2. **URL → copia TSV:** `UrlEmployeeReader` → `FileEmployeeWriter` → `src/main/resources/employee-out.tsv`.

Los dos ficheros de salida están en `.gitignore`, porque se generan al ejecutar.

## 6. Estructura y clases principales

```
src/main/java/software/ulpgc/katas/
├── Main.java                                  # Composición: conecta lectores y escritores
├── architecture/
│   ├── model/
│   │   ├── Employee.java                      # Entidad (record) que representa una fila
│   │   └── Gender.java                        # Enum Male / Female / Unknown
│   ├── domain/
│   │   └── SalarySummary.java                 # Transformación: media de salario por departamento
│   └── ports/
│       ├── EmployeeReader.java                # Puerto de entrada: List<Employee> load()
│       └── EmployeeWriter.java                # Puerto de salida: void write(List<Employee>)
└── infraestructure/adapters/
    ├── IN/
    │   ├── TsvEmployeeReader.java             # Lee cualquier InputStream TSV (cabecera, separador, UTF-8)
    │   │   └── TsvParser (clase anidada)      # Convierte una línea en Employee o lanza InvalidEmployeeException
    │   ├── FileEmployeeReader.java            # Abre un fichero y delega en TsvEmployeeReader
    │   └── UrlEmployeeReader.java             # Abre una URL y delega en TsvEmployeeReader
    ├── OUT/
    │   ├── SummaryEmployeeWriter.java         # Escribe el resumen por departamento en un fichero de texto
    │   └── FileEmployeeWriter.java            # Escribe los empleados en un fichero TSV
    ├── InvalidEmployeeException.java          # Fila mal formada (unchecked)
    └── InvalidSourceException.java            # Origen o destino inaccesible (unchecked)
```

### Decisiones de diseño

- **El formato vive en un solo adaptador.** El separador, la cabecera y el charset están solo en `TsvEmployeeReader`. `FileEmployeeReader` y `UrlEmployeeReader` solo abren el `InputStream` con *try-with-resources* y delegan en él. Para añadir un origen nuevo (memoria, socket…) basta con otra clase que abra su stream y delegue.
- **El dominio no conoce la E/S.** `Employee`, `Gender` y `SalarySummary` no importan nada de `java.io` ni de `java.net`.
- **Errores sin `null`:**
  - Una **fila inválida** se descarta (`Optional.empty()`) y se registra un aviso con `java.util.logging` que indica el número de línea y el motivo, por ejemplo `Línea 2 ignorada: salario inválido: 'abc'`. El resto del fichero se sigue procesando.
  - Un **origen o destino inaccesible** (fichero inexistente, directorio, URL caída) lanza `InvalidSourceException`. `Main` la captura y muestra el mensaje, de modo que el programa no termina con una traza opaca.
- **Entrada vacía o solo con cabecera:** devuelve una lista vacía documentada y, en consecuencia, un resumen vacío.

## 7. Ejemplo de salida

Contenido de `employee-sumary.txt` con `employee-in.tsv`:

```
Salario medio del departemento de DESIGN: 32000.00
Salario medio del departemento de ENGINEERING: 52333.33
Salario medio del departemento de SALES: 34625.00
Salario medio del departemento de SUPPORT: 25000.00
Salario medio del departemento de FINANCE: 51333.33
Salario medio del departemento de LEGAL: 45500.00
Salario medio del departemento de MANAGEMENT: 78333.33
Salario medio del departemento de HUMAN RESOURCES: 32500.00
Salario medio del departemento de LOGISTICS: 34750.00
Salario medio del departemento de MARKETING: 25333.33
```

Ejemplo de error controlado (fila con salario no numérico):

```
WARNING: Línea 2 ignorada: salario inválido: 'abc'
```

## 8. Verificación

Hay **71 tests automatizados** (JUnit 5) en `src/test/java`, organizados en casos base, casos límite y caso general. Se ejecutan con `mvn test`.

| Clase de test | Nº | Qué verifica |
|---|---|---|
| `TsvParserTest` | 14 | Línea válida; 4, 6 o tabulador final como nº de campos incorrecto; fechas inválidas (29/02 en año no bisiesto, mes 13, formato `dd/MM/yyyy`…); salarios inválidos (decimales, separador de miles, desbordamiento de `long`); género vacío o desconocido |
| `TsvEmployeeReaderTest` | 10 | Entrada desde `ByteArrayInputStream`; entrada vacía; solo cabecera; líneas en blanco; finales de línea `\r\n`; UTF-8 (`ñ`, tildes); filas inválidas descartadas sin perder el orden de las válidas; la lista devuelta no es modificable |
| `FileAndUrlEmployeeReaderTest` | 7 | Fichero correcto; fichero vacío; **ruta inexistente**; directorio en lugar de fichero; lectura por **URL** (`file://`); URL inaccesible |
| `SalarySummaryTest` | 7 | Lista vacía; un empleado; salarios 0; media no entera; departamentos que distinguen mayúsculas; salarios grandes; agrupación por departamento |
| `SummaryEmployeeWriterTest` | 6 | Fichero vacío para una lista vacía; redondeo a 2 decimales; departamento en mayúsculas; una línea por departamento; error al escribir en un directorio |
| `FileEmployeeWriterTest` | 8 | Solo cabecera; orden; `Unknown` como campo vacío; UTF-8; sobrescritura; error al escribir en un directorio; **ida y vuelta** (escribir y volver a leer da la misma lista) |
| `EmployeeTest`, `GenderTest`, `GenderOfTest` | 16 | Igualdad del record; conversión de texto a `Gender` sin distinguir mayúsculas y su ida y vuelta |
| `InputFileTest` | 3 | El dataset existe, tiene la cabecera esperada y todas sus filas tienen 5 campos |

Correspondencia con la "verificación esperada" del enunciado:

| Caso del enunciado | Test |
|---|---|
| Fichero correcto | `FileAndUrlEmployeeReaderTest.file_reader_loads_employees_from_file` |
| URL o `ByteArrayInputStream` | `url_reader_loads_employees_from_url`, `TsvEmployeeReaderTest` |
| Escritura en fichero | `FileEmployeeWriterTest`, `SummaryEmployeeWriterTest` |
| Ruta inexistente o URL inválida | `file_reader_on_missing_file_throws_InvalidSourceException`, `url_reader_on_unreachable_resource_throws_InvalidSourceException` |
| Fichero vacío | `file_reader_on_empty_file_returns_empty_list`, `empty_input_returns_empty_list` |
| Fila mal formada | `invalid_lines_are_skipped_and_valid_lines_kept_in_order`, `TsvParserTest` |

## 9. Repetición de la kata

Hay una rama por iteración. `main` contiene la versión final, que es la tercera.

| Rama | Contenido y variación respecto a la anterior |
|---|---|
| `first-iteration` | Puertos `EmployeeReader`/`EmployeeWriter` y adaptadores de fichero y URL que reciben la ruta. La transformación (salario medio global) se calcula en `Main` y se escribe por **consola**. La segunda salida es un TSV con los salarios incrementados. |
| `second-iteration` | Estructura en capas `architecture` / `infraestructure`. Separa la carga (`EmployeeLoader`, `InputStreamEmployeeLoader`) de la deserialización (`TSVEmployeeDeserializer`) y añade un escritor de resumen (`SumaryWriter`). Las transformaciones pasan a métodos de `Employee`. |
| `third-iteration` → `main` | Unifica el parseo en un único adaptador basado en `InputStream` (`TsvEmployeeReader` + `TsvParser`). Los errores de fila se informan con el número de línea, y la transformación cambia a **media por departamento** (`SalarySummary`). Los tests se reutilizan y adaptan a cada versión. |

La estructura general (cargador, entidad, transformación, escritor) se mantiene en las tres iteraciones. Las variaciones son pequeñas: cambian el destino de salida, la transformación y la forma de separar la carga del parseo.

## 10. Uso de IA

He usado Claude (Anthropic) como apoyo en dos tareas:

- **Tests:** me ayudó a escribir y a adaptar los tests a la estructura de esta iteración. Esos commits llevan la marca `Co-Authored-By: Claude` en el historial (`14f5a7b` "Tests copied from first-iteration" y `70708e0` "Tests adapted to base project").
- **Revisión:** revisó el código frente al enunciado y la rúbrica, me explicó principios de diseño (separar el formato del destino de salida) y me ayudó con Git y a redactar este README.

El código de producción (lectores, parser, escritores y `Main`) es mío.
