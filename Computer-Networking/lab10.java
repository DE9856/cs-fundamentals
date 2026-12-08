import java.util.*;

public class LeakyBucketQueue{
	public static void main(String[] args) throws InterruptedException{
	  Scanner sc = new Scanner(System.in);
	  System.out.print("Enter the bucket size: ");
	  int maxsize = sc.nextInt();
	  int[] q = new int[maxsize];
	  int rear = 0;
	  System.out.print("\nEnter the number of packets to send: ");
	  int count = sc.nextInt();
	  for(int i=0;i<count;i++){
	    System.out.print("Enter the packet "+(i+1)+": ");
	    int packet = sc.nextInt();
	    if(rear<maxsize)
	      q[rear++] = packet;
	    else
	      System.out.println("Queue is full! Packet "+(i+1)+" is lost");
	  }
	  if(rear==0)
	    System.out.println("Queue is empty");
	  else
	    System.out.println("Leaking Packets");
	  for(int i=0;i<rear;i++){
	    Thread.sleep(500);
	    System.out.println("Leaked Packet: "+q[i]);
	  }
	}
}
