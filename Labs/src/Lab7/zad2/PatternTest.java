package Lab7.zad2;

import java.util.ArrayList;
import java.util.List;

// with design pattern, correct

class Song{
    String title;
    String artist;

    public Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }

    @Override
    public String toString() {
        return "Song{" +
                "title=" + title +
                ", artist=" + artist +
                '}';
    }
}

interface State{
    void pressPlay();
    void pressStop();
    void pressFWD();
    void pressREW();
}

abstract class MP3State implements State{
    MP3Player mp3Player;

    public MP3State(MP3Player mp3Player) {
        this.mp3Player = mp3Player;
    }
}

class PlayingState extends MP3State{

    public PlayingState(MP3Player mp3Player) {
        super(mp3Player);
    }

    @Override
    public void pressPlay() {
        System.out.println("Song is already playing");
    }

    @Override
    public void pressStop() {
        System.out.println(String.format("Song %d is paused",mp3Player.currentSong));
        mp3Player.setState(new PausedState(mp3Player));
    }

    @Override
    public void pressFWD() {
        System.out.println("Forward...");
        mp3Player.nextSong();
        mp3Player.setState(new FWDState(mp3Player));
    }

    @Override
    public void pressREW() {
        System.out.println("Reward...");
        mp3Player.prevSong();
        mp3Player.setState(new FWDState(mp3Player));
    }
}

class PausedState extends MP3State{

    public PausedState(MP3Player mp3Player) {
        super(mp3Player);
    }

    @Override
    public void pressPlay() {
        System.out.println(String.format("Song %d is playing",mp3Player.currentSong));
        mp3Player.setState(new PlayingState(mp3Player));
    }

    @Override
    public void pressStop() {
        System.out.println("Songs are already stopped");
        mp3Player.reset();
    }

    @Override
    public void pressFWD() {
        System.out.println("Forward...");
        mp3Player.nextSong();
        mp3Player.setState(new FWDState(mp3Player));
    }

    @Override
    public void pressREW() {
        System.out.println("Reward...");
        mp3Player.prevSong();
        mp3Player.setState(new REWState(mp3Player));
    }
}

class FWDState extends MP3State{

    public FWDState(MP3Player mp3Player) {
        super(mp3Player);
    }

    @Override
    public void pressPlay() {
        System.out.println(String.format("Song %d is playing",mp3Player.currentSong));
        mp3Player.setState(new PlayingState(mp3Player));
    }

    @Override
    public void pressStop() {
        System.out.println("Songs are stopped");
        mp3Player.reset();
    }

    @Override
    public void pressFWD() {
        System.out.println("Forward...");
        mp3Player.nextSong();
    }

    @Override
    public void pressREW() {
        System.out.println("Reward...");
        mp3Player.prevSong();
        mp3Player.setState(new REWState(mp3Player));
    }
}

class REWState extends MP3State{

    public REWState(MP3Player mp3Player) {
        super(mp3Player);
    }

    @Override
    public void pressPlay() {
        System.out.println(String.format("Song %d is playing",mp3Player.currentSong));
        mp3Player.setState(new PlayingState(mp3Player));
    }

    @Override
    public void pressStop() {
        System.out.println("Songs are stopped");
        mp3Player.reset();
    }

    @Override
    public void pressFWD() {
        System.out.println("Forward...");
        mp3Player.nextSong();
        mp3Player.setState(new FWDState(mp3Player));
    }

    @Override
    public void pressREW() {
        System.out.println("Reward...");
        mp3Player.prevSong();
    }
}


class MP3Player implements State{
    int currentSong;
    List<Song> songList;
    State state;

    public MP3Player(List<Song> songList) {
        this.songList = songList;
        this.currentSong=0;
        state = new PausedState(this);
    }

    public void setState(State state) {
        this.state = state;
    }

    public void printCurrentSong(){
        System.out.println(songList.get(currentSong));
    }

    public void nextSong(){
        currentSong++;
        currentSong = currentSong%songList.size();
    }
    public void prevSong(){
        currentSong--;
        if(currentSong==-1) currentSong=songList.size()-1;
    }

    public void reset(){
        currentSong=0;
        state=new PausedState(this);
    }

    @Override
    public void pressPlay() {
        state.pressPlay();
    }

    @Override
    public void pressStop() {
        state.pressStop();
    }

    @Override
    public void pressFWD() {
        state.pressFWD();
    }

    @Override
    public void pressREW() {
        state.pressREW();
    }

    @Override
    public String toString() {
        return "MP3Player{" +
                "currentSong = " + currentSong +
                ", songList = " + songList +
                '}';
    }
}


public class PatternTest {
    public static void main(String args[]) {
        List<Song> listSongs = new ArrayList<Song>();
        listSongs.add(new Song("first-title", "first-artist"));
        listSongs.add(new Song("second-title", "second-artist"));
        listSongs.add(new Song("third-title", "third-artist"));
        listSongs.add(new Song("fourth-title", "fourth-artist"));
        listSongs.add(new Song("fifth-title", "fifth-artist"));
        MP3Player player = new MP3Player(listSongs);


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