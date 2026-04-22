import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		String task;
		
		System.out.println("Welcome, would you like to (type letter): \nB: Book a Room \nM: Manage Inventory");
		task = scnr.next();
		
		//input validation check
		while (!task.equalsIgnoreCase("B") && !task.equalsIgnoreCase("M")) {
			System.out.println("I do not understand that task, try another letter:");
			task = scnr.next();
		}
		
		//manages which lab will be selected
		if (task.equalsIgnoreCase("B")) {
			startReservation(scnr);
		} else {
			startIMS(scnr);
		}
	}
	
	//Lab 1: Hotel Booking System
	//*********************************************************
	public static void startReservation(Scanner scnr) {
		String[] rooms = {"2 Queen Beds", "1 Queen Bed", "1 Queen Bed", "1 King Bed", "1 Queen Bed", "1 Queen Bed, 1 Couch"};
		String[] bookedRooms = new String[rooms.length];
		
		System.out.println("\nWelcome to our Hotel");
		bookRoom(scnr, rooms, bookedRooms);	
	}
	
	
	public static void roomManager(Scanner scnr, String[] rooms, String[] bookedRooms) {
		String task;
		
		System.out.println("\nWould you like to \nB: Book a Room \nC: Cancel Reservation \nO: Check Out");
		task = scnr.next();
		
		//input validation check
		while (!task.equalsIgnoreCase("B") && !task.equalsIgnoreCase("C") && !task.equalsIgnoreCase("O")) {
			System.out.println("I do not understand that tasks, try another letter:");
			task = scnr.next();
		}
		
		if (task.equalsIgnoreCase("B")) {
			bookRoom(scnr, rooms, bookedRooms);
		} else if (task.equalsIgnoreCase("C")) {
			cancelRoom(scnr, rooms, bookedRooms);
		} else {
			checkoutCalc(scnr, bookedRooms);
		}
	}
	
	
	public static void bookRoom(Scanner scnr, String[] rooms, String[] bookedRooms) {
		int selectedRoom;
		
		System.out.println("\nRooms available: ");
		
		//Iterates through rooms array to display available
		for (int i = 0; i < rooms.length; ++i) {
			if (rooms[i] != null) {
				System.out.println((i + 1) + ": " + rooms[i]);
			} else {
				System.out.println((i + 1) + ": Unavailible");
			}
		}

		System.out.print("\nBook a room by typing an available number: ");
		selectedRoom = intValidator(scnr);
		
		//input validation check
		while(selectedRoom < 0 || selectedRoom > rooms.length || rooms[selectedRoom - 1] == null) {
			System.out.print("That room can not be booked, please type an available number: ");
			selectedRoom = intValidator(scnr);
		}
		
		--selectedRoom;
		System.out.println("-------------------------------");
		System.out.println("You booked a room with " + rooms[selectedRoom]);
		
		//Adds strings from room array to booked array then sets room index to null
		bookedRooms[selectedRoom] = rooms[selectedRoom];
		rooms[selectedRoom] = null;
		System.out.println("-------------------------------");
		
		roomManager(scnr, rooms, bookedRooms);
	}
	
	public static void cancelRoom(Scanner scnr, String[] rooms, String[] bookedRooms) {
		int selectedRoom;
		
		System.out.println("\nRooms Booked: ");
		
		//Iterates through booked rooms array to display available
		for (int i = 0; i < bookedRooms.length; ++i) {
			if (bookedRooms[i] != null) {
				System.out.println((i + 1) + ": " + bookedRooms[i]);
			} else {
				System.out.println((i + 1) + ": Unavailible");
			}
		}	
		
		System.out.print("\nCancel a reservation a room by typing an available number: ");
		selectedRoom = intValidator(scnr);
		
		//input validation check
		while(selectedRoom < 0 || selectedRoom > bookedRooms.length || bookedRooms[selectedRoom - 1] == null) {
			System.out.print("That room can not be cancelled, please type an available number: ");
			selectedRoom = intValidator(scnr);
		}
		
		--selectedRoom;
		System.out.println("-------------------------------");
		System.out.println("You cancelled your reservation with " + bookedRooms[selectedRoom]);
		
		//Adds strings from booked array to room array then sets booked index to null
		rooms[selectedRoom] = bookedRooms[selectedRoom];
		bookedRooms[selectedRoom] = null;
		System.out.println("-------------------------------");
		
		roomManager(scnr, rooms, bookedRooms);
	}
	
	public static void checkoutCalc(Scanner scnr, String[] bookedRooms) {
		Boolean hasMembership = false;
		Boolean isSenior = false;
		Boolean isStudent = false;
		String userInput;
		String totalFormat = "%-15s %1s %-10.2f%n";
		int totalRooms = 0;
		double totalPrice;
		double discount = 0.00;
		
		//Counts booked rooms
		for (int i = 0; i < bookedRooms.length; ++i) {
			if (bookedRooms[i] != null) {
				++totalRooms;
			}
		}	
		
		//Asking user for discounts
		System.out.println("\nBefore we calculate your total costs please, answer a few questions for discounts.");
		System.out.println("Are you a hotel member? \nY: Yes \nN: No");
		userInput = scnr.next();
		//input validation check
		while (!userInput.equalsIgnoreCase("Y") && !userInput.equalsIgnoreCase("N")) {
			System.out.println("I do not understand that task, try another letter:");
			userInput = scnr.next();
		}
		
		hasMembership = userInput.equalsIgnoreCase("Y");
		
		System.out.println("Are you a senior citizen? \nY: Yes \nN: No");
		userInput = scnr.next();
		//input validation check
		while (!userInput.equalsIgnoreCase("Y") && !userInput.equalsIgnoreCase("N")) {
			System.out.println("I do not understand that task, try another letter:");
			userInput = scnr.next();
		}
		isSenior = userInput.equalsIgnoreCase("Y");
		
		System.out.println("Are you a student? \nY: Yes \nN: No");
		userInput = scnr.next();
		//input validation check
		while (!userInput.equalsIgnoreCase("Y") && !userInput.equalsIgnoreCase("N")) {
			System.out.println("I do not understand that task, try another letter:");
			userInput = scnr.next();
		}
		isStudent = userInput.equalsIgnoreCase("Y");
		
		//Calculating discount
		if (hasMembership || isSenior || isStudent) {
			discount = hasMembership ? discount + 0.10: discount + 0;
			discount = isSenior ? discount + 0.05: discount + 0;
			discount = isStudent ? discount + 0.05: discount + 0;
			System.out.printf("\nCongrats, you qualify for a %.2f%% discount.", (discount * 100));
		}
		
		totalPrice = totalRooms * 90.50;
		discount = discount * totalPrice;
		
		System.out.println("\nYour Total Bill for " + totalRooms + " rooms is a follows:\n");
		System.out.printf("%-15s %1s %-10s%n", "", "", "Amount");
		System.out.println("------------------------------");
		System.out.printf(totalFormat, "Cost", "$", totalPrice);
		System.out.printf(totalFormat, "Discount", "$", discount);
		System.out.printf(totalFormat, "Total", "$", (totalPrice - discount));
		System.out.println("------------------------------");
		System.out.println("Thank you for your stay.");
	}
	//*********************************************************
	
	
	
	//Lab 2: Inventory Management System
	//*********************************************************
	
	public static void startIMS(Scanner scnr) {
		String[] products = {"Cheese", "Milk", "Eggs", "Rice", "Pasta", "Pickles"};
		int[] qty = {12, 6, 9, 10, 4, 15};
		double[] prices = {3.99, 7.66, 2.50, 9.44, 2.33, 8.99};
		
		System.out.println("\nWelcome to the Inventory System Manager");
		inventoryManager(scnr, products, qty, prices);	
	}
	
	public static void inventoryManager(Scanner scnr, String[] products, int[] qty, double[] prices) {
		String task;
		
		displayInventory(products, qty, prices);					
		System.out.println("\nWould you like to: \nA: Add New Item \nU: Update Stock \nX: Close Manager");
		task = scnr.next();
		
		//input validation check
		while (!task.equalsIgnoreCase("A") && !task.equalsIgnoreCase("U") && !task.equalsIgnoreCase("X")) {
			System.out.println("I do not understand that tasks, try another letter:");
			task = scnr.next();
		}
		
		if (task.equalsIgnoreCase("A")) {
			addItem(scnr, products, qty, prices);
//			System.out.println("inventory");
		} else if (task.equalsIgnoreCase("U")) {
			updateItem(scnr, products, qty, prices);
//			System.out.println("update");
		} else {
			System.out.println("\n------------------------------");
			System.out.println("The Inventory System Manager is now closed.");
		}
	}
	
	public static void displayInventory(String[] products, int[] qty, double[] prices) {
		String lowProducts[] = new String[products.length];
		int lowCount = 0;
		
		//Bubble sort by Quantity
		for (int i = 0; i < qty.length - 1; ++i) {
			for (int j = 0; j < qty.length - 1 - i; ++j) {
				if (qty[j] > qty[j + 1]) {
					int tempQty = qty[j];
					String tempProducts = products[j];
					double tempPrices = prices[j];
					
					qty[j] = qty[j + 1];
					products[j] = products[j + 1];
					prices[j] = prices[j + 1];
					
					qty[j + 1] = tempQty;
					products[j + 1] = tempProducts;
					prices[j + 1] = tempPrices;
				}
			}
		}
		
		
		System.out.println("\nProduct Inventory (Sorted by Quantity): ");
		System.out.println("------------------------------");
		System.out.printf("%-3s %-10s %-10s %-10s%n", "#", "Product", "Price", "Quantity");
		System.out.println("------------------------------");
		
		//Iterates through rooms array to display available
		for (int i = 0; i < products.length; ++i) {
			System.out.printf("%3s %-10s %1s %-8.2f %-8d%n", (i + 1 + ": "), products[i], "$", prices[i], qty[i]);
			if (qty[i] < 5) {
				lowProducts[i] = "low";
				++lowCount;
			}
		}
		System.out.println("------------------------------");
		
		//Checks for low count items
		if (lowCount > 0) {
			System.out.print("Low Quantity, please restock these items: ");
			for (int i = 0; i < lowProducts.length; ++i) {
				if (lowProducts[i] != null && lowProducts[i].equals("low")) {
					System.out.print(products[i] + ", ");
				}
			}
			System.out.println("\n------------------------------");
		}
	}
	
	public static void addItem(Scanner scnr, String[] products, int[] qty, double[] prices) {
		String[] newProductsArray = new String[products.length + 1];
		int[] newQtyArray = new int[qty.length + 1];
		double[] newPricesArray = new double[prices.length + 1];
		String newProduct;
		int newQty;
		double newPrice;
		
		
		System.out.print("\nEnter new product name(max: 9 chars): ");
		newProduct = scnr.next();
		
		//input validation check
		while(newProduct.length() > 9 ) {
			System.out.print("Please use a shorter product name: ");
			newProduct = scnr.next();
		}
		
		System.out.print("\nEnter new product price(max: 1000.00, min: 0.01): ");
		newPrice = doubleValidator(scnr);
		
		//input validation check
		while(newPrice < 0.01 ||  newPrice > 1000.00) {
			System.out.print("Please enter a price within range: ");
			newPrice = doubleValidator(scnr);
		}
		
		System.out.print("\nEnter new product quantity(max: 100, min: 1): ");
		newQty = intValidator(scnr);
		
		//input validation check
		while(newQty < 1 ||  newQty > 99) {
			System.out.print("Please enter a quantity within range: ");
			newQty = intValidator(scnr);
		}
		
		
		//Copies and then Adds new items to end of New Array 	
		for (int i = 0; i < products.length; ++i) {
			newProductsArray[i] = products[i];
		}
		newProductsArray[products.length] = newProduct;
		
		for (int i = 0; i < qty.length; ++i) {
			newQtyArray[i] = qty[i];
		}
		newQtyArray[qty.length] = newQty;
		
		for (int i = 0; i < prices.length; ++i) {
			newPricesArray[i] = prices[i];
		}
		newPricesArray[prices.length] = newPrice;
		
		
		inventoryManager(scnr, newProductsArray, newQtyArray, newPricesArray);	
	}
	
	public static void updateItem(Scanner scnr, String[] products, int[] qty, double[] prices) {
		int itemNum;
		int newQty;
		
		System.out.print("\nType a product by its item # to update stock: ");
		itemNum = intValidator(scnr);
		
		//input validation check
		while(itemNum < 0 || itemNum > products.length || products[itemNum - 1] == null) {
			System.out.print("That item can not be found, please type another number: ");
			itemNum = intValidator(scnr);
		}

		--itemNum;
		System.out.println("-------------------------------");
		System.out.print("You selected the product " + products[itemNum] + ", enter a new stock amount(max: 100, min: 1): ");
		newQty = intValidator(scnr);
		
		//input validation check
		while(newQty < 1 ||  newQty > 99) {
			System.out.print("Please enter a quantity within range: ");
			newQty = intValidator(scnr);
		}
		
		qty[itemNum] = newQty;
		System.out.println("You successfully updated " + products[itemNum] + " to a quantity of " + qty[itemNum]);
		System.out.println("-------------------------------");
		inventoryManager(scnr, products, qty, prices);	
	}
	//*********************************************************
	
	
	
	//Shared Methods
	//*********************************************************
	
	//Needed to prevent crash if input is not an integer
	public static int intValidator(Scanner scnr) {
		int value;
		
		if (scnr.hasNextInt()) {
			value = scnr.nextInt();
		} else {
			scnr.next();
			value = -1;
		}
		
		return value;
	}
	
	//Needed to prevent crash if input is not an double
	public static double doubleValidator(Scanner scnr) {
		double value;
		
		if (scnr.hasNextDouble()) {
			value = scnr.nextDouble();
		} else {
			scnr.next();
			value = -1;
		}
		
		return value;
	}
	//*********************************************************
}