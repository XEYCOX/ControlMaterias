# Control de Materias

Aplicación móvil nativa para Android desarrollada en **Kotlin** y **Jetpack Compose** que permite a estudiantes universitarios registrar sus materias del semestre, calcular su promedio general en tiempo real e identificar rápidamente qué asignaturas están aprobadas o en riesgo de reprobar (escala 0 a 100, mínimo aprobatorio 70).

## Funcionalidades principales
- **Registro con validación:** Permite agregar materias con su calificación (0 a 100), mostrando mensajes de error si faltan datos o el valor está fuera de rango.
- **Cálculo automático:** Actualiza el promedio general y el conteo de materias aprobadas y en riesgo al instante.
- **Filtros dinámicos:** Permite visualizar *Todas*, solo *Aprobadas* o solo *En riesgo*.
- **Persistencia local (Offline):** Guarda los datos en la memoria del dispositivo mediante `SharedPreferences` en formato JSON, sin requerir conexión a internet ni cuentas de usuario.
- **Eliminación individual:** Permite borrar materias de la lista en cualquier momento.

## Arquitectura del proyecto (MVVM)
El proyecto aplica el patrón arquitectónico **Model-View-ViewModel (MVVM)** para separar responsabilidades:

- `model/Materia.kt`: Define la estructura de datos de cada materia y la regla de aprobación (`calificacion >= 70.0`).
- `data/MateriasRepositorio.kt`: Gestiona el almacenamiento y la lectura local mediante `SharedPreferences` y JSON.
- `viewmodel/MateriasViewModel.kt`: Contiene la lógica de negocio, validaciones, cálculo de promedio, filtros y manejo de estado reactivo.
- `MainActivity.kt`: Capa de vista construida con Jetpack Compose y Material Design 3.

## Tecnologías utilizadas
- **Lenguaje:** Kotlin
- **Interfaz de usuario:** Jetpack Compose (Material 3)
- **Arquitectura:** MVVM (`AndroidViewModel`)
- **Almacenamiento local:** `SharedPreferences` + `org.json`
- **IDE:** Android Studio

## Manual de instalación y ejecución
1. Clonar el repositorio:
   ```bash
   git clone [https://github.com/XEYCOX/ControlMaterias.git](https://github.com/XEYCOX/ControlMaterias.git)