# KMP Game Tracker

App de demonstração de **Kotlin Multiplatform** e **Compose Multiplatform**: um tracker de jogos que consome a API pública da [RAWG](https://rawg.io/apidocs), roda no **Android**, no **Desktop** (Windows, macOS, Linux) e no **iOS** a partir de um único código Kotlin, e continua funcionando sem internet.

> Dados e imagens fornecidos por [RAWG](https://rawg.io). Projeto acadêmico, sem fins comerciais.

## Funcionalidades

- **Descobrir:** busca de jogos na RAWG com *debounce* e grade adaptativa (2 colunas no celular, várias no desktop).
- **Detalhes:** capa, data de lançamento, notas, gêneros, descrição, compartilhamento e site oficial do jogo.
- **Biblioteca:** marque jogos como *Quero jogar*, *Jogando*, *Zerado* ou *Abandonado*; a lista atualiza sozinha.
- **Offline:** tudo o que já foi visto fica salvo no banco local e continua disponível sem rede.

## Capturas de tela

App rodando no simulador do iPhone 17 Pro (iOS 26), a partir do mesmo código compartilhado das outras plataformas:

| Descobrir | Detalhes | Biblioteca |
|:---:|:---:|:---:|
| <img src="docs/screenshots/ios-descobrir.png" alt="Tela Descobrir no iOS, com a lista de jogos" width="240"> | <img src="docs/screenshots/ios-detalhes.png" alt="Tela de detalhes de The Witcher 3 no iOS, com o status Jogando marcado" width="240"> | <img src="docs/screenshots/ios-biblioteca.png" alt="Tela Biblioteca no iOS, com The Witcher 3 marcado como Jogando" width="240"> |

## Download

Baixe a versão mais recente na aba [Releases](https://github.com/Elquiasjr/kmp-game-tracker/releases):

| Plataforma | Arquivo | Como instalar |
|---|---|---|
| Android | `kmp-game-tracker-vX.Y.Z.apk` | Abra o arquivo no celular e permita instalar apps de fontes desconhecidas. |
| macOS | `.dmg` | Arraste o app para *Aplicativos*. Na primeira vez, clique com o botão direito e escolha **Abrir** (o app não é assinado pela Apple). |
| Windows | `.msi` | Execute o instalador. Se o SmartScreen avisar, clique em **Mais informações → Executar assim mesmo**. |
| Linux | `.deb` | `sudo apt install ./arquivo.deb` |

O iOS não é distribuído por aqui: instalar em iPhone exige conta Apple Developer (TestFlight ou App Store). Para testar no simulador, siga a seção [Executando](#executando).

## O que cada parte demonstra

| Recurso da tecnologia | Onde ver no código |
|---|---|
| Código comum + source sets por plataforma | `shared/src/commonMain`, `androidMain`, `iosMain`, `jvmMain` |
| `expect` / `actual` | `Platform.kt` e `Platform.*.kt`; `AppDatabaseConstructor` |
| Interop com APIs nativas | `UIDevice` (iOS), `Build` (Android), `NSFileManager` (iOS) |
| Recurso nativo por interface + injeção | `platform/ShareService.kt` e `*ShareService.kt` |
| Views nativas dentro do Compose | `ui/website/GameWebsite*.kt` (WebView, WKWebView) |
| UI compartilhada (Compose Multiplatform + Material 3) | `App.kt`, `ui/` |
| Navegação type-safe | `navigation/Routes.kt`, `App.kt` |
| ViewModel + `StateFlow` | `ui/*/…ViewModel.kt` |
| Rede (Ktor + kotlinx.serialization) | `data/remote/HttpClient.kt`, `RawgApi.kt`, `Dtos.kt` |
| Banco local reativo (Room 3 + SQLite empacotado) | `data/local/` |
| Offline-first (fonte única de verdade) | `data/GameRepository.kt` |
| Injeção de dependências (Koin) | `di/Koin.kt` e `di/PlatformModule.*.kt` |
| Imagens (Coil 3) | `ui/components/GameCard.kt`, `App.kt` |
| Testes (MockEngine, Room em memória, ViewModel, Koin, interface) | `shared/src/commonTest` e `shared/src/jvmTest` |
| CI e publicação de versões | `.github/workflows/ci.yml` e `release.yml` |

## Pré-requisitos

- **JDK 17** ou mais recente (os exemplos usam o 21).
- **Android Studio** ou **IntelliJ IDEA** com o plugin *Kotlin Multiplatform*.
- **Android SDK** com a plataforma **API 37** (o Gradle baixa sozinho na primeira compilação, ou instale pelo SDK Manager do Android Studio).
- **macOS com Xcode** apenas se quiser rodar no iOS.
- Uma **chave gratuita da RAWG**: crie uma conta em <https://rawg.io/apidocs>.

## Instalação e configuração

```bash
git clone https://github.com/Elquiasjr/kmp-game-tracker.git
cd kmp-game-tracker
cp local.properties.example local.properties   # no Windows: copy local.properties.example local.properties
```

Abra `local.properties` e coloque a sua chave:

```properties
RAWG_API_KEY=sua_chave_aqui
```

O arquivo `local.properties` está no `.gitignore`: a chave nunca vai para o GitHub. Durante o build, o Gradle gera a classe `Secrets` em `shared/build/generated` a partir dela. No CI, a chave pode vir da variável de ambiente `RAWG_API_KEY`.

## Executando

**Desktop** (o jeito mais rápido; não precisa de emulador):

```bash
./gradlew :desktopApp:run        # no Windows: gradlew.bat :desktopApp:run
```

**Android:** abra o projeto no Android Studio, escolha a configuração `androidApp` e um emulador/aparelho, e clique em *Run*. Pelo terminal:

```bash
./gradlew :androidApp:installDebug
```

**iOS** (somente macOS): abra `iosApp/iosApp.xcodeproj` no Xcode e rode em um simulador, ou use a configuração `iosApp` no Android Studio/IntelliJ.

## Testes

```bash
./gradlew :shared:jvmTest                  # rápido: testes comuns e de desktop na JVM
./gradlew :shared:iosSimulatorArm64Test    # mesmos testes comuns no simulador (macOS)
./gradlew :shared:allTests                 # todos os alvos disponíveis na sua máquina
```

Os testes usam o `MockEngine` do Ktor com um JSON de exemplo da RAWG, então **não precisam de internet nem da chave da API**. Eles cobrem as conversões (`MappersTest`), a rede (`RawgApiTest`), o repositório com Room em memória (`GameRepositoryTest`), o ViewModel da busca (`DiscoverViewModelTest`), os módulos do Koin (`KoinModulesTest`) e a interface (`GameCardTest` e `DetailScreenShareTest`).

### Teste manual do modo offline

1. Rode o app e faça algumas buscas e abra alguns jogos.
2. Desligue o Wi-Fi (ou ative o modo avião no emulador).
3. Busque de novo por um termo já usado: os jogos continuam aparecendo, com o aviso *"Sem conexão com a RAWG: exibindo jogos salvos"*.
4. A aba **Biblioteca** funciona normalmente, pois existe só no aparelho.

## Estrutura

```text
kmp-game-tracker/
├── shared/          # biblioteca KMP: lógica, telas e os actual de cada plataforma
│   └── src/
│       ├── commonMain/kotlin/br/edu/utfpr/kmptracker/
│       │   ├── App.kt                 # tema, navegação e Coil
│       │   ├── Platform.kt            # expect fun getPlatform()
│       │   ├── data/
│       │   │   ├── remote/            # Ktor: HttpClient, RawgApi e DTOs
│       │   │   ├── local/             # Room 3: entidades, DAO e banco
│       │   │   ├── GameRepository.kt  # fonte única de verdade
│       │   │   └── Mappers.kt
│       │   ├── di/Koin.kt             # dataModule, uiModule e expect platformModule()
│       │   ├── domain/Game.kt         # modelos da interface
│       │   ├── navigation/Routes.kt
│       │   ├── platform/ShareService.kt
│       │   └── ui/                    # telas, ViewModels e GameWebsite
│       ├── commonTest/                # testes que rodam no desktop e no iOS
│       ├── jvmTest/                   # testes com Room em memória, Koin e telas
│       ├── androidMain/               # actual, banco e ShareService do Android
│       ├── iosMain/                   # MainViewController, KoinIos e actual do iOS
│       └── jvmMain/                   # actual, banco e ShareService do desktop
├── androidApp/      # MainActivity, Application e manifesto
├── desktopApp/      # função main() e instaladores do desktop
├── iosApp/          # projeto Xcode que exibe a interface compartilhada
└── gradle/libs.versions.toml
```

## Arquitetura

```text
UI (Compose)  →  ViewModel (StateFlow)  →  GameRepository
                                               ├── RawgApi (Ktor)   → só escreve no banco
                                               └── GameDao (Room)   → a UI só lê daqui
```

A tela nunca lê direto da rede: ela observa consultas do Room, que são reativas. A rede apenas atualiza o banco. Sem internet, a atualização falha, mas os dados salvos continuam na tela.

## Problemas comuns

- **Lista sempre vazia e aviso de conexão:** confira a `RAWG_API_KEY` em `local.properties` e rode o build de novo.
- **Erro de versão ao sincronizar o Gradle:** as versões estão em `gradle/libs.versions.toml`. Compare com um projeto novo gerado em <https://kmp.jetbrains.com> e alinhe as versões de Kotlin, AGP, Compose Multiplatform, Lifecycle e Navigation.
- **iOS:** na primeira vez, abra `iosApp/iosApp.xcodeproj`, escolha o seu time em *Signing & Capabilities* (ou preencha `TEAM_ID` em `iosApp/Configuration/Config.xcconfig`).
- **iOS não compila no Linux/Windows:** esperado; o alvo iOS exige macOS com Xcode.
- **Erro de JDK ao rodar o Gradle:** se o Java padrão da máquina for muito novo, aponte o `JAVA_HOME` para um JDK 21 (por exemplo, `export JAVA_HOME=$(/usr/libexec/java_home -v 21)` no macOS) ou escolha o JDK 21 em *Settings → Build Tools → Gradle → Gradle JDK* no Android Studio.

## Publicando uma versão

O workflow `release.yml` gera o APK e os instaladores de desktop e cria a release automaticamente quando uma tag `v*` é enviada:

```bash
git tag v1.0.0
git push origin v1.0.0
```

Antes da primeira versão, cadastre a chave da RAWG em **Settings → Secrets and variables → Actions** com o nome `RAWG_API_KEY`; sem ela, os apps publicados não conseguem buscar jogos. Para uma nova versão, atualize antes `versionName`/`versionCode` em `androidApp/build.gradle.kts` e `packageVersion` em `desktopApp/build.gradle.kts`.

## Licença

Código sob [licença MIT](LICENSE). Os dados e imagens de jogos pertencem à RAWG e aos seus respectivos detentores, e seguem os [termos de uso da API](https://rawg.io/apidocs).
