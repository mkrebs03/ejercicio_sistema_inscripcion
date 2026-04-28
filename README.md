# Ejercicio 2: Sistema de Inscripcion (Avanzado)

Guia practica para trabajar Git con `feature/*`, conflicto intencional y estrategia de `hotfix/*`.

## 1) Objetivo

Desarrollar funcionalidades de inscripcion academica y aplicar una correccion urgente respetando el orden correcto de integracion.

Ramas esperadas:

- `main`
- `develop`
- 3 ramas `feature/*`
- 1 rama `hotfix/*`

## 2) Requisitos previos

- Tener este repositorio clonado.
- Tener Git instalado y configurado.
- Saber crear ramas, hacer merges y resolver conflictos.

## 3) Consigna del ejercicio

Debes completar la logica del sistema partiendo de `src/GestorAcademico.java` y `src/Main.java`.

### Que si debes hacer

- Implementar funcionalidades en ramas `feature/*`.
- Integrar las features en `develop`.
- Crear y aplicar una correccion urgente en `hotfix/*`.
- Respetar el flujo correcto de hotfix hacia `main` y `develop`.

### Que no debes hacer

- No mergear features directo a `main`.
- No crear hotfix desde `develop`.
- No usar commits genericos.

## 4) Ramas obligatorias

Minimo esperado en el historial:

- `main`
- `develop`
- `feature/alta-estudiantes`
- `feature/gestion-cursos`
- `feature/proceso-inscripcion`
- `hotfix/correccion-cupos`

Puedes usar otros nombres en `feature/*` y `hotfix/*`, pero deben ser claros y consistentes.

## 5) Flujo de trabajo (paso a paso)

1. Crear `develop` desde `main`.
2. Crear cada `feature/*` desde `develop`.
3. Desarrollar y committear en cada `feature/*`.
4. Mergear cada `feature/*` a `develop`.
5. Crear `hotfix/*` desde `main`.
6. Aplicar correccion urgente y committear en `hotfix/*`.
7. Mergear `hotfix/*` a `main` primero.
8. Mergear ese mismo `hotfix/*` a `develop` despues.

## 6) Regla critica del hotfix (obligatoria)

El hotfix **debe llegar primero a `main` y luego a `develop`**.

Si en el historial se ve que el hotfix paso primero por `develop`, la entrega no cumple la consigna.

## 7) Conflicto intencional (obligatorio)

El conflicto debe ocurrir en el metodo compartido:

- `procesarInscripcion(String estudianteId, String cursoId)`
- Archivo: `src/GestorAcademico.java`

Para cumplir este punto:

- Varias `feature/*` deben modificar las mismas lineas de ese metodo.
- Debe quedar evidencia de resolucion en el historial.

## 8) Convencion de commits (obligatoria)

Formato obligatorio:

`<tipo>(<scope>): <descripcion en imperativo>`

Tipos permitidos:

- `feat`
- `fix`
- `docs`
- `refactor`
- `test`
- `chore`

### Ejemplos validos

- `feat(inscripcion): agregar validacion de correlativas`
- `fix(inscripcion): corregir control de cupos por comision`
- `docs(readme): aclarar secuencia de hotfix`

### Ejemplos invalidos

- `update`
- `misc`
- `arreglo rapido`

## 9) Errores que invalidan la entrega

- Crear `hotfix/*` desde `develop`.
- Mergear `hotfix/*` a `develop` antes que a `main`.
- Mergear `feature/*` directo a `main`.
- No evidenciar conflicto/resolucion en `procesarInscripcion(...)`.
- Commits fuera de convencion.

## 10) Entregable

URL del fork en GitHub con historial limpio y completo.

## 11) Checklist de autoevaluacion

Antes de entregar, verifica:

- Estan todas las ramas obligatorias.
- El hotfix salio de `main`.
- El hotfix llego primero a `main` y luego a `develop`.
- Las features se integraron en `develop`.
- Hubo conflicto intencional en `src/GestorAcademico.java` y fue resuelto.
- Todos los commits cumplen el formato obligatorio.

Comandos utiles:

```bash
git log --graph --oneline --decorate --all
git branch
```
