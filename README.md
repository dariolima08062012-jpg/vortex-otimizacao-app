# VORTEX OPTIMIZER MOBILE

App Android real (não é script), com a mesma organização de abas do VORTEX
OPTIMIZER de Windows: Sistema, Energia e CPU, Memória e disco, Rede, Entrada,
Privacidade e Sobre.

Como funciona por dentro: um app comum do Android não pode mudar
configurações do sistema sozinho, mesmo com as Opções do desenvolvedor
ativas. Esse app usa o **Shizuku** (gratuito, sem anúncio, código aberto)
para ganhar esse acesso, sem precisar de root e sem precisar de PC depois do
primeiro pareamento.

---

## Parte 1 — Compilar o app (feito uma vez, só pelo celular)

Eu não tenho acesso às ferramentas do Google aqui para gerar o `.apk`
diretamente, mas o GitHub compila de graça pra gente. Veja os passos:

1. Crie uma conta grátis em **github.com** (se ainda não tiver).
2. No app ou site do GitHub, toque em **+** → **New repository**.
   - Nome: `vortex-optimizer-mobile` (ou o que quiser)
   - Marque como **Public** ou **Private**, tanto faz
   - Crie o repositório
3. Dentro do repositório, use **Add file → Create new file** para recriar
   cada arquivo deste projeto, um de cada vez. No campo de nome do arquivo,
   digite o caminho completo (por exemplo `app/build.gradle.kts`) — o
   GitHub cria as pastas sozinho. Cole o conteúdo de cada arquivo no editor
   e confirme (**Commit changes**) a cada um.

   Arquivos para criar (estão todos nesta pasta que te mandei):
   - `settings.gradle.kts`
   - `build.gradle.kts`
   - `gradle.properties`
   - `app/build.gradle.kts`
   - `app/src/main/AndroidManifest.xml`
   - `app/src/main/java/com/vortex/optimizer/mobile/Tweaks.kt`
   - `app/src/main/java/com/vortex/optimizer/mobile/ShizukuExec.kt`
   - `app/src/main/java/com/vortex/optimizer/mobile/MainActivity.kt`
   - `.github/workflows/build.yml`

4. Depois de criar o `.github/workflows/build.yml`, vá na aba **Actions**
   do repositório. Você vai ver "Build APK" na lista.
5. Toque em **Build APK** → **Run workflow** → **Run workflow** de novo
   para confirmar.
6. Espere uns 3 a 6 minutos (dá para sair e voltar depois). Quando o
   círculo ficar verde ✅, toque nele, desça até **Artifacts** e baixe
   **VortexOptimizerMobile** — é um `.zip` com o `app-debug.apk` dentro.

Se der um X vermelho ❌ (erro), toque no job **build** para ver o log e me
manda print — eu ajusto o código.

---

## Parte 2 — Instalar no celular do seu amigo

1. Extraia o `.zip` baixado e pegue o `app-debug.apk`.
2. Transfira pro celular dele (WhatsApp, Drive, cabo — o que for mais fácil).
3. Toque no `.apk` para instalar. O Android vai pedir para permitir
   "instalar apps desconhecidos" para o app que você usou pra abrir o
   arquivo (Arquivos, Chrome, etc.) — autorize.

## Parte 3 — Instalar e parear o Shizuku (uma vez só)

1. Baixe o app **Shizuku** (é grátis, está na Play Store, do autor "Rikka").
2. Nas **Configurações do Android** → **Opções do desenvolvedor**
   (se não aparecer, ative em Configurações → Sobre o telefone → toque
   7 vezes em "Número da versão") → ative **Depuração sem fio**.
3. Abra o app **Shizuku** → procure o botão
   **"Iniciar via Depuração sem fio"** (o texto exato varia um pouco por
   versão do Android) e siga as instruções na tela — ele faz o pareamento
   usando só o próprio celular, sem precisar de computador.
4. Depois de pareado, o Shizuku mostra "Serviço está rodando" ou um botão
   para iniciar o serviço. Mantenha assim.

> Em alguns aparelhos o Shizuku precisa ser reiniciado (abrir o app e
> apertar Iniciar de novo) depois que o celular reinicia. Isso é uma
> limitação do próprio Shizuku, não do VORTEX.

## Parte 4 — Usar o VORTEX OPTIMIZER

1. Abra o app **VORTEX OPTIMIZER**.
2. Toque em **Pedir permissão** — vai aparecer uma caixa do Shizuku
   perguntando se autoriza o app. Toque em **Permitir**.
3. Pronto, use as abas e as chaves normalmente, igual na versão de
   Windows.

---

## Sobre os ajustes

Todos os ajustes usam comandos reais e documentados do Android (os mesmos
que existem nas Opções do desenvolvedor ou que o comando `adb shell`
aceita), nada inventado. Itens marcados **AVANÇADO** reduzem segurança ou
o multitarefa; itens **OPCIONAL** só fazem diferença em certos aparelhos
ou usos (por exemplo, mouse Bluetooth).

Esse projeto não foi testado compilando de verdade (eu não tenho acesso ao
Android SDK aqui para compilar), então é possível que a primeira tentativa
no GitHub Actions dê erro de digitação. Se acontecer, me manda o log do
"Actions" que eu reviso e te devolvo o arquivo corrigido.
