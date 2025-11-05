package sample;

public class Review01 {

    public static void main(String[] args) {
        // TODO 自動生成されたメソッド・スタブ
        float zeiritu = 10;
        //税率
        float kakaku = 1470;
        //商品価格
        float syouhizei = tax(zeiritu, kakaku);
        //消費税額
        float zeikomi = kakaku + syouhizei;
        //税込価格
        System.out.println(
          (int)kakaku  + "円の商品の税込価格は" + (int)zeikomi + "円" + "（" + "消費税は" + (int)syouhizei + "円）です。");
        //○○円の商品の税込価格は○○円（消費税は○○円）です。の表示

    }


public static float tax (float zeiritu, float kakaku) {
    float syouhizei = (kakaku / 100 * zeiritu);
    return syouhizei;
    //消費税額 = 商品価格 * 税率の計算式
    }
}