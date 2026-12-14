import java.util.*;

/**
 * 図書館を表現するクラス
 */
public class Library {

    private final Map<String, BookCollection> map = new HashMap<>();

    /**
     * 蔵書の情報を得る
     * 
     * @return 蔵書の状態を示すMap
     */
    public Map<String, BookCollection> getMap() {
        return map;
    }

    /**
     * 新しい蔵書を登録する
     * 
     * @param book 登録する蔵書を示すBookCollection
     */
    public void addList(BookCollection book) {
        if (map.containsKey(book.getISBN())) {
            System.out.println("既存のISBNです");
            return;
        }
        map.put(book.getISBN(), book);
    }

    /**
     * 既存の物かを調べる
     * 
     * @param i 調べるISBN番号を示すString
     * @return 結果を示すboolean
     */
    public boolean searchBook(String i) {
        if (map.containsKey(i)) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * タイトルのISBN番号を調べる
     * 
     * @param title 調べるタイトルを示すString
     * @return ISBNを格納しているArrayList
     */
    public ArrayList<String> searchBookid(String title) {
        ArrayList<String> result = new ArrayList<String>();
        for (BookCollection j : map.values()) {
            if (title.equals(j.getTitle())) {
                result.add(j.getISBN());
            }
        }
        return result;

    }

    /**
     * 貸出手続き
     * 
     * @param i 貸出する蔵書のISBN番号を示すString
     */
    public void lendBook(String i) {
        map.get(i).lending();
    }

    /**
     * 返却手続き
     * 
     * @param i 返却する蔵書のISBN番号を示すString
     */
    public void returnBook(String i) {
        map.get(i).returning();
    }

}
