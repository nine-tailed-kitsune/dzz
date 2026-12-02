package person

class MusicPlayer(val song: String):Playable, VolumeControl {
    private var volume = 50
    private var isPlaying = false
    override fun play() {
        isPlaying = true
        println("Играет: $song")
    }
    override fun pause() {
        isPlaying = false
        println("Музыка на паузе...")
    }

    override fun rewind() {
        isPlaying = false
        println("Музыка перематывается")
    }

    override fun stop() {
        isPlaying = false
        println("Музыка остановлена")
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