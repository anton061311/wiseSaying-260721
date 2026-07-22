import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

/**
 *
 * [METHOD]
 *  - <등록>
 *  - public void actionWrite(){}
 *
 *  - <목록>
 *  - public void actionList(){}
 *
 *  - <수정>
 *  - public void actionModify(String cmd){}
 *
 *  - <삭제>
 *  - public void actionDelete(String comd){}
 *
 */
public class WiseSayingController {


    final Scanner scanner = new Scanner(System.in);
    WiseSayingService wiseSayingService = new WiseSayingService();


    public void actionWrite() {

        System.out.print("명언 : ");
        String content = scanner.nextLine();
        System.out.print("작가 : ");
        String author = scanner.nextLine();

        WiseSaying wiseSaying = wiseSayingService.write(content, author);
        System.out.println("%d번 명언이 등록되었습니다.".formatted(wiseSaying.getId()));
    }


    public void actionModify(String command) {
        int id = Integer.parseInt(command.substring(command.indexOf("=") + 1).trim());

        WiseSaying wiseSaying = wiseSayingService.findById(id);

        if(wiseSaying == null) {
            System.out.println("%d번 명언은 존재하지 않습니다.".formatted(id));
            return;
        }

        System.out.println("명언(기존)): %s".formatted(wiseSaying.getContent()));
        System.out.print("명언 : ");
        String content = scanner.nextLine();

        System.out.println("작가(기존) : %s".formatted(wiseSaying.getAuthor()));
        System.out.print("작가 : ");
        String author = scanner.nextLine();

        wiseSayingService.modify(wiseSaying, content, author);

        System.out.println("%d번 명언이 수정되었습니다.".formatted(id));
    }

    public void actionDelete(String command) {

        int id = Integer.parseInt(command.substring(command.indexOf("=") + 1).trim());

        boolean result = wiseSayings.delete(id);

        if(!result) {
            System.out.println("%d번 명언은 존재하지 않습니다.".formatted(id));
        }

        System.out.println("%d번 명언이 삭제되었습니다.".formatted(id));
    }


    public void actionList() {

        List<WiseSayingRepository> list = wiseSayingService.findAllIdDesc();

        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");
        for (WiseSaying target : list) {
            System.out.println("%d / %s / %s.".formatted(target.getId(),
                    target.getAuthor(), target.getContent()));
        }
    }
}