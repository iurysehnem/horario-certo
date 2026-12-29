# Horário Certo

App Android em Kotlin para quem trabalha com horário marcado (cabeleireiro,
barbeiro, manicure, tatuador, personal, oficina). A ideia é simples: saber
quem está marcado, quando, para qual serviço e em que status está o horário.

O projeto ainda está no começo. Por enquanto só existem a tela de login
fictícia e a navegação inferior com quatro áreas vazias (Hoje, Agenda,
Clientes e Retornos). As próximas etapas trazem o banco local, os cadastros
e as telas de verdade.

## Stack

- Kotlin, Jetpack Compose e Material 3
- Navigation Compose
- ViewModel com StateFlow, Coroutines e Flow
- Room para o banco local
- DataStore Preferences e WorkManager
- JUnit nos testes de regra de negócio e GitHub Actions na CI

O projeto usa `minSdk 26` (Android 8.0), `compileSdk`/`targetSdk 36`, AGP 9.0.1,
Kotlin 2.3.20 e Gradle 9.1.0. As versões ficam em
[`gradle/libs.versions.toml`](gradle/libs.versions.toml).

## Como rodar

Abra a pasta no Android Studio, espere o Gradle Sync e rode em um emulador ou
aparelho com Android 8.0 ou superior.

Pelo terminal (Windows):

```powershell
gradlew.bat assembleDebug      # gera app/build/outputs/apk/debug/app-debug.apk
gradlew.bat testDebugUnitTest  # roda os testes unitários
```

## Roadmap

- [x] Navegação inferior: Hoje, Agenda, Clientes e Retornos
- [x] Tela de login fictícia (sem autenticação real)
- [ ] Cadastro, edição, busca e arquivamento de clientes
- [ ] Serviços com duração, preço e prazo de retorno
- [ ] Agendamentos com data, hora, status e detecção de conflito
- [ ] Tela Hoje com resumo do dia e Agenda por data
- [ ] Retornos de clientes e mensagens prontas para WhatsApp
- [ ] Lembretes locais com WorkManager
- [ ] Tema claro/escuro, testes e CI

Fica fora do escopo por enquanto: login real, backend, pagamento e publicação
na Play Store.
