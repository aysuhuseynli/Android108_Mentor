package timer

class Timer {
    fun start(timerListener: TimerListener){
        println("Timer basladi..")
        println("Timer davam edir..")
        timerListener.onTimeFinish()
    }
}