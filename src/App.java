import java.util.Scanner;

public class App {

    private final Scanner scanner = new Scanner(System.in);
    WiseSayingController wiseSayingController = new WiseSayingController();

    public void run(){

        System.out.println("== 명언 앱 ==");

        String input = "";
        while (!input.equals("종료")) {
            System.out.print("명령) ");
            input = scanner.nextLine();

            if (input.equals("등록")) {
                wiseSayingController.actionWrite();
            } else if (input.equals("목록")) {
                wiseSayingController.actionList();
            } else if (input.startsWith("삭제")){
                wiseSayingController.actionDelete(input);
            } else if (input.startsWith("수정")){
                wiseSayingController.actionModify(input);
            }
        }
    }
}
