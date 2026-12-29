# Home Banking – Selenium + Java

Las mismas pruebas E2E de <https://homebanking-demo-tests.netlify.app/> que el proyecto de Playwright + Java, hechas con **Java 21+ · Gradle · Selenium 4 · Cucumber (Gherkin: palabras clave en inglés, pasos en español) · Page Object Model · Allure**.

## Ejecutar

```powershell
./gradlew test                                  # toda la suite, 4 hilos, sin ventana
./gradlew test -Ptags="@smoke"                  # por tags
./gradlew test -Pbrowser=edge -Pheadless=false  # chrome | edge, con ventana
./gradlew allureReport                          # build/reports/allure-report/allureReport/index.html
./gradlew allureServe                           # genera y abre el reporte
./gradlew clean test                            # borra los resultados anteriores antes de correr
```

Necesita Chrome o Edge instalado. El driver no: Selenium Manager lo descarga solo la primera vez.

## Estructura

```
src/test/java/com/homebanking
├── runner/RunCucumberTest.java
├── support/
│   ├── Config.java          # config.properties
│   ├── DriverFactory.java   # abre Chrome o Edge
│   ├── TestContext.java     # WebDriver + espera, uno por escenario
│   ├── Expect.java          # comprobaciones que reintentan
│   └── Hooks.java           # screenshot si falla y cierre
├── pages/                   # localizadores (By) + acciones
└── steps/                   # frases de los .feature
```

## Qué cambia respecto a Playwright + Java

Los `.feature` son idénticos. Cambia lo de abajo:

| Tema | Playwright + Java | Aquí |
|---|---|---|
| Objeto principal | `Page` | `WebDriver` |
| Navegador | Uno por hilo; sesión nueva por escenario | Uno nuevo por escenario, porque no hay `BrowserContext` |
| Localizador | `Locator`: sabe actuar y esperar | `By`: solo describe cómo buscar |
| Buscar por etiqueta o rol | `getByLabel`, `getByRole` | No existe; se usan `id`, CSS y XPath |
| Espera antes de actuar | Automática | Explícita: `click` y `fill` de `BasePage` |
| Comprobaciones que reintentan | `assertThat(locator)` | `Expect`, clase propia |
| Escribir en un campo | `fill` | `clear` + `sendKeys` |
| Descargas | `waitForDownload` | Se espera el archivo en una carpeta |
| Botón que aparece con el mouse | Lo resuelve el clic | `Actions.moveToElement` |
| Screenshot | Página completa | Solo lo visible |
| Texto de un elemento oculto | Lo lee | Devuelve vacío |

La última fila dejó ver un defecto del sitio: al rechazar un pago de servicio, el error se escribe en `#service-error` pero nunca se hace visible. Aquí se comprueba la notificación (toast), que sí ve el usuario.
