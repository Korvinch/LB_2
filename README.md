# LB_2 — Git в разработке ПО (Java)

Набор простых Java-задач для практики работы с Git:

- **HelloWorld** — приветствие (первый коммит, конфликт веток feature/main);
- **Calculator** — калькулятор двух чисел (мелкие коммиты, git revert);
- **Factorial** — факториал двумя способами (merge двух реализаций);
- **Palindrome** — проверка палиндрома (ветка с доработкой);
- **GuessNumber** — мини-игра «Угадай число» (git stash).

## Запуск

```bash
javac -encoding UTF-8 -d out *.java
java -Dstdout.encoding=UTF-8 -cp out Main
```

## Что отработано в истории репозитория

init, add, commit, branch, checkout, merge (конфликты трёх видов),
stash, rebase, cherry-pick, revert, .gitignore.
