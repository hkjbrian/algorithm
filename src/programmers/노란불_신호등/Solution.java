package programmers.노란불_신호등;

class Solution {

    class Info {
        int time ;
        char color ;

        public Info(int time, char color){
            this.time = time;
            this.color = color;
        }
    }

    int[][] signals;

    public int solution(int[][] inputs) {
        int answer ;

        signals = inputs;
        int n = signals.length;
        // System.out.println("n : " + n);

        int cycle = 1;
        for(int i = 0 ; i < n ; i ++ ){
            cycle *= signals[i][0] + signals[i][1] + signals[i][2];
        }
        // System.out.println("cycle : " + cycle);

        Info[] infos = new Info[n];
        for(int i = 0 ; i < n; i ++){
            infos[i] = new Info(signals[i][0], 'G');
            // System.out.println("infos[i].time : " + infos[i].time + ", infos[i].color : " + infos[i].color);
        }

        for(int t = 1; t <= cycle ; t ++){
            // 현재 모든 신호등이 노란불인지 확인
            boolean isAllYellow = true ;

            for(int i = 0 ; i < n ; i ++){
                // System.out.println("t : " + t + ", infos[i].time : " + infos[i].time + ", infos[i].color : " + infos[i].color);
                if( infos[i].color != 'Y') {
                    isAllYellow = false;
                    break;
                }
            }

            if ( isAllYellow ) {
                answer = t;
                return answer;
            }

            // 다음 시각에 신호등이 바뀌어야 하는지 확인
            for(int i = 0 ; i < n ; i ++){
                if ( infos[i].time == t ){
                    changeColor(infos[i], i);
                }
            }
        }

        answer = -1;
        return answer;
    }

    public void changeColor(Info info, int i){
        if ( info.color == 'G') {
            info.color = 'Y';
            info.time += signals[i][1];
        }else if( info.color == 'Y'){
            info.color = 'R';
            info.time += signals[i][2];
        }else {
            info.color = 'G';
            info.time += signals[i][0];
        }
    }
}
