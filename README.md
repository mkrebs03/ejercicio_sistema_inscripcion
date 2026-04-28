# Ejercicio 2 - Sistema de Inscripcion (Base del proyecto)

Este repositorio es una plantilla para practicar Git Flow con manejo de conflicto y estrategia de `hotfix/*`.

## Objetivo

Desarrollar funcionalidades de inscripcion academica mediante ramas `feature/*` y aplicar una correccion urgente con `hotfix/*`, respetando el orden correcto de integracion.

## Punto de partida

- Proyecto Java base en `src/GestorAcademico.java` y `src/Main.java`.
- El codigo inicial **no resuelve el ejercicio**; solo define el marco para que el equipo lo implemente.
- El conflicto intencional debe ocurrir en el metodo compartido de `GestorAcademico.java` con firma predefinida.

## Ramas obligatorias

- `main`
- `develop`
- 3 ramas `feature/*`
- 1 rama `hotfix/*`

Ejemplo de nombres validos para features y hotfix:

- `feature/alta-estudiantes`
- `feature/gestion-cursos`
- `feature/proceso-inscripcion`
- `hotfix/correccion-cupos`

## Flujo obligatorio

1. Crear `develop` desde `main`.
2. Crear cada `feature/*` desde `develop`.
3. Mergear cada `feature/*` a `develop`.
4. Crear `hotfix/*` desde `main`.
5. Mergear `hotfix/*` a `main` primero.
6. Luego mergear ese mismo `hotfix/*` a `develop`.

## Regla critica de evaluacion

El hotfix **no debe viajar por `develop` antes de llegar a `main`**.

Si el historial muestra que el hotfix fue integrado primero en `develop`, el ejercicio no cumple la consigna.

## Conflicto intencional (obligatorio)

Durante el desarrollo de features, varias ramas deben modificar el metodo compartido `procesarInscripcion(...)` en `GestorAcademico.java` para forzar conflicto de merge.

No se evalua evitarlo; se evalua resolverlo correctamente y mantener historial claro.

## Convencion de commits (obligatoria)

Formato:

`<tipo>(<scope>): <descripcion en imperativo>`

Tipos permitidos:

- `feat`
- `fix`
- `docs`
- `refactor`
- `test`
- `chore`

Ejemplos:

- `feat(inscripcion): agregar validacion de correlativas`
- `fix(inscripcion): corregir control de cupos en comision`
- `docs(readme): aclarar orden de merge para hotfix`

Reglas:

- Prohibido usar mensajes genericos (`update`, `misc`, `arreglo`).
- Un commit representa un unico cambio logico.
- Mantener consistencia de formato y lenguaje.

## Criterios de evaluacion del historial

- Se respetan ramas y flujo solicitados.
- Existe conflicto real en el metodo compartido y resolucion correcta.
- El hotfix sale de `main`, llega primero a `main`, y luego a `develop`.
- Commits cumplen convencion obligatoria.
- Historial claro y trazable (`git log --graph`).

## Entregable

URL del fork con historial limpio y completo.

## Comandos utiles de verificacion

```bash
git log --graph --oneline --decorate --all
git branch
```
