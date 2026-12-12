package myPractice;

import java.util.*;

public class Practice {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int productId = sc.nextInt();
		int returnQuantity = sc.nextInt();
		
		OrderItem o = new OrderItem(1, 5, 3, 10);
		ReturnRequest r = new ReturnRequest(productId, returnQuantity);
		
		
		System.out.println(processReturn(List.of(o), List.of(r)));

	}

	public static int processReturn(List<OrderItem> orderItems, List<ReturnRequest> requests) {
		Map<Integer, Integer> returns = new HashMap<>();
		int totalAmount = 0;
		
		for(ReturnRequest req:requests) {
			if(req.quantity <= 0) throw new IllegalArgumentException("Invalid Quanitity");
			returns.put(req.productId, returns.getOrDefault(req.productId, 0) + req.quantity);
		}
		
		Map<Integer, OrderItem> orders = new HashMap<>();
		for(OrderItem order:orderItems) {
			orders.put(order.productId, order);
		}
		
		for(Map.Entry<Integer, Integer> entry:returns.entrySet()) {
			if(!orders.containsKey(entry.getKey())) throw new IllegalArgumentException("Invalid Request");
			
			if(entry.getValue() +  orders.get(entry.getKey()).returnedQuantity > orders.get(entry.getKey()).purchasedQuantity) throw new IllegalArgumentException("Invalid Request");
		}
		
		for(Map.Entry<Integer, Integer> entry:returns.entrySet()) {
			OrderItem orderItem = orders.get(entry.getKey());
			orderItem.returnedQuantity += entry.getValue();
			
			totalAmount += (entry.getValue() * orderItem.unitPrice);
			
		}
		
		
		return totalAmount;
	}

}

class ReturnRequest {
	public int productId;
	public int quantity;
	
	public ReturnRequest(int productId, int quantity) {
		super();
		this.productId = productId;
		this.quantity = quantity;
	}
	
	
}

class OrderItem {
	public int productId;
	public int purchasedQuantity;
	public int returnedQuantity;
	public int unitPrice;
	
	public OrderItem(int productId, int purchasedQuantity, int returnedQuantity, int unitPrice) {
		super();
		this.productId = productId;
		this.purchasedQuantity = purchasedQuantity;
		this.returnedQuantity = returnedQuantity;
		this.unitPrice = unitPrice;
	}
	
	 
}
