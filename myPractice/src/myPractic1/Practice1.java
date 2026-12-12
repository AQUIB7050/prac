package myPractic1;

import java.util.*;

public class Practice1 {

	public List<Integer> getTopSellingProducts(List<OrderItem> items, int k) {
		
		HashMap<Integer, Integer> orders = new HashMap<>();
		
		for(OrderItem order:items) {
			if(order.quantity <= 0) throw new IllegalArgumentException("Invalid Product Quantity");
			
			orders.put(order.productId, orders.getOrDefault(order.productId, 0) + order.quantity);
		}
		
		if(k < 1 || k > orders.size()) throw new IllegalArgumentException("Invalid K Asked");
		
		
		PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>((a, b) -> (b.getValue().compareTo(a.getValue()) == 0 ? a.getKey() - b.getKey() : b.getValue() - a.getValue()));
		
		
		for(Map.Entry<Integer, Integer> entry:orders.entrySet()) {
			pq.add(entry);
		}
		
		List<Integer> ans = new ArrayList<>();
		
		while(k-->0) {
			ans.add(pq.poll().getKey());
		}
		return ans;
	}

}

class OrderItem {
	public int productId;
	public int quantity;
}
