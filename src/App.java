/**
 * [x] 1단계: 단순 출력
 * [x] 2단계: 명언 등록 기능
 * [x] 3단계: 명언 번호 노출
 * [x] 4단계: 등록할 때마다 생성되는 명언번호가 증가
 * [x] 5단계: 목록 및 내림차순 출력
 * [x] 6단계: 명언 삭제
 * [x] 7단계: 존재하지 않는 명언 삭제에 대한 예외 처리
 * [x] 8단계: 명언 수정
 */

import java.util.Scanner;

public class App {

    final Scanner scanner = new Scanner(System.in);
    int lastNo = 0; // 가장 최근 생성된 명언 번호
    int wiswSayingCount = 0; // 현재 저장된 명언 개수
    WiseSaying[] wiseSayings = new WiseSaying[10];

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

        for (int i = 0; i < wiswSayingCount; i++) {
            if(wiseSayings[i].no == id) {
                targetIdx = i;
                break;
            }
        }

        if (targetIdx == -1) {
            System.out.println("%d번 명언은 존재하지 않습니다.".formatted(id));
            return;
        }

        System.out.println("명언(기존): %s".formatted(wiseSayings[targetIdx].content));
        System.out.print("명언: ");
        wiseSayings[targetIdx].content = scanner.nextLine();


        System.out.println("작가(기존): %s".formatted(wiseSayings[targetIdx].author));
        System.out.print("작가: ");
        wiseSayings[targetIdx].author = scanner.nextLine();

        System.out.println("%d번 명언이 수정되었습니다.".formatted(id));
    }

    /**
     * 명언 삭제 기능
     * @param input 입력받은 명령
     */
    private void actionDelete(String input) {

        int id = Integer.parseInt(input.substring("삭제?id=".length()));

        int targetIdx = -1;

        for (int i = 0; i < wiswSayingCount; i++) {
            if(wiseSayings[i].no == id) {
                targetIdx = i;
                break;
            }
        }

        if(targetIdx == -1) {
            System.out.println("%d번 명언은 존재하지 않습니다.".formatted(id));
            return;
        }

        for (int i = targetIdx; i < wiswSayingCount - 1; i++) {
            wiseSayings[i] = wiseSayings[i + 1];
        }
        wiseSayings[wiswSayingCount - 1] = null;
        --wiswSayingCount;
        System.out.println("%d번 명언이 삭제되었습니다.".formatted(id));
    }

    /**
     * 저장된 명언 목록을 최신 등록순으로 출력한다.
     */
    private void actionList() {

        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");
        WiseSaying[] wiseSayings = findListDescanner();
        for (WiseSaying wiseSaying : wiseSayings) {
            System.out.println("%d / %s / %s".formatted(wiseSaying.no, wiseSaying.author, wiseSaying.content));
        }
    }

    /**
     * 저장된 명언 목록을 최신 등록순으로 조회한다.
     *
     * @return 최신 등록순으로 WiseSaying 배열
     * https://www.youtube.com/watch?v=NSs7FQ41AVk
     */
    private WiseSaying[] findListDescanner() {

        WiseSaying[] resultList = new WiseSaying[wiswSayingCount];
        int resultListIndex = 0;

        for (int i = wiswSayingCount - 1; i >= 0; i--) {
            resultList[resultListIndex] = wiseSayings[i];
            resultListIndex++;
        }

        return resultList;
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
        System.out.println("%d번 명언이 등록되었습니다.".formatted(wiseSaying.no));

    }

    /**
     * 실제 데이터를 저장하는 메서드
     * @param content 저장할 명언 내용
     * @param author 명언의 작성자
     * @return 저장된 WiseSaying 객체
     */
    private WiseSaying write(String content, String author) {

        WiseSaying wiseSaying = new WiseSaying();
        lastNo++;
        wiseSaying.no = lastNo;
        wiseSaying.content = content;
        wiseSaying.author = author;

        wiseSayings[wiswSayingCount++] = wiseSaying;

        return wiseSaying;
    }
}
