//Develop a program to implement a sliding window protocol in the datalink layer
  
import java.util.*;
class Frame{
  int seqnum;
  Frame(int seqnum){
    this.seqnum = seqnum;
  }
}

class Sender{
  int windowsize, nextseqnum=0;
  List<Frame> window = new ArrayList<>();
  
  Sender(int windowsize){
    this.windowsize = windowsize;
  }
  
  void sendFrames(){
    System.out.println("Sending frames in the current window: ");
    for(int i=0;i<windowsize;i++){
      Frame f = new Frame(nextseqnum++);
      window.add(f);
      System.out.println("Sending frame with sequence number: "+f.seqnum);
    }
  }
  
  void receiveAck(int ackseqnum){
    System.out.println("Received Ack for frame: "+ackseqnum);
    window.removeIf(f->f.seqnum<=ackseqnum);
  }
  
  void resendFrames(){
    System.out.println("Resending Frames: ");
    for(Frame f: window){
      System.out.println("Resending Frame with sequence number: "+f.seqnum);
    }
  }
}
  
class Receiver{
  int expectedseqnum=0;
  
  void receiveFrames(List<Frame> frames){
    for(Frame f:frames){
      if(f.seqnum==expectedseqnum){
        System.out.println("Received Frame with sequence number: "+f.seqnum);
        expectedseqnum++;
      }
      else{
        System.out.println("Frame out of order");
        break;
      }
    }
  }
    
  int sendAck(){
    System.out.println("Sending Ack for sequence number: "+(expectedseqnum-1));
    return expectedseqnum-1;
  }
}


class SlidingWindowProtocol{
  public static void main(String[] args){
    Sender s = new Sender(4);
    Receiver r = new Receiver();
    
    s.sendFrames();
    r.receiveFrames(new ArrayList<>(s.window));
    s.receiveAck(r.sendAck());
    
    System.out.println("Simulating frame loss, resending unackowledged frames...");
    s.resendFrames();
  }
}
