package polymorphism29_12_2026_player;

import java.util.Scanner;

public class PlayerMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//audio
		AudioPlayer ap = new AudioPlayer();
		ap.acceptData(sc);
		ap.showData();
		
		//video
		VideoPlayer vp=new VideoPlayer();
		vp.acceptData(sc);
		vp.showData();
		
		sc.close();
	}

}
