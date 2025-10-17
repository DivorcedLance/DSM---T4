Compila una app adaptable con navegación dinámica
Acerca de este codelab
subjectÚltima actualización: may 31, 2024
account_circleEscrito por Google Developers Training team
1. Introducción
Una de las grandes ventajas de desarrollar tu app en la plataforma de Android es la gran oportunidad de llegar a los usuarios en diferentes tipos de factores de forma, como wearables, plegables, tablets, computadoras y hasta TVs. Cuando se utiliza una app, es posible que los usuarios deseen utilizar la misma aplicación en dispositivos con pantallas grandes para aprovechar el aumento de espacio. Cada vez más, los usuarios de Android utilizan sus apps en varios dispositivos de diferentes tamaños de pantalla y esperan que los usuarios tengan una experiencia de alta calidad en todos los dispositivos.

Hasta ahora, aprendiste a crear apps principalmente para dispositivos móviles. En este codelab, aprenderás a transformarlas para que se adapten a otros tamaños de pantalla. Usarás patrones de diseño de navegación adaptables y atractivos tanto para dispositivos móviles como para pantallas grandes, como plegables, tablets y computadoras.

Requisitos previos
Conocimientos de programación de Kotlin, incluidas clases, funciones y condicionales
Conocimiento de clases ViewModel
Conocimientos sobre la creación de funciones Composable
Experiencia en la compilación de diseños con Jetpack Compose
Experiencia en la ejecución de apps en un dispositivo o emulador
Qué aprenderás
Cómo crear la navegación entre pantallas sin el gráfico de navegación para apps simples
Cómo crear un diseño de navegación adaptable con Jetpack Compose
Cómo crear un controlador de retroceso personalizado
Qué compilarás
Implementarás la navegación dinámica en la app de Reply existente para que su diseño se adapte a todos los tamaños de pantalla.
El producto final se verá como la siguiente imagen:

56cfa13ef31d0b59.png

​
Requisitos
Una computadora con acceso a Internet, un navegador web y Android Studio
Acceso a GitHub

2. Descripción general de la app
Introducción a la app de Reply
La app de Reply es multipantalla, similar a un cliente de correo electrónico.

a1af0f9193718abf.png

Contiene 4 categorías diferentes que se muestran en distintas pestañas: Recibidos, Enviados, Borradores y Spam.

Descarga el código de partida
En Android Studio, abre la carpeta basic-android-kotlin-compose-training-reply-app.

URL del código de partida:

https://github.com/google-developer-training/basic-android-kotlin-compose-training-reply-app

Nombre de la rama con código de partida: starter

3. Explicación del código de partida
Directorios importantes en la app de Reply
El directorio del archivo de la app de Reply muestra dos subdirectorios expandidos: 

La capa de IU y datos del proyecto de la app de Reply se divide en directorios diferentes. ReplyViewModel, ReplyUiState y otros elementos de componibilidad se encuentran en el directorio ui. Las clases data y enum que definen la capa de datos y las clases de proveedores de datos se encuentran en el directorio data.

Inicialización de datos en la app de Reply
La app de Reply se inicializa con datos a través del método initializeUIState() en el ReplyViewModel, que se ejecuta en la función init.

ReplyViewModel.kt


...
    init {
        initializeUIState()
    }
 

    private fun initializeUIState() {
        var mailboxes: Map<MailboxType, List<Email>> =
            LocalEmailsDataProvider.allEmails.groupBy { it.mailbox }
        _uiState.value = ReplyUiState(
            mailboxes = mailboxes,
            currentSelectedEmail = mailboxes[MailboxType.Inbox]?.get(0)
                ?: LocalEmailsDataProvider.defaultEmail
        )
    }
...
El elemento componible de nivel de pantalla
Al igual que con otras apps, la app de Reply usa el elemento de componibilidad ReplyApp como el principal donde se declaran viewModel y uiState. También se pasan varias funciones viewModel() como argumentos lambda para el elemento de componibilidad ReplyHomeScreen.

ReplyApp.kt


...
@Composable
fun ReplyApp(modifier: Modifier = Modifier) {
    val viewModel: ReplyViewModel = viewModel()
    val replyUiState = viewModel.uiState.collectAsState().value

    ReplyHomeScreen(
        replyUiState = replyUiState,
        onTabPressed = { mailboxType: MailboxType ->
            viewModel.updateCurrentMailbox(mailboxType = mailboxType)
            viewModel.resetHomeScreenStates()
        },
        onEmailCardPressed = { email: Email ->
            viewModel.updateDetailsScreenStates(
                email = email
            )
        },
        onDetailScreenBackPressed = {
            viewModel.resetHomeScreenStates()
        },
        modifier = modifier
    )
}
Otros elementos de componibilidad
ReplyHomeScreen.kt: contiene los elementos de componibilidad de la pantalla principal, incluidos los elementos de navegación.
ReplyHomeContent.kt: contiene elementos de componibilidad que definen elementos más detallados de la pantalla principal.
ReplyDetailsScreen.kt: contiene elementos de componibilidad de pantalla y elementos más pequeños para la pantalla de detalles.
No dudes en revisar cada archivo en detalle para comprender mejor los elementos componibles antes de continuar con la siguiente sección del codelab.

4. Cómo cambiar de pantalla sin un gráfico de navegación
En la ruta anterior, aprendiste a usar una clase NavHostController para navegar de una pantalla a otra. Con Compose, también puedes cambiar pantallas con declaraciones condicionales simples si usas los estados mutables del tiempo de ejecución. Esto es especialmente útil en aplicaciones pequeñas como la app de Reply, en la que solo quieres alternar entre dos pantallas.

Cómo cambiar de pantalla con cambios de estado
En Compose, las pantallas se recomponen cuando se produce un cambio de estado. Puedes cambiar las pantallas mediante condicionales simples para responder a los cambios de estado.

Usarás condicionales a fin de mostrar el contenido de la pantalla principal cuando el usuario esté en ella y la de detalles cuando el usuario no lo esté.

Modifica la app de Reply a los efectos de permitir cambios de pantalla cuando cambie el estado. Para ello, completa los siguientes pasos:

Abre el código de partida en Android Studio.
En el elemento de componibilidad ReplyHomeScreen en ReplyHomeScreen.kt, une el elemento ReplyAppContent con una sentencia if para cuando la propiedad isShowingHomepage del objeto replyUiState sea true.
ReplyHomeScreen.kt


@Composable
fun ReplyHomeScreen(
    replyUiState: ReplyUiState,
    onTabPressed: (MailboxType) -> Unit,
    onEmailCardPressed: (Int) -> Unit,
    onDetailScreenBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {

...
    if (replyUiState.isShowingHomepage) {
        ReplyAppContent(
            replyUiState = replyUiState,
            onTabPressed = onTabPressed,
            onEmailCardPressed = onEmailCardPressed,
            navigationItemContentList = navigationItemContentList,
            modifier = modifier

        )
    }
}
Ahora debes tener en cuenta la situación cuando el usuario no esté en la pantalla principal mostrando la pantalla de detalles.

Agrega una rama else con el elemento de componibilidad ReplyDetailsScreen en su cuerpo. Agrega replyUIState, onDetailScreenBackPressed y modifier como argumentos para el elemento de componibilidad ReplyDetailsScreen.
ReplyHomeScreen.kt


@Composable
fun ReplyHomeScreen(
    replyUiState: ReplyUiState,
    onTabPressed: (MailboxType) -> Unit,
    onEmailCardPressed: (Int) -> Unit,
    onDetailScreenBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {

...

    if (replyUiState.isShowingHomepage) {
        ReplyAppContent(
            replyUiState = replyUiState,
            onTabPressed = onTabPressed,
            onEmailCardPressed = onEmailCardPressed,
            navigationItemContentList = navigationItemContentList,
            modifier = modifier

        )
    } else {
        ReplyDetailsScreen(
            replyUiState = replyUiState,
            onBackPressed = onDetailScreenBackPressed,
            modifier = modifier
        )
    }
}
El objeto replyUiState es un objeto de estado. Por lo tanto, cuando hay un cambio en la propiedad isShowingHomepage del objeto replyUiState, el elemento de componibilidad ReplyHomeScreen se vuelve a componer y la sentencia if/else se vuelve a evaluar en el tiempo de ejecución. Este enfoque admite la navegación entre diferentes pantallas sin el uso de una clase NavHostController.

8443a3ef1a239f6e.gif

Cómo crear un controlador de retroceso personalizado
Una ventaja de usar el elemento de componibilidad NavHost para cambiar de pantalla es que las instrucciones de las pantallas anteriores se guardan en la pila de actividades. Estas pantallas guardadas permiten que el botón Atrás del sistema navegue fácilmente a la pantalla anterior cuando se lo invoca. Dado que la app de Reply no usa un NavHost, debes agregar el código para controlar el botón Atrás de forma manual. Lo harás a continuación.

Completa los siguientes pasos a fin de crear un controlador de retroceso personalizado en la app de Reply:

En la primera línea del elemento componible ReplyDetailsScreen, agrega un elemento componible BackHandler.
Llama a la función onBackPressed() en el cuerpo del elemento componible BackHandler.
ReplyDetailsScreen.kt


...
import androidx.activity.compose.BackHandler
...
@Composable
fun ReplyDetailsScreen(
    replyUiState: ReplyUiState,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler {
        onBackPressed()
    }
... 

5. Ejecutar la app en dispositivos con pantallas grandes
Cómo verificar tu app con el emulador de tamaño variable
A fin de crear apps usables, los desarrolladores deben comprender la experiencia de sus usuarios en varios factores de forma. Por lo tanto, debes probar apps en varios de esos factores desde el comienzo del proceso de desarrollo.

Para lograr este objetivo, puedes usar muchos emuladores de diferentes tamaños de pantalla. Sin embargo, hacerlo puede resultar engorroso, en especial cuando compilas contenido para diferentes tamaños de pantalla a la vez. Es posible que también debas probar cómo una app en ejecución responde a los cambios de tamaño de la pantalla, como los cambios de orientación, los de tamaño de ventana en computadoras de escritorio y los de estado de plegado en dispositivos plegables.

Android Studio te permite probar estas situaciones con la introducción del emulador de tamaño variable.

Completa los siguientes pasos para configurar el emulador de tamaño variable:

En Android Studio, selecciona Tools > Device Manager.
El menú Tools muestra una lista de opciones. El Administrador de dispositivos aparece seleccionado a mitad de la lista.

En el Administrador de dispositivos, haz clic en el ícono + para crear un dispositivo virtual.
La barra de herramientas del Administrador de dispositivos muestra dos opciones de menú, incluida la opción para crear un dispositivo virtual. 

Selecciona la categoría Phone y el dispositivo Resizable (Experimental).
Haz clic en Siguiente.
La ventana del Administrador de dispositivos muestra un mensaje para elegir una definición de dispositivo. Aparecerá una lista de opciones con un campo de búsqueda encima. La categoría 

Selecciona API Level 34 o una versión posterior.
Haz clic en Siguiente.
La ventana Virtual Device Configuration muestra un mensaje para seleccionar una imagen del sistema. Está seleccionado el nivel de API 34

Asigna un nombre al nuevo dispositivo virtual de Android.
Haz clic en Finish.
Se muestra la pantalla Virtual Configuration en Android Virtual Device (AVD). La pantalla de configuración incluye un campo de texto para ingresar el nombre del AVD. Debajo del campo de nombre, verás una lista de opciones de dispositivo, como la definición del dispositivo (Resizable Experimental), la imagen del sistema (Tiramisu) y la orientación (la orientación vertical está seleccionada de forma predeterminada). Lectura de botones 

Ejecuta la app en un emulador de pantalla grande
Ahora que tienes la configuración del emulador de tamaño variable, veamos cómo se ve la app en una pantalla grande.

Ejecuta la app en el emulador de tamaño variable.
Selecciona Tablet en el modo de visualización.
bfacf9c20a30b06b.png

Inspecciona la app en el modo tablet en modo horizontal.
bb0fa5e954f6ca4b.png

Observa que la pantalla de la tablet se alarga horizontalmente. Si bien esta orientación funciona, es posible que no sea el mejor uso del espacio en pantallas grandes. Analicemos eso a continuación.

Cómo diseñar para pantallas grandes
Lo primero que piensas cuando miras esta app en una tablet es que no está bien diseñada y no resulta atractiva. Tienes toda la razón: este diseño no está creado para pantallas grandes.

Cuando diseñes para pantallas grandes, como tablets y plegables, debes tener en cuenta la ergonomía y la proximidad de los dedos de los usuarios a la pantalla. Con los dispositivos móviles, los dedos de los usuarios pueden llegar con facilidad a la mayor parte de la pantalla. La ubicación de los elementos interactivos, como los botones y los elementos de navegación, no es tan importante. Sin embargo, en el caso de pantallas grandes, tener elementos interactivos esenciales en el medio de ellas puede dificultar su alcance.

Como puedes ver en la app de Reply, diseñar para pantallas grandes no consiste solo en estirar ni ampliar elementos de la IU de modo que se ajusten a la pantalla. Es una oportunidad de usar el mayor espacio a fin de crear una experiencia diferente para sus usuarios. Por ejemplo, puedes agregar otro diseño en la misma pantalla, y así evitar la necesidad de navegar a otra, o realizar varias tareas a la vez.

f50e77a4ffd923a.png

Este diseño puede aumentar la productividad de los usuarios y fomenta una mayor participación. Pero antes de implementar este diseño, debes aprender a crear diferentes diseños para distintos tamaños de pantalla.

Nota: El modo Retrato es la orientación principal para teléfonos, pero el modo horizontal es la principal para tablets. Cuando diseñas contenido adaptable, el tamaño relevante de la pantalla se ve afectado por el tamaño actual de la ventana y la orientación del dispositivo, no solo por el tamaño de este último.

6. Cómo hacer que tu diseño se adapte a diferentes tamaños de pantalla
¿Qué son los puntos de interrupción?
Es posible que te preguntes cómo mostrar diferentes diseños para la misma app. La respuesta corta es usando condicionales en diferentes estados, como lo hiciste al comienzo de este codelab.

Para crear una app adaptable, necesitas que el diseño cambie en función del tamaño de la pantalla. El punto de medición en el que cambia un diseño se conoce como punto de interrupción. Material Design creó un rango de puntos de interrupción bien definidos que abarca la mayoría de las pantallas de Android.

Una tabla muestra el rango de puntos de interrupción (en dp) para diferentes tipos de dispositivos y configuraciones. El rango de 0 a 599 dp se usa para teléfonos celulares en modo Retrato, teléfonos con orientación horizontal, tamaño de ventana compacto, 4 columnas y 8 márgenes mínimos. El rango de 600 a 839 dp se usa para tablets pequeñas y plegables en modo Retrato u horizontal, clase de tamaño de ventana mediana, 12 columnas y 12 márgenes mínimos. El tamaño de 840 dp o más se usa para tablets grandes en modo Retrato u horizontal, la clase de tamaño de ventana expandida, 12 columnas y 32 márgenes mínimos. Las notas de la tabla indican que los márgenes y canales son flexibles y no necesitan ser del mismo tamaño, y que los teléfonos en orientación horizontal se consideran una excepción que se ajustan al rango de puntos interrupción de 0 a 599 dp.

Esta tabla de rangos de puntos de interrupción muestra, por ejemplo, que si tu app se está ejecutando en un dispositivo con un tamaño de pantalla inferior a 600 dp, debes mostrar el diseño para dispositivos móviles.

Nota: El concepto de puntos de interrupción en diseños adaptables difiere del término de puntos de interrupción en la depuración.

Cómo usar clases de tamaño de ventana
La API de WindowSizeClass que se introdujo para Compose facilita la implementación de los puntos de interrupción de Material Design.

Las clases de tamaño de ventana presentan tres categorías de tamaños: compacto, mediano y expandido, tanto para el ancho como para la altura.

El diagrama representa las clases de tamaño de ventana basadas en el ancho. El diagrama representa las clases de tamaño de ventana basadas en la altura.

Completa los siguientes pasos a fin de implementar la API de WindowSizeClass en la app de Reply:

Agrega la dependencia material3-window-size-class al archivo build.gradle.kts del módulo.
build.gradle.kts


...
dependencies {
...
    implementation("androidx.compose.material3:material3-window-size-class")
...
Haz clic en Sync Now para sincronizar Gradle después de agregar la dependencia.
b4c912a45fa8b7f4.png

Con el archivo build.gradle.kts actualizado, ahora puedes crear una variable que almacene el tamaño de la ventana de la app en cualquier momento.

En la función onCreate() del archivo MainActivity.kt, asigna el método calculateWindowSizeClass() con el contexto this pasado en el parámetro a una variable llamada windowSize.
Importa el paquete calculateWindowSizeClass adecuado.
MainActivity.kt


...
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass

...

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    setContent {
        ReplyTheme {
            val layoutDirection = LocalLayoutDirection.current
            Surface (
               // ...
            ) {
                val windowSize = calculateWindowSizeClass(this)
                ReplyApp()
...  
Observa el subrayado rojo de la sintaxis calculateWindowSizeClass, que muestra la bombilla roja. Haz clic en la bombilla roja a la izquierda de la variable windowSize y selecciona Opt in for 'ExperimentalMaterial3WindowSizeClassApi' on 'onCreate' para crear una anotación sobre el método onCreate().
Nota: Este mensaje de error aparece porque la API de material3-window-size-class se encuentra en una versión alfa que requiere esta anotación.

f8029f61dfad0306.png

Puedes usar la variable WindowWidthSizeClass en MainActivity.kt para determinar qué diseño se mostrará en varios elementos componibles. Preparemos el elemento ReplyApp para recibir este valor.

En el archivo ReplyApp.kt, modifica el elemento de componibilidad ReplyApp de modo que acepte WindowWidthSizeClass como parámetro y, luego, importa el paquete correspondiente.
ReplyApp.kt

...
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
...

@Composable
fun ReplyApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
...  
Pasa la variable windowSize al componente ReplyApp en el método onCreate() del archivo MainActivity.kt.
MainActivity.kt


...
        setContent {
            ReplyTheme {
                Surface {
                    val windowSize = calculateWindowSizeClass(this)
                    ReplyApp(
                        windowSize = windowSize.widthSizeClass
                    )
...  
También debes actualizar la vista previa de la app para el parámetro windowSize.

Pasa WindowWidthSizeClass.Compact como parámetro windowSize al elemento de componibilidad ReplyApp para el componente de vista previa y, luego, importa el paquete correspondiente.
MainActivity.kt


...
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
...

@Preview(showBackground = true)
@Composable
fun ReplyAppCompactPreview() {
    ReplyTheme {
        Surface {
            ReplyApp(
                windowSize = WindowWidthSizeClass.Compact,
            )
        }
    }
}
A fin de cambiar los diseños de la app según el tamaño de la pantalla, agrega una sentencia when en el elemento de componibilidad ReplyApp en función del valor WindowWidthSizeClass.
ReplyApp.kt


...

@Composable
fun ReplyApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    val viewModel: ReplyViewModel = viewModel()
    val replyUiState = viewModel.uiState.collectAsState().value
    
    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
        }
        WindowWidthSizeClass.Medium -> {
        }
        WindowWidthSizeClass.Expanded -> {
        }
        else -> {
        }
    }
...  
En este punto, estableciste una base para usar valores WindowSizeClass a los efectos de cambiar los diseños en tu app. El siguiente paso es determinar cómo quieres que se vea tu app en diferentes tamaños de pantalla.

7. Cómo implementar el diseño de navegación adaptable
Cómo implementar la navegación de IU adaptable
Actualmente, se usa la navegación inferior para todos los tamaños de pantalla.

f39984211e4dd665.png

Como se mencionó con anterioridad, este elemento de navegación no es ideal, ya que los usuarios pueden tener dificultades a la hora de acceder a estos elementos esenciales de navegación en pantallas más grandes. Afortunadamente, existen patrones recomendados para diferentes elementos de este tipo en varias clases de tamaño de ventana de navegación para IU responsivas. En la app de Reply, puedes implementar los siguientes elementos:

En una tabla, se enumeran las clases de tamaño de ventana y los elementos que se muestran. El ancho compacto muestra una barra de navegación inferior. El ancho mediano muestra un riel de navegación. El ancho expandido muestra un panel lateral de navegación persistente y vanguardista.

El riel de navegación es otro componente de navegación de Material Design que permite acceder a opciones de navegación compactas para destinos principales desde un lado de la app.

1c73d20ace67811c.png

Del mismo modo, Material Design crea un panel lateral de navegación persistente/permanente como otra opción a los efectos de proporcionar acceso ergonómico a pantallas más grandes.

6795fb31e6d4a564.png

Cómo implementar un panel lateral de navegación
Si quieres crear un panel lateral de navegación para pantallas expandidas, puedes usar el parámetro navigationType. Para hacerlo, completa los siguientes pasos:

A fin de representar diferentes tipos de elementos de navegación, crea un archivo WindowStateUtils.kt en un paquete nuevo utils, que se encuentra en el directorio ui.
Agrega una clase Enum para representar diferentes tipos de elementos de navegación.
WindowStateUtils.kt


package com.example.reply.ui.utils

enum class ReplyNavigationType {
    BOTTOM_NAVIGATION, NAVIGATION_RAIL, PERMANENT_NAVIGATION_DRAWER
}
 
A fin de implementar con éxito el panel lateral de navegación, debes determinar el tipo de navegación según el tamaño de la ventana de la app.

En el elemento de componibilidad ReplyApp, crea una variable navigationType y asígnale el valor ReplyNavigationType adecuado en función del tamaño de la pantalla en la sentencia when.
ReplyApp.kt


...
import com.example.reply.ui.utils.ReplyNavigationType
...
    val navigationType: ReplyNavigationType
    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            navigationType = ReplyNavigationType.BOTTOM_NAVIGATION
        }
        WindowWidthSizeClass.Medium -> {
            navigationType = ReplyNavigationType.NAVIGATION_RAIL
        }
        WindowWidthSizeClass.Expanded -> {
            navigationType = ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER
        }
        else -> {
            navigationType = ReplyNavigationType.BOTTOM_NAVIGATION
        }
    }
...
 
Puedes usar el valor navigationType en el elemento de componibilidad ReplyHomeScreen. Puedes prepararte si lo conviertes en un parámetro para el elemento de componibilidad.

En el elemento ReplyHomeScreen, agrega navigationType como parámetro.
ReplyHomeScreen.kt


...
@Composable
fun ReplyHomeScreen(
    navigationType: ReplyNavigationType,
    replyUiState: ReplyUiState,
    onTabPressed: (MailboxType) -> Unit,
    onEmailCardPressed: (Email) -> Unit,
    onDetailScreenBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) 

...
 
Pasa el navigationType al elemento de componibilidad ReplyHomeScreen.
ReplyApp.kt


...
    ReplyHomeScreen(
        navigationType = navigationType,
        replyUiState = replyUiState,
        onTabPressed = { mailboxType: MailboxType ->
            viewModel.updateCurrentMailbox(mailboxType = mailboxType)
            viewModel.resetHomeScreenStates()
        },
        onEmailCardPressed = { email: Email ->
            viewModel.updateDetailsScreenStates(
                email = email
            )
        },
        onDetailScreenBackPressed = {
            viewModel.resetHomeScreenStates()
        },
        modifier = modifier
    )
...
 
A continuación, puedes crear una rama que exhiba el contenido de la app con un panel lateral de navegación cuando el usuario abra la app en una pantalla expandida y muestre la pantalla principal.

En el cuerpo del elemento de componibilidad ReplyHomeScreen, agrega una sentencia if para la condición navigationType == ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER && replyUiState.isShowingHomepage.
ReplyHomeScreen.kt


import androidx.compose.material3.PermanentNavigationDrawer
...
@Composable
fun ReplyHomeScreen(
    navigationType: ReplyNavigationType,
    replyUiState: ReplyUiState,
    onTabPressed: (MailboxType) -> Unit,
    onEmailCardPressed: (Email) -> Unit,
    onDetailScreenBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {
...
    if (navigationType == ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER
        && replyUiState.isShowingHomepage
    ) {
    }

    if (replyUiState.isShowingHomepage) {
        ReplyAppContent(
            replyUiState = replyUiState,
...
Para crear el panel lateral permanente, crea el elemento PermanentNavigationDrawer componible en el cuerpo de la sentencia if y agrega el elemento NavigationDrawerContent componible como entrada para el parámetro drawerContent.
Agrega el elemento de componibilidad ReplyAppContent como argumento lambda final de PermanentNavigationDrawer.
ReplyHomeScreen.kt


...
    if (navigationType == ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER
        && replyUiState.isShowingHomepage
    ) {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet(Modifier.width(dimensionResource(R.dimen.drawer_width))) {
                    NavigationDrawerContent(
                        selectedDestination = replyUiState.currentMailbox,
                        onTabPressed = onTabPressed,
                        navigationItemContentList = navigationItemContentList,
                        modifier = Modifier
                            .wrapContentWidth()
                            .fillMaxHeight()
                            .background(MaterialTheme.colorScheme.inverseOnSurface)
                            .padding(dimensionResource(R.dimen.drawer_padding_content))
                    )
                }
            }
        ) {
            ReplyAppContent(
                replyUiState = replyUiState,
                onTabPressed = onTabPressed,
                onEmailCardPressed = onEmailCardPressed,
                navigationItemContentList = navigationItemContentList,
                modifier = modifier
            )
        }
    }

...
Agrega una rama else que use el cuerpo del elemento de componibilidad anterior a fin de mantener la ramificación previa para pantallas no expandidas.
ReplyHomeScreen.kt


...
if (navigationType == ReplyNavigationType.PERMANENT_NAVIGATION_DRAWER
        && replyUiState.isShowingHomepage
) {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet(Modifier.width(dimensionResource(R.dimen.drawer_width))) {
                    NavigationDrawerContent(
                        selectedDestination = replyUiState.currentMailbox,
                        onTabPressed = onTabPressed,
                        navigationItemContentList = navigationItemContentList,
                        modifier = Modifier
                            .wrapContentWidth()
                            .fillMaxHeight()
                            .background(MaterialTheme.colorScheme.inverseOnSurface)
                            .padding(dimensionResource(R.dimen.drawer_padding_content))
                    )
                }
            }
        ) {
            ReplyAppContent(
                replyUiState = replyUiState,
                onTabPressed = onTabPressed,
                onEmailCardPressed = onEmailCardPressed,
                navigationItemContentList = navigationItemContentList,
                modifier = modifier
            )
        }
    } else {
        if (replyUiState.isShowingHomepage) {
            ReplyAppContent(
                replyUiState = replyUiState,
                onTabPressed = onTabPressed,
                onEmailCardPressed = onEmailCardPressed,
                navigationItemContentList = navigationItemContentList,
                modifier = modifier
            )
        } else {
            ReplyDetailsScreen(
                replyUiState = replyUiState,
                onBackPressed = onDetailScreenBackPressed,
                modifier = modifier
            )
        }
    }
}
...
Ejecuta la app en el modo Tablet. Deberías ver la siguiente pantalla:
2dbbc2f88d08f6a.png

Cómo implementar un riel de navegación
Al igual que la implementación del panel lateral de navegación, debes usar el parámetro navigationType a los efectos de alternar entre elementos de navegación.

Primero, agregaremos un riel de navegación para pantallas medianas.

Comienza con la preparación del elemento de componibilidad ReplyAppContent. A tal fin, agrega navigationType como parámetro.
ReplyHomeScreen.kt


...
@Composable
private fun ReplyAppContent(
    navigationType: ReplyNavigationType,
    replyUiState: ReplyUiState,
    onTabPressed: ((MailboxType) -> Unit),
    onEmailCardPressed: (Email) -> Unit,
    navigationItemContentList: List<NavigationItemContent>,
    modifier: Modifier = Modifier
) {       
... 
Pasa el valor navigationType a ambos elementos de componibilidad ReplyAppContent.
ReplyHomeScreen.kt


...
            ReplyAppContent(
                navigationType = navigationType,
                replyUiState = replyUiState,
                onTabPressed = onTabPressed,
                onEmailCardPressed = onEmailCardPressed,
                navigationItemContentList = navigationItemContentList,
                modifier = modifier
            )
        }
    } else {
        if (replyUiState.isShowingHomepage) {
            ReplyAppContent(
                navigationType = navigationType,
                replyUiState = replyUiState,
                onTabPressed = onTabPressed,
                onEmailCardPressed = onEmailCardPressed,
                navigationItemContentList = navigationItemContentList,
                modifier = modifier
            )
... 
A continuación, agregaremos ramas, que permiten a la app mostrar rieles de navegación para algunas situaciones.

En la primera línea del cuerpo del elemento de componibilidad ReplyAppContent, une el elemento de componibilidad ReplyNavigationRail alrededor del elemento de componibilidad AnimatedVisibility y establece el parámetro visible en true si el valor de ReplyNavigationType es NAVIGATION_RAIL.
ReplyHomeScreen.kt


...
@Composable
private fun ReplyAppContent(
    navigationType: ReplyNavigationType,
    replyUiState: ReplyUiState,
    onTabPressed: ((MailboxType) -> Unit),
    onEmailCardPressed: (Email) -> Unit,
    navigationItemContentList: List<NavigationItemContent>,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        AnimatedVisibility(visible = navigationType == ReplyNavigationType.NAVIGATION_RAIL) {
            ReplyNavigationRail(
                currentTab = replyUiState.currentMailbox,
                onTabPressed = onTabPressed,
navigationItemContentList = navigationItemContentList
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    MaterialTheme.colorScheme.inverseOnSurface
            )
        ) {
            ReplyListOnlyContent(
                replyUiState = replyUiState,
                onEmailCardPressed = onEmailCardPressed,
                modifier = Modifier.weight(1f)
                    .padding(
                        horizontal = dimensionResource(R.dimen.email_list_only_horizontal_padding)
                    )
            )
            ReplyBottomNavigationBar(
                currentTab = replyUiState.currentMailbox,
                onTabPressed = onTabPressed,
                navigationItemContentList = navigationItemContentList,
                  modifier = Modifier
                      .fillMaxWidth()
            )
        }
    }
}     
... 
Para alinear correctamente los elementos componibles, une los elementos AnimatedVisibility componibles y Column que se encuentran en el cuerpo de ReplyAppContent en un elemento Row componible.
ReplyHomeScreen.kt


...
@Composable
private fun ReplyAppContent(
    navigationType: ReplyNavigationType,
    replyUiState: ReplyUiState,
    onTabPressed: ((MailboxType) -> Unit),
    onEmailCardPressed: (Email) -> Unit,
    navigationItemContentList: List<NavigationItemContent>,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier) {
        AnimatedVisibility(visible = navigationType == ReplyNavigationType.NAVIGATION_RAIL) {
            val navigationRailContentDescription = stringResource(R.string.navigation_rail)
            ReplyNavigationRail(
                currentTab = replyUiState.currentMailbox,
                onTabPressed = onTabPressed,
                navigationItemContentList = navigationItemContentList
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.inverseOnSurface)
        ) {
            ReplyListOnlyContent(
                replyUiState = replyUiState,
                onEmailCardPressed = onEmailCardPressed,
                modifier = Modifier.weight(1f)
                    .padding(
                        horizontal = dimensionResource(R.dimen.email_list_only_horizontal_padding)
                )
            )
            ReplyBottomNavigationBar(
                currentTab = replyUiState.currentMailbox,
                onTabPressed = onTabPressed,
                navigationItemContentList = navigationItemContentList,
                modifier = Modifier
                    .fillMaxWidth()
            )
        }
    }
}

... 
Por último, asegurémonos de que la navegación inferior se muestre en algunas situaciones.

Después del elemento ReplyListOnlyContent componible, une el elemento ReplyBottomNavigationBar componible con un elemento AnimatedVisibility componible.
Establece el parámetro visible cuando el valor de ReplyNavigationType sea BOTTOM_NAVIGATION.
ReplyHomeScreen.kt


...
ReplyListOnlyContent(
    replyUiState = replyUiState,
    onEmailCardPressed = onEmailCardPressed,
    modifier = Modifier.weight(1f)
        .padding(
            horizontal = dimensionResource(R.dimen.email_list_only_horizontal_padding)
        )

)
AnimatedVisibility(visible = navigationType == ReplyNavigationType.BOTTOM_NAVIGATION) {
    val bottomNavigationContentDescription = stringResource(R.string.navigation_bottom)
    ReplyBottomNavigationBar(
        currentTab = replyUiState.currentMailbox,
        onTabPressed = onTabPressed,
        navigationItemContentList = navigationItemContentList,
        modifier = Modifier
            .fillMaxWidth()
    )
}

... 
Ejecuta la app en el modo de dispositivo plegable desplegado. Deberías ver la siguiente pantalla:
bfacf9c20a30b06b.png

9. Conclusión
¡Felicitaciones! Estás un paso más cerca de hacer que la app de Reply se adapte a todos los tamaños de pantalla implementando un diseño de navegación adaptable. Mejoraste la experiencia del usuario con muchos factores de forma de Android. En el siguiente codelab, mejorarás aún más tus habilidades de trabajo con apps adaptables mediante la implementación de diseño, pruebas y vistas previas de contenido adaptable.

No olvides compartir tu trabajo en redes sociales con el hashtag #AndroidBasics.

Más información
Cómo compilar diseños adaptables
Cómo brindar compatibilidad con diferentes tamaños de pantalla
Cómo diseñar para pantallas grandes
Jetnews para todas las pantallas