import java.util.Scanner;

public class App {

    Scanner sc = new Scanner(System.in);
    String input = "";
    int lastNo = 0;
    WiseSaying[] wiseSayings = new WiseSaying[10];
    int lastIndex = 0;

    public void run(){

        System.out.println("== 명언 앱 ==");

        while (!input.equals("종료")) {

            System.out.print("명령) ");
            input = sc.nextLine();

            if (input.equals("등록")) {
                actionWrite();
            }

            else if (input.equals("목록")) {
                actionList();
            }
        }
    }

    /**
     * 저장된 명언 목록을 최신 등록순으로 출력한다.
     */
    private void actionList() {

        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");
        WiseSaying[] wiseSayings = findListDesc();
        for (WiseSaying wiseSaying : wiseSayings) {
            System.out.println("%d / %s / %s.".formatted(wiseSaying.no, wiseSaying.author, wiseSaying.content));
        }
    }

    /**
     * 저장된 명언 목록을 최신 등록순으로 조회한다.
     *
     * @return 최신 등록순으로 WiseSaying 배열
     */
    private WiseSaying[] findListDesc() {

        WiseSaying[] resultList = new WiseSaying[lastIndex];
        int resultListIndex = 0;

        for (int i = lastIndex - 1; i >= 0; i--) {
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
        String content = sc.nextLine();
        System.out.print("작가 : ");
        String author = sc.nextLine();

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

        wiseSayings[lastIndex++] = wiseSaying;

        return wiseSaying;
    }
}
