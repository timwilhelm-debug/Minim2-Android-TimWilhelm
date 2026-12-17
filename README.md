# EETAC Escape - Android - Mínim 2

- Nom: Tim Wilhelm
- Grup: G1
- Exercici: EJ2 - Enviament de consultes

## Origen del projecte

Aquest repositori parteix de l'app Android del projecte EETAC Escape del grup G1. Tot el codi és el del grup, excepte la meva aportació de l'EJ2, que es detalla a l'apartat "Fitxers".

## Objectiu

Afegir a l'app una pantalla nova amb un formulari per enviar una consulta sobre l'aplicació al backend, amb una petició POST real feta amb Retrofit.

## Funcionalitat implementada

- Botó "Consulta" a la pantalla principal (`HomeActivity`).
- Pantalla nova `QuestionActivity` amb un formulari de quatre camps: data, títol, missatge i remitent.
- Botó "Enviar consulta", que envia les dades a `POST /question`.
- Missatge a la pantalla amb el resultat: èxit (HTTP 201 i un Toast) o error (codi HTTP o error de connexió).
- Botó "Tornar" per tornar a la pantalla anterior.

## Fitxers

Creats:
- `app/src/main/java/edu/estudiantat/upc/EETACEscape/Question.java`: model amb `date`, `title`, `message` i `sender`.
- `app/src/main/java/edu/estudiantat/upc/EETACEscape/QuestionActivity.java`: formulari i enviament.
- `app/src/main/res/layout/activity_question.xml`: disseny del formulari amb els estils de l'app.

Modificats:
- `ApiService.java`: nova petició `@POST("question")`.
- `AndroidManifest.xml`: declaració de `QuestionActivity`.
- `activity_home.xml`: botó "Consulta".
- `HomeActivity.java`: el botó "Consulta" obre `QuestionActivity` amb un `Intent`.

## Funcionament

1. A `HomeActivity`, el botó "Consulta" obre `QuestionActivity`.
2. En prémer "Enviar consulta", es llegeixen els quatre camps i es crea un objecte `Question`.
3. Retrofit envia l'objecte amb `@POST("question")` i `@Body`. Gson el converteix a JSON.
4. La petició s'envia de manera asíncrona amb `enqueue` i un `Callback`:
   - `onResponse`: si la resposta és correcta, mostra "Consulta enviada correctament (HTTP 201)" i un Toast. Si no, mostra el codi d'error.
   - `onFailure`: mostra l'error de connexió.
5. El botó "Tornar" tanca la pantalla amb `finish()`.

Des de l'emulador, el backend és a `http://10.0.2.2:8080/dsaApp/`.

## Proves realitzades

- Consulta amb tots els camps des de l'emulador: la consulta arriba al backend i es mostra a la seva consola (HTTP 201).
- Consulta amb el missatge buit: l'app mostra "Error en enviar la consulta (HTTP 400)".
- El botó "Tornar" torna a la pantalla principal.

## Pendent

- La persistència no és necessària: segons l'enunciat, la ruta ha de ser dummy i no es demana cap implementació en base de dades.
- L'app no valida els camps abans d'enviar. La validació del missatge la fa el backend (HTTP 400).

## Evidències

Les evidències s'entreguen en un fitxer ZIP separat. Inclouen:

- Pantalla principal amb el botó "Consulta".
- Formulari enviat correctament (HTTP 201 i Toast).
- Error amb el missatge buit (HTTP 400).
- Consola del backend amb la consulta rebuda.
