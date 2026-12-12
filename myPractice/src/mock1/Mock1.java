package mock1;

import java.util.*;

public class Mock1 {
	
	
	public static void main(String args[]) {
		Map<Integer, Integer> inventory = Map.of(
			    101, 5,
			    102, 2,
			    103, 0
			);
		
		List<OrderItem> items = List.of(
			    new OrderItem(101, 3),
			    new OrderItem(822, 4),
			    new OrderItem(103, 2),
			    new OrderItem(101, 4),
			    new OrderItem(999, 3)
			);
		
		System.out.println(processOrder(items, inventory).toString());
		
	}

	public static FulfillmentResult processOrder(List<OrderItem> items, Map<Integer, Integer> inventory) {
		// Your implementation
		
		Map<Integer, Integer> availableStock = new HashMap<>(inventory);
		List<OrderItem> readyToShip = new ArrayList<>();
		List<OrderItem> backOrder = new ArrayList<>();
		
		for(OrderItem item:items) {
			if(item.quantity <= 0) throw new IllegalArgumentException("Invalid quantity");
		}
		
		
		for(OrderItem item:items) {
			
			
			
			int aqty = availableStock.getOrDefault(item.productId, 0);
			int oqty = item.quantity;
			
			
			
			if(aqty == 0) {
				backOrder.add(new OrderItem(item.productId, oqty));
			}
			else if(oqty>aqty) {
				int rqty = oqty - aqty;
				
				
				readyToShip.add(new OrderItem(item.productId, aqty));
				
				backOrder.add(new OrderItem(item.productId, rqty));
				
				availableStock.put(item.productId, 0);
				
				
			}else {
				int rqty = aqty-oqty;
				availableStock.put(item.productId, rqty);
				readyToShip.add(new OrderItem(item.productId, oqty));
				
			}
			
			
			
		}

		return new FulfillmentResult(readyToShip, backOrder);
	}

}

class OrderItem {
	int productId;
	int quantity;

	public OrderItem(int productId, int quantity) {
		this.productId = productId;
		this.quantity = quantity;
	}
	
	@Override
	public String toString() {
		return " [productId=" + productId + ", quantity=" + quantity + "]";
	}
}

class FulfillmentResult {
	List<OrderItem> readyToShip;
	List<OrderItem> backordered;

	public FulfillmentResult(List<OrderItem> readyToShip, List<OrderItem> backordered) {
		this.readyToShip = readyToShip;
		this.backordered = backordered;
	}

	@Override
	public String toString() {
		return "FulfillmentResult [\n  readyToShip=" + readyToShip + ",\n  backordered=" + backordered + "\n]";
	}

	
	
	
	
}
