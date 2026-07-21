/**
 * WiseSaying[] -> ArrayList<WiseSaying>
 */
import java.util.ArrayList;
import java.util.Scanner;

public class App {

    private final Scanner scanner = new Scanner(System.in);
    private int lastId = 0; // 가장 최근 생성된 명언 번호
    private ArrayList<WiseSaying> wiseSayings = new ArrayList<>();

    public void run(){

        System.out.println("== 명언 앱 ==");

        String input = "";
        while (!input.equals("종료")) {

            System.out.print("명령) ");
            input = scanner.nextLine();

            if (input.equals("등록")) {
                actionWrite();
            }

            else if (input.equals("목록")) {
                actionList();
            }

            else if (input.startsWith("삭제")){
                actionDelete(input);
            }
            else if (input.startsWith("수정")){
                actionModify(input);
            }
        }
    }

    /**
     * 명언 수정 기능
     * @param input 입력받은 명령
     */
    private void actionModify(String input) {
        int id = Integer.parseInt(input.substring("수정?id=".length()));

        int targetIdx = -1;

        for (int i = 0; i < wiseSayings.size(); i++) {
            //WiseSaying tmpWs = wiseSayings.get(i);
            if(wiseSayings.get(i).getId() == id) {
                targetIdx = i;
                break;
            }
        }

        if (targetIdx == -1) {
            System.out.println("%d번 명언은 존재하지 않습니다.".formatted(id));
            return;
        }

        System.out.println("명언(기존): %s".formatted(wiseSayings.get(targetIdx).getContent()));
        System.out.print("명언: ");
        wiseSayings.get(targetIdx).setContent(scanner.nextLine());


        System.out.println("작가(기존): %s".formatted(wiseSayings.get(targetIdx).getAuthor()));
        System.out.print("작가: ");
        wiseSayings.get(targetIdx).setAuthor(scanner.nextLine());

        System.out.println("%d번 명언이 수정되었습니다.".formatted(id));
    }

    /**
     * 명언 삭제 기능
     * @param input 입력받은 명령
     */
    private void actionDelete(String input) {

        int id = Integer.parseInt(input.substring("삭제?id=".length()));

        int targetIdx = -1;

        for (int i = 0; i < wiseSayings.size(); i++) {
            if(wiseSayings.get(i).getId() == id) {
                targetIdx = i;
                break;
            }
        }

        if(targetIdx == -1) {
            System.out.println("%d번 명언은 존재하지 않습니다.".formatted(id));
            return;
        }

        wiseSayings.remove(targetIdx);
        System.out.println("%d번 명언이 삭제되었습니다.".formatted(id));
    }

    /**
     * 저장된 명언 목록을 최신 등록순으로 출력한다.
     */
    private void actionList() {

        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");
        for (int i = wiseSayings.size() - 1; i >= 0; i--) {
            System.out.println("%d / %s / %s".formatted(wiseSayings.get(i).getId(), wiseSayings.get(i).getAuthor(), wiseSayings.get(i).getContent()));
        }
    }

    /**
     * 사용자의 입력을 받는 메서드
     */
    private void actionWrite() {

        System.out.print("명언 : ");
        String content = scanner.nextLine();
        System.out.print("작가 : ");
        String author = scanner.nextLine();

        WiseSaying wiseSaying = write(content, author);
        System.out.println("%d번 명언이 등록되었습니다.".formatted(wiseSaying.getId()));

    }

    /**
     * 실제 데이터를 저장하는 메서드
     * @param content 저장할 명언 내용
     * @param author 명언의 작성자
     * @return 저장된 WiseSaying 객체
     */
    private WiseSaying write(String content, String author) {

        lastId++;
        WiseSaying tmpWs = new WiseSaying(lastId, content, author);
        wiseSayings.add(tmpWs);

        return tmpWs;
    }
}
