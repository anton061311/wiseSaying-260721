public class Rq {

    private String input;

    public Rq(String input) {this. input = input;}

    public String getActionName() {
        // 문자열 쪼개기 -> split

        String[] tokens = input.split("\\?");// ? 기호를 기준으로 잘라줌
        return tokens[0];
    }
}

