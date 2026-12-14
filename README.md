# 図書管理ツール

Javaで本と雑誌の貸出・返却を扱う、大学の個人制作です。蔵書をISBNで管理し、タイトルの完全一致からもISBNを検索できます。出版年が2010年以降の雑誌は貸し出さない、という演習上のルールを設けています。

JDK 21とUTF-8対応の端末で実行します。

```sh
javac -encoding UTF-8 -d out BookCollection.java Books.java Library.java Magazines.java Test.java
java -cp out Test sample.csv
```

ISBNを入力して対象を選び、`貸出`・`返却`・`キャンセル`を入力します。タイトルから調べるときは `ISBN番号確認`、終了するときは `終了` を入力します。終了時に `myLibraryE.csv` を上書きします。次回はそのファイルを引数に指定すると状態を引き継げます。

`sample.csv` は公開用の架空データです。入力はカンマや改行を項目内に含まない、ヘッダーなしの簡易CSVに限ります。
