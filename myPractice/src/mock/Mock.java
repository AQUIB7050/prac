package mock;

import java.util.*;
import java.util.stream.Collectors;

public class Mock {
	
	
	public static void main(String args[]) {
		
		List<DeliveryWindow> windows = List.of(new DeliveryWindow(540, 630), new DeliveryWindow(600, 660), new DeliveryWindow(720, 780), new DeliveryWindow(780, 840));
		windows = List.of(new DeliveryWindow(100, 400),new DeliveryWindow(150, 200));
		System.out.println(mergeWindows(windows).toString());
	}

	public static List<DeliveryWindow> mergeWindows(List<DeliveryWindow> windows) {
		
		
		// Your implementation
		
		List<DeliveryWindow> ans = new ArrayList<>();
		if(windows == null) return ans;
		if(windows.size() == 0) return ans;
		
		List<DeliveryWindow> list = windows.stream().sorted(Comparator.comparingInt(w->w.start)).collect(Collectors.toList());
		
		DeliveryWindow lastWindow = new DeliveryWindow(list.get(0).start, list.get(0).end);
		
		for(int i=1; i<list.size(); i++) {
			DeliveryWindow currentWindow = new DeliveryWindow(list.get(i).start, list.get(i).end);
			
			if(lastWindow.end < currentWindow.start) {
		
				ans.add(new DeliveryWindow(lastWindow.start, lastWindow.end));
				lastWindow.start = currentWindow.start;
			}
			
			
			
			
			lastWindow.end = Math.max(currentWindow.end, lastWindow.end);
			
			
		}
		
		ans.add(new DeliveryWindow(lastWindow.start, lastWindow.end));
		
		
		
		return ans;
	}

}

class DeliveryWindow {
	public int start;
	public int end;

	public DeliveryWindow(int start, int end) {
		this.start = start;
		this.end = end;
	}

	@Override
	public String toString() {
		return "DeliveryWindow [start=" + start + ", end=" + end + "]";
	}
	
	
}