/**
 * 蔵書の中の本を表現するクラス
 */
public class Books extends BookCollection {
    private String author;

    /**
     * 本の基本情報を指定するコンストラクタ
     * 
     * @param ISBN        ISBNを示すString
     * @param title       タイトルを示すString
     * @param author      著者を示すString
     * @param publisher   出版社を示すString
     * @param publishYear 出版年を示すint
     * @throws Exception
     */
    public Books(String ISBN, String title, String author, String publisher, int publishYear) throws Exception {
        super(ISBN, title, publisher, publishYear);
        this.author = author;
    }

    /**
     * 著者を得る
     * 
     * @return 著者を示すString
     */
    public String getAuthor() {
        return this.author;
    }

    /**
     * 貸出手続き
     * 
     * @return 状態を示すboolean
     */
    public boolean lending() {
        if (status == true) {
            System.out.println("貸し出し中です");
            return false;
        } else {
            this.status = true;
            return true;
        }
    }

    /**
     * 返却手続き
     * 
     * @return 状態を示すboolean
     */
    public boolean returning() {
        if (status == true) {
            this.status = false;
            return true;
        } else {
            System.out.println("貸し出されていません");
            return false;
        }
    }

    /**
     * 本の情報の書き出し
     * 
     * @return もろもろのString
     */
    public String toString() {
        return "Book," + getISBN() + "," + getTitle() + "," + getAuthor() + "," + getPublisher() + ","
                + getPublishYear() + "," + (status ? "貸出" : "返却");
    }
}