package Multithreading;

public class MyRunnable implements Runnable {
	
	public void run() {
		for(int i=0; i<5;i++) {
			System.out.println("Thread is running "+Thread.currentThread().getName());
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread t = new Thread(new MyRunnable());
		//t.setName("Automation");
		t.start();

	}

}
