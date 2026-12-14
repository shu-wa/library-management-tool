/**
 * 蔵書を表現するクラス
 */
public abstract class BookCollection {
    private String ISBN;
    private String title;
    protected String publisher;
    protected int publishYear;
    protected boolean status;

    /**
     * 蔵書の基本情報を指定するコンストラクタ
     * 
     * @param ISBN        ISBNを示すString
     * @param title       タイトルを示すString
     * @param publisher   出版社を示すString
     * @param publishYear 出版年を示すint
     * @throws Exception ISBNと出版年の文法エラー
     */
    public BookCollection(String ISBN, String title, String publisher, int publishYear) throws Exception {
        if (ISBN.length() != 13) {
            throw new Exception("ISBNは13文字です");
        }
        if (publishYear < 0) {
            throw new Exception("publishyearは正の整数です");
        }
        this.ISBN = ISBN;
        this.title = title;
        this.publisher = publisher;
        this.publishYear = publishYear;
        this.status = false;

    }

    /**
     * ISBNを得る
     * 
     * @return ISBNを示すString
     */
    public String getISBN() {
        return ISBN;
    }

    /**
     * タイトルを得る
     * 
     * @return タイトルを示すString
     */
    public String getTitle() {
        return title;
    }

    /**
     * 出版社を得る
     * 
     * @return 出版社を示すString
     */
    public String getPublisher() {
        return publisher;
    }

    /**
     * 出版年を得る
     * 
     * @return 出版年を示すint
     */
    public int getPublishYear() {
        return publishYear;
    }

    /**
     * 状態を得る
     * 
     * @return 状態を示すboolean
     */
    public boolean getStatus() {
        return status;
    }

    /**
     * 貸出手続きの抽象メソッド
     * 
     * @return 状態のboolean
     */
    public abstract boolean lending();

    /**
     * 返却手続きの抽象メソッド
     * 
     * @return 状態のboolean
     */
    public abstract boolean returning();

}