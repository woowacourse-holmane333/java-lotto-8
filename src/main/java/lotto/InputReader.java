package lotto;

import camp.nextstep.edu.missionutils.Console;

public class InputReader {
    public static String readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        return Console.readLine().trim();
    }
}