# Infinite Sprint (libGDX)

## Rodar
Precisa de JDK 17 ou mais novo, Gradle e internet na primeira vez (para baixar o libGDX).

- IntelliJ IDEA: abra a pasta `InfiniteSprint` como projeto Gradle e execute a tarefa `run`.
- Terminal: `gradle run`

## Usar em um projeto gdx-liftoff ja existente
- Copie os `.java` para `core/src/main/java/br/edu/principal/`, menos o `DesktopLauncher.java`.
- Copie o conteudo de `assets/` para a pasta `assets/` do projeto.
- No launcher do modulo `lwjgl3`, use `new Jogo()` e a janela de 640x400.

## Musica (opcional)
Coloque `musica.wav` em `assets/`.
