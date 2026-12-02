package person

class RadioPlayer(val static_song: String):Playable, VolumeControl {
    private var volume = 50
    private var isPlaying = false
    override fun play() {
        isPlaying = true
        println("Играет радио: $static_song")
    }
    override fun pause() {
        isPlaying = false
        println("Радио на паузе...")
    }

    override fun rewind() {
        isPlaying = false
        println("Радио смена волны...")
    }

    override fun stop() {
        isPlaying = false
        println("Радио выключено")
    }

    override fun volumeUp() {
        if (volume < 100) {
            volume += 10
        }
        println("Громкость: $volume")
    }

    override fun volumeDown() {
        if (volume > 0) {
            volume -= 10
        }
        println("Громкость: $volume")
    }
}