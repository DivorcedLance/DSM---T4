Práctica:Compila una app de deportes
Acerca de este codelab
subjectÚltima actualización: sept 21, 2023
account_circleEscrito por Google Developers Training team
1. Antes de comenzar
¡Felicitaciones! En esta ruta de aprendizaje, aprendiste a hacer que tu app se adapte mediante la clase WindowWidthSize y el diseño canónico. Ahora es momento de poner en práctica lo que aprendiste.

En esta práctica guiada, crearás una app de Deportes para desarrollar los conceptos que aprendiste en esta ruta de aprendizaje. La app de partida es completamente funcional para un diseño para dispositivos móviles. Tu tarea es hacer que se adapte a las pantallas grandes.

El código de la solución estará disponible al final, pero intenta resolver los ejercicios antes de consultarlo. Realiza los ejercicios a un ritmo que te resulte cómodo. Se muestran las duraciones, pero no es necesario que las cumpla ya que son solo estimados. Tómate todo el tiempo que necesites para resolver cuidadosamente cada problema.

Requisitos previos
Completa los cursos de Aspectos básicos de Android en Compose con los codelabs Cómo compilar una app adaptable con navegación dinámica y Cómo compilar una app adaptable con diseño adaptable.
Requisitos
Una computadora con acceso a Internet y Android Studio instalado
Acceso a GitHub
Qué compilarás
Una app de Deportes que se adapte a una pantalla grande. La app finalizada se verá como la siguiente imagen:

1ce365f97570965e.png

2. Primeros pasos
Descarga el código de partida
En Android Studio, abre la carpeta basic-android-kotlin-compose-training-sports.

URL del código de partida:

https://github.com/google-developer-training/basic-android-kotlin-compose-training-sports/tree/starter

Nombre de la rama con código de partida: starter

3. Planifica cómo adaptar la app de Sports para pantallas grandes
A fin de adaptar la app de Deportes para pantallas grandes, primero debes establecer el tipo de diseño que mejor muestre la app en pantallas grandes.

Comienza a revisar los diseños actuales disponibles en el tamaño de pantalla compacta. Hay dos pantallas: la pantalla de lista, que corresponde al elemento componible SportsList, y la pantalla de detalles, que corresponde al elemento componible SportsDetail.




Revisa el diseño canónico para determinar cuál se ajusta mejor al caso de uso de la app de Deportes.
Dibuja un posible diseño de pantalla expandida. Usa un software de diseño visual simple o una hoja de papel para visualizar cómo las pantallas encajan en el diseño expandido.
bb59e5ec7da56f7a.png

4. Crea la pantalla expandida en el código
Ahora que tienes una vista clara del aspecto del diseño expandido, traduzcamos eso al código.

Crea un elemento componible para la pantalla expandida que muestra la lista y la pantalla de detalles. Puedes asignarle el nombre SportsListAndDetails y colocarlo en el archivo SportsScreens.kt.
Crea una vista previa de componibilidad para simplificar la verificación de la IU del elemento de componibilidad SportsListAndDetails.
678504d0ec535896.png

Asegúrate de que el comportamiento del botón Atrás sea apropiado para la pantalla expandida. Cuando el usuario presione el botón Atrás, querrás que salga de la app cuando aparezca la pantalla principal. Puedes cambiar este comportamiento si pasas la lambda apropiada al elemento SportsDetails de componibilidad. Sugerencia: Puedes tener acceso a la Activity de la app desde (LocalContext.current as Activity).

5. Cómo hacer que la app cambie a un diseño diferente según el tamaño de la ventana
Para agregar el elemento de pantalla expandida de componibilidad a la app, completa las siguientes tareas:

Agrega androidx.compose.material3:material3-window-size-class al build.gradle.kts de la app.
Calcula windowSizeClass en MainActivity y pasa widthSizeClass al elemento componible SportsApp.
Crea un directorio nuevo llamado utils y un nombre de archivo nuevo WindowStateUtils.kt.
Agrega una clase enum en WindowStateUtils para denotar dos contentType diferentes. Puedes nombrarlos tipos ListOnly y ListAndDetail.
En el elemento SportsApp de componibilidad, determina contentType en función de widthSizeClass.
Muestra el elemento SportsListAndDetails componible cuando contentType es ListAndDetail y conserva el comportamiento anterior cuando el contentType es ListOnly.
Para el elemento SportsAppBar de componibilidad, cambia el comportamiento para que no aparezca el botón Atrás y la barra de la app muestre Deportes cuando se expanda la pantalla en la página de la lista.
Verifica la IU y las capacidades de navegación para pantallas compactas y expandidas con el emulador que puede cambiar de tamaño.

