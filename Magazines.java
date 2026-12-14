/**
 * 蔵書の中の雑誌を表現するクラス
 */
public class Magazines extends BookCollection {
    private int volume;
    private int number;

    /**
     * 雑誌の基本情報を指定するコンストラクタ
     * 
     * @param ISBN        ISBNを示すString
     * @param title       タイトルを示すString
     * @param volume      巻を示すint
     * @param number      号を示すint
     * @param publisher   出版社を示すString
     * @param publishYear 出版年を示すint
     * @throws Exception
     */
    public Magazines(String ISBN, String title, int volume, int number, String publisher, int publishYear)
            throws Exception {
        super(ISBN, title, publisher, publishYear);
        this.volume = volume;
        this.number = number;
    }

    /**
     * 巻を得る
     * 
     * @return 巻を示すint
     */
    public int getVolume() {
        return this.volume;
    }

    /**
     * 号を得る
     * 
     * @return 号を示すint
     */
    public int getNumber() {
        return this.number;
    }

    /**
     * 貸出手続き
     * 
     * @return 状態のboolean
     */
    public boolean lending() {
        if (status == true) {
            System.out.println("貸し出し中です");
            return false;
        } else {
            if (publishYear >= 2010) {
                System.out.println("貸し出せません");
                return false;
            } else {
                this.status = true;
                return true;
            }
        }
    }

    /**
     * 返却手続き
     * 
     * @return 状態のboolean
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
     * 雑誌情報の書き出し
     * 
     * @return もろもろのString
     */
    public String toString() {
        return "Magazine," + getISBN() + "," + getTitle() + "," + getVolume() + "," + getNumber() + "," + getPublisher()
                + ","
                + getPublishYear() + "," + (status ? "貸出" : "返却");
    }
}
