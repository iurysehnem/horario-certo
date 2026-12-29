# Horário Certo

App Android em Kotlin para prestador de serviço que trabalha com horário marcado
(cabeleireiro, barbeiro, manicure, esteticista, tatuador, personal, oficina).
Responde de forma simples: **quem está marcado, para quando, para qual serviço
e qual é o status desse horário?**

> Em desenvolvimento — Etapa 1 de 7 concluída: navegação inferior com quatro
> áreas ainda vazias (Hoje, Agenda, Clientes e Retornos). As próximas etapas
> trazem o banco de dados local (Room), os modelos e as telas de verdade.

## Stack

- Kotlin + Jetpack Compose + Material 3
- ViewModel com StateFlow, Coroutines e Flow
- Navigation Compose
- Room (banco local)
- DataStore Preferences e WorkManager (preferências e lembretes locais)
- JUnit para testes de regras de negócio
- GitHub Actions para rodar os testes

Versões atuais do projeto: `minSdk 26` (Android 8.0), `compileSdk`/`targetSdk 36`,
AGP 9.0.1, Kotlin 2.3.20, Gradle 9.1.0 e version catalog em
[`gradle/libs.versions.toml`](gradle/libs.versions.toml).

## Como rodar

1. Abra a pasta do projeto no Android Studio (versão estável recente).
2. Aguarde o Gradle Sync — o SDK 36 é baixado/instalado pelo próprio Studio.
3. Escolha um emulador (Android 8.0 ou superior) ou um aparelho com depuração USB
   e clique em **Run**.

Pela linha de comando (Windows):

```powershell
gradlew.bat assembleDebug      # gera app/build/outputs/apk/debug/app-debug.apk
gradlew.bat testDebugUnitTest  # roda os testes unitários
```

## O que vem na primeira versão

- [x] Navegação inferior: Hoje, Agenda, Clientes e Retornos
- [ ] Cadastro, edição, busca e arquivamento de clientes
- [ ] Serviços com duração, preço e prazo de retorno
- [ ] Agendamentos com data, hora, status e detecção de conflito
- [ ] Tela Hoje com resumo do dia e Agenda por data
- [ ] Retornos de clientes e mensagens prontas para WhatsApp
- [ ] Lembretes locais com WorkManager
- [ ] Tema claro/escuro, testes, README final e CI verde

Fora do escopo por enquanto: login, backend/sincronização, pagamento e
publicação em loja.
