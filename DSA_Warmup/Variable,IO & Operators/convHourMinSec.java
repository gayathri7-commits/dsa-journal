class Solution {
    public int[] secondsToHMS(int totalSeconds) {
        int seconds=totalSeconds%60;
        int totMinutes=totalSeconds/60;
        int minutes=totMinutes%60;
        int hours=totMinutes/60;

        return new int[]{hours,minutes,seconds};
    }
}