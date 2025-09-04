package Lab7.zad2;

import java.util.ArrayList;
import java.util.List;

//without design pattern, partially correct

class Song1 {
    String title;
    String artist;

    public Song1(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }

    @Override
    public String toString() {
        return "Song{" +
                "title=" + title  +
                ", artist=" + artist +
                '}';
    }
}
class MP3Player1 {
    List<Song1> songs;
    Integer currentSong;
    boolean isPlaying=false;

    public MP3Player1(List<Song1> songs) {
        this.songs = songs;
        this.currentSong=0;

    }

    public void pressPlay() {
        if (isPlaying) {
            System.out.println("Song is already playing");
        } else {
            isPlaying=true;
            System.out.println(String.format("Song %d is playing", currentSong));
        }
    }
    public void printCurrentSong(){
        System.out.println(songs.get(currentSong).toString());
    }
    public void pressStop() {
        if (isPlaying) {
            isPlaying = false;
            System.out.println(String.format("Song %d is paused", currentSong));
        } else  {
            if(currentSong!=0) {
                currentSong = 0;
                System.out.println("Songs are stopped");
            }else System.out.println("Songs are already stopped");
        }

    }

    public void pressFWD(){
        isPlaying=false;

        if(currentSong==songs.size()-1){
            currentSong=0;
        } else {
            currentSong+=1;
        }
        System.out.println("Forward...");
    }
    public void pressREW(){
        isPlaying=false;

        System.out.println("Reward...");
        if(currentSong==0){
            currentSong=songs.size()-1;
        } else {
            currentSong-=1;
        }
    }

    @Override
    public String toString() {
        return "MP3Player{" +
                "currentSong = " + currentSong +
                ", songList = " + songs +
                '}';
    }
}

public class PatternTest1 {
    public static void main(String args[]) {
        List<Song1> listSongs = new ArrayList<Song1>();
        listSongs.add(new Song1("first-title", "first-artist"));
        listSongs.add(new Song1("second-title", "second-artist"));
        listSongs.add(new Song1("third-title", "third-artist"));
        listSongs.add(new Song1("fourth-title", "fourth-artist"));
        listSongs.add(new Song1("fifth-title", "fifth-artist"));
        MP3Player1 player = new MP3Player1(listSongs);


        System.out.println(player.toString());
        System.out.println("First test");


        player.pressPlay();
        player.printCurrentSong();
        player.pressPlay();
        player.printCurrentSong();

        player.pressPlay();
        player.printCurrentSong();
        player.pressStop();
        player.printCurrentSong();

        player.pressPlay();
        player.printCurrentSong();
        player.pressFWD();
        player.printCurrentSong();

        player.pressPlay();
        player.printCurrentSong();
        player.pressREW();
        player.printCurrentSong();


        System.out.println(player.toString());
        System.out.println("Second test");


        player.pressStop();
        player.printCurrentSong();
        player.pressStop();
        player.printCurrentSong();

        player.pressStop();
        player.printCurrentSong();
        player.pressPlay();
        player.printCurrentSong();

        player.pressStop();
        player.printCurrentSong();
        player.pressFWD();
        player.printCurrentSong();

        player.pressStop();
        player.printCurrentSong();
        player.pressREW();
        player.printCurrentSong();


        System.out.println(player.toString());
        System.out.println("Third test");


        player.pressFWD();
        player.printCurrentSong();
        player.pressFWD();
        player.printCurrentSong();

        player.pressFWD();
        player.printCurrentSong();
        player.pressPlay();
        player.printCurrentSong();

        player.pressFWD();
        player.printCurrentSong();
        player.pressStop();
        player.printCurrentSong();

        player.pressFWD();
        player.printCurrentSong();
        player.pressREW();
        player.printCurrentSong();


        System.out.println(player.toString());
    }
}

//Vasiot kod ovde