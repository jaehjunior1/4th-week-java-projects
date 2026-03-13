import java.util.Scanner;

public class MusicPlayer {
    //Interface
    public interface Notification {
        void notifyUser();
    }

    //nested class
    public static class Song {
    
        private String title;

        public Song(String title) {
            this.title = title;
        }

        public String getTitle() {
            return title;
        }
    }


    public static class Player {
        
        public void play(Song song) {
            System.out.println("Playing:" + song.getTitle());
        }

        public void pause() {
            System.out.println("Music paused");
        }
    
        public void stop() {
            System.out.println("Music stopped");
        }
        public void sendNotification(Notification notification) {
            notification.notifyUser();
        }
    }
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        MusicPlayer.Song song = new MusicPlayer.Song("Qalbi fil madeenah");
        MusicPlayer.Player player = new MusicPlayer.Player();

        System.out.println("1. Play Song");
        System.out.println("2. Pause Song");
        System.out.println("3. Stop Song");

        int choice = scanner.nextInt();

        if (choice == 1) {
            player.play(song);

            player.sendNotification(new MusicPlayer.Notification() {
                public void notifyUser() {
                    System.out.println("Notification: Song started!");
                }
            });
        } else if (choice == 2) {
            player.pause();
        }else if (choice == 3) {
            player.stop();
        }

        scanner.close();
    }
}
