/**
 * public WiseSaying save(WiseSaying wiseSaying) {}
 * 저장하는 메서드는 저장한 값을 다시 반환하는 것이 관례임
 *
 * public boolean delete(int id){}
 */
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class WiseSayingRepository {
    int lastId = 0;
    ArrayList<WiseSaying> wiseSayings = new ArrayList<>();

    private int findIndexById(int id) {

        return IntStream.range(0, wiseSayings.size())
                .filter((i) -> wiseSayings.get(i).getId() == id)
                .findFirst()
                .orElse(-1);
    }

    public WiseSaying findById(int id) {
        int idx = findIndexById(id);
        if(idx == -1) {
            return null;
        }

        return wiseSayings.get(idx);
    }

    public WiseSaying save(WiseSaying wiseSaying) {
        // 번호가 있냐 없냐
        if(wiseSaying.isNew()) {
            ++lastId; // 새로 생성되는 명언에게 다음 번호 부여
            wiseSaying.setId(lastId);
            wiseSaying.setCreateDate(LocalDateTime.MAX.now());
            wiseSayings.add(wiseSaying);
        }
        wiseSaying.setModifyDate(LocalDateTime.now());

        return wiseSaying;
    }

    public boolean delete(int id) {
        boolean rst = wiseSayings.removeIf(
                wiseSaying -> wiseSaying.getId() == id
        );

        return rst;
    }

    public List<WiseSaying> findAllIdDesc() {
        return wiseSayings.reversed();
    }
}