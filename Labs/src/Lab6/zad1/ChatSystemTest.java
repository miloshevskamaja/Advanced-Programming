package Lab6.zad1;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;
import java.util.TreeSet;

class ChatRoom{
    String name;
    Set<String> users;

    public ChatRoom(String name) {
        this.name = name;
        users=new TreeSet<>();
    }

    public void addUser(String username){
        this.users.add(username);
    }
    public void removeUser(String username){
        this.users.remove(username);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if(users.isEmpty())
            sb.append(String.format("%s\nEMPTY\n",name));
        else{
            sb.append(String.format("%s\n",name));
            users.forEach(u->sb.append(u).append("\n"));
        }
        return sb.toString();
    }
    public boolean hasUser(String username){
        return users.contains(username);
    }
    public int numUsers(){
        return users.size();
    }

    public Set<String> getUsers() {
        return users;
    }
}

class NoSuchRoomException extends Exception{
    public NoSuchRoomException(String roomName) {
        super(roomName);
    }
}
class NoSuchUserException extends Exception{
    public NoSuchUserException(String username) {
        super(username);
    }
}
class ChatSystem{
    Map<String, ChatRoom> roomsAndUsers;
    Set<String> users;

    public ChatSystem() {
        this.roomsAndUsers=new TreeMap<>();
        this.users=new TreeSet<>();
    }
    public void addRoom(String roomName){
        if(!roomsAndUsers.containsKey(roomName))
            roomsAndUsers.put(roomName,new ChatRoom(roomName));
    }
    public void removeRoom(String roomName){
        if(roomsAndUsers.containsKey(roomName))
            roomsAndUsers.remove(roomName);
    }
    public ChatRoom getRoom(String roomName) throws NoSuchRoomException {
        if(!roomsAndUsers.containsKey(roomName))
            throw new NoSuchRoomException(roomName);
        return roomsAndUsers.get(roomName);
    }
    public void register(String userName){
        users.add(userName);
        if(!roomsAndUsers.values().isEmpty()) {
            ChatRoom lessCrowded = roomsAndUsers.values().stream().sorted(Comparator.comparing(ChatRoom::numUsers)).findFirst().get();
            lessCrowded.addUser(userName);
        }
    }
    public void registerAndJoin(String userName, String roomName){
        users.add(userName);
        if(!roomsAndUsers.containsKey(roomName))
            roomsAndUsers.put(roomName, new ChatRoom(roomName));
        roomsAndUsers.get(roomName).addUser(userName);
    }
    public void joinRoom(String userName, String roomName) throws NoSuchRoomException {
        if(!roomsAndUsers.containsKey(roomName))
            throw new NoSuchRoomException(roomName);
        roomsAndUsers.get(roomName).addUser(userName);
    }
    public void leaveRoom(String username, String roomName) throws NoSuchRoomException, NoSuchUserException {
        if(!roomsAndUsers.containsKey(roomName))
            throw new NoSuchRoomException(roomName);
        if(!users.contains(username))
            throw new NoSuchUserException(username);

        roomsAndUsers.get(roomName).removeUser(username);
    }
    public void followFriend(String username, String friend_username) throws NoSuchUserException {
        if(!users.contains(username))
            throw new NoSuchUserException(username);
        roomsAndUsers.values().stream().filter(s->s.getUsers().contains(friend_username)).forEach(i->i.addUser(username));
    }

}

public class ChatSystemTest {

    public static void main(String[] args) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException, NoSuchRoomException {
        Scanner jin = new Scanner(System.in);
        int k = jin.nextInt();
        if ( k == 0 ) {
            ChatRoom cr = new ChatRoom(jin.next());
            int n = jin.nextInt();
            for ( int i = 0 ; i < n ; ++i ) {
                k = jin.nextInt();
                if ( k == 0 ) cr.addUser(jin.next());
                if ( k == 1 ) cr.removeUser(jin.next());
                if ( k == 2 ) System.out.println(cr.hasUser(jin.next()));
            }
            System.out.println("");
            System.out.println(cr.toString());
            n = jin.nextInt();
            if ( n == 0 ) return;
            ChatRoom cr2 = new ChatRoom(jin.next());
            for ( int i = 0 ; i < n ; ++i ) {
                k = jin.nextInt();
                if ( k == 0 ) cr2.addUser(jin.next());
                if ( k == 1 ) cr2.removeUser(jin.next());
                if ( k == 2 ) cr2.hasUser(jin.next());
            }
            System.out.println(cr2.toString());
        }
        if (k == 1) {
            ChatSystem cs = new ChatSystem();
            Method mts[] = cs.getClass().getMethods();
            while (true) {
                String cmd = jin.next();
                if (cmd.equals("stop")) break;
                if (cmd.equals("print")) {
                    System.out.println(cs.getRoom(jin.next()) + "\n");
                    continue;
                }
                for (Method m : mts) {
                    if (m.getName().equals(cmd)) {
                        String[] params = new String[m.getParameterTypes().length];
                        for (int i = 0; i < params.length; ++i) params[i] = jin.next();
                        m.invoke(cs, (Object[]) params); // Explicit cast to Object[]
                    }
                }
            }
        }

    }

}