import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * メインプログラム
 * 
 */
public class Test {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java Test <catalog.csv>");
            return;
        }
        try {
            FileReader in = new FileReader(args[0], StandardCharsets.UTF_8);
            BufferedReader reader = new BufferedReader(in);

            String l;
            Library lib = new Library();

            while ((l = reader.readLine()) != null) {
                String[] data = l.split(",");

                if (data[0].equals("Book")) {
                    Books b = new Books(data[1], data[2], data[3], data[4], Integer.parseInt(data[5]));
                    if (data[6].equals("貸出")) {
                        b.lending();
                    }
                    lib.addList(b);
                } else if (data[0].equals("Magazine")) {
                    Magazines m = new Magazines(data[1], data[2], Integer.parseInt(data[3]), Integer.parseInt(data[4]),
                            data[5], Integer.parseInt(data[6]));
                    if (data[7].equals("貸出")) {
                        m.lending();
                    }
                    lib.addList(m);
                }

            }
            reader.close();
            Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
            while (true) {
                System.out.println("蔵書操作:[操作したいISBN番号]\nISBN番号確認:[\"ISBN番号確認\"]\n終了:[\"終了\"]\nと入力してください");

                String line = scanner.nextLine();
                if (line.equals("終了")) {
                    /*
                     * 終了コマンド
                     */

                    scanner.close();

                    FileWriter out = new FileWriter("myLibraryE.csv", StandardCharsets.UTF_8);
                    BufferedWriter bw = new BufferedWriter(out);
                    PrintWriter writer = new PrintWriter(bw);
                    for (BookCollection b : lib.getMap().values()) {
                        writer.println(b.toString());
                    }

                    writer.close();
                    return;
                } else if (lib.searchBook(line)) {
                    /*
                     * 貸出返却コマンド
                     */
                    BookCollection a = lib.getMap().get(line);
                    System.out.println(a.toString());
                    System.out.println("貸出の場合は[貸出]、返却の場合は[返却]、キャンセルの場合は[キャンセル]と入力してください");
                    String cmd = scanner.nextLine();
                    if (cmd.equals("貸出")) {
                        lib.lendBook(line);
                        System.out.println(a.toString() + "\n");
                    } else if (cmd.equals("返却")) {
                        lib.returnBook(line);
                        System.out.println(a.toString() + "\n");
                    } else {
                        System.out.println();
                        continue;
                    }
                } else if (line.equals("ISBN番号確認")) {
                    /*
                     * ISBN番号確認コマンド
                     */
                    System.out.println("調べたい題名を入力してください");

                    String sTitle = scanner.nextLine();
                    ArrayList<String> ids = lib.searchBookid(sTitle);
                    if (ids.isEmpty()) {
                        System.out.println("該当する蔵書はありませんでした");
                    } else {
                        for (String id : ids) {
                            System.out.println(id);
                        }
                    }

                } else {
                    System.out.println("ISBNが違います\nまたはコマンドエラーです\n");
                    continue;
                }

            }
        } catch (

        FileNotFoundException e) {
            System.out.println("ファイルが見つかりません");
        } catch (IOException e) {
            System.out.println("入出力エラー");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
