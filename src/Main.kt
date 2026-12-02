//const val Max_Age=2+2
//fun main() {
//    print("Введите имя: ")
//    var name=readLine()
//    print("Введит возраст: ")
//    var age=readln().toInt()
//    println(name)
//    println(age)
//}
//fun main(){
//    println("Hello World")
//    print("Arara")
//}

import person.*

fun main(){
    var players = listOf<Playable>(
        MusicPlayer("3 сентября"),
        RadioPlayer("Radio 78,7")
    )
    for(player in players){
        player.play()
        player.stop()
    }
//    var player = MusicPlayer(song = "3 сентября")
//    player.play()
//    player.rewind()
//    player.volumeUp()
//    player.volumeUp()
//    player.volumeUp()
//    player.volumeDown()
//    player.pause()
//    player.stop()
}