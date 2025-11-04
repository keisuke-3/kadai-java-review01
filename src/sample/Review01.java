package sample;

public class Review01 {

    public static void main(String[] args) {
        // TODO 自動生成されたメソッド・スタブ
        int kakaku = 1470;
        //商品価格の定義
        int syouhizei = kakaku / 10;
        //消費税額の定義
        int zeikomi;
        zeikomi = tax (kakaku, syouhizei);
        //税込価格の定義
        System.out.println(
          kakaku  + "円の商品の税込価格は" + zeikomi + "円" + "（" + "消費税は" + syouhizei + "円）です。");
        //○○円の商品の税込価格は○○円（消費税は○○円）です。の表示

    }


public static int tax (int kakaku, int syouhizei) {
    int zeikomi = (kakaku + syouhizei);
    return zeikomi;
    //税込価格 = 商品価格 + 消費税額のプログラム
}
}