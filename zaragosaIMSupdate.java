			
			import java.util.*;
			import java.io.*;
 import java.time.LocalDateTime;
			import java.time.format.DateTimeFormatter;
			//import javax.swing.*; sunod pag mag topic nami sa GUI
			
			public class zaragosaIMSupdate {
			static Scanner scan = new Scanner (System.in);
			static Scanner fix = new Scanner (System.in);
	
			
			static ArrayList<String> customers = new ArrayList<String>();
			static ArrayList<String> stocks = new ArrayList<String>();
			static ArrayList<Integer> quantity = new ArrayList<Integer>();
			static ArrayList<Double> price = new ArrayList<Double>();
			
			static ArrayList<Integer> howmany = new ArrayList<Integer>();
			static ArrayList<Double> multi = new ArrayList<Double>();
		
			 static ArrayList<Integer> statistic = new ArrayList<Integer>();
		
			
			static int demand1 = 0, demand2 = 0, demand = 0, demand3 = 0;
			static int sum = 0, add, kaubanniadd, sum1 =0, adding99;
			static byte numofcustomers = 0;
			
			static int i = 0;
			static int choices =0;
			static int  howmany1=0, howmany2=0, howmany3 =0, adding=0, fixme  =0 ;
			static double total=0, total1=0, total2=0, total3 = 0, updatetotal1=0, updatetotal2 = 0, updatetotal3 = 0
			,d=0,e=0, total98 , update3 = 0;
			static int totalhowmany =0, update1 = 0, update2 = 0, 
			otherupdate1=0,otherupdate2=0,otherupdate3=0,otherupdate4=0, otherupdate5=0; 
			static String name = "", filename = "", filename1 = "";
			
			
			public static void main(String[] args) {
				customers.add("Bada_Lee");
				stocks.add("Phone");
				quantity.add(100);
				price.add(8000.00);
				howmany.add(0);
				multi.add(0.0);
				statistic.add(demand);
			
			
			
//				String [] admin = {"Admin1234"};
//			loop99: while(true) {
//			System.out.println("Enter login: ");
//			name = scan.nextLine();
			
			
//			if (name.equals(admin[0])) {
				System.out.println("\u001B[33mINVENTORY MANAGEMNT SYSTEM\u001B[0m");
			loop: while (true) {
			
			System.out.print("\u001B[33m[1]\u001B[0mIntervention Level\n\u001B[33m[2]\u001B[0mSales\n\u001B[33m[3]\u001B[0mOrder\n"
					+ "\u001B[33m[4]\u001B[0mDeliveries\n\u001B[33m[5]\u001B[0mStock Replenishment\n\u001B[33m[6]\u001B[0mInventory Record\n\u001B[31m[99]\u001B[0mExit\n");
			System.out.print(">> ");
			int select = scan.nextInt();
			
			switch (select) {
			
			case 1:
			one();
			break;
			
			case 2:
			two();
			break;
			
			case 3:
			three();
			break;
			
			case 4:
			four();
			break;
			
			case 5:
			five();
			break;
			
			case 6:
			six();
			break;
			
			case 99:
			exit();
//			if (select == 99) {
//				break loop99;
//			}
			break loop;
			default:
			System.out.println("Invalid Input");
			break;
			}
			}
			scan.close();
//			} else {
//				System.out.println("Wrong Username");
			}
//			}
//			}
			public static void one () {
				System.out.println("INTERVENTION LEVEL>>>>");
				System.out.println("----------------\t----------------");
				System.out.println("\033[0;1mIN STOCK\t\t\033[0;1mOUT OF STOCK");
				System.out.println("\n________________\t________________");
				System.out.println("Items\tQuantity\tItems\tQuantity");
				System.out.println("----------------\t----------------");
				for (i = 0;i < quantity.size(); i++) {
				if (quantity.get(i) > 0)
				System.out.println("\u001B[32m"+stocks.get(i)+"\t"+quantity.get(i)+"\u001B[0m");
				if (quantity.get(i) <= 0)
				System.out.println("\t\t\t"+"\u001B[31m"+stocks.get(i)+"\t"+quantity.get(i)+"\u001B[0m");
			
				}
				System.out.println("----------------\t----------------");
				System.out.println("Press [000] to reorder quanity [99]Exit");
				
				int press = scan.nextInt();
				if (press == 000) {
				
				System.out.println("----------------");
				
				for (i=0;i<stocks.size();i++) {
				System.out.println("("+i+") "+stocks.get(i));
				
				}
				System.out.println("----------------");
				
				loop2: while (true) {
				System.out.println("Pick items to add quantity [99]Exit");
				 add = scan.nextByte();
				kaubanniadd = add;
				if (add == 99) {
					break loop2;
				}
				System.out.println("How many "+stocks.get(add)+" items? ");
				adding = scan.nextInt();
				int updated_stocks = quantity.get(add) + adding;
				quantity.set(add, updated_stocks);
				
				
			    filename1 = "Inventory record.txt";
				try {
					FileWriter writer = new FileWriter (filename1, true);
				
					adding99 = adding;
					
					
					if (add == kaubanniadd) {
						DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MM-dd-yyyy | HH:mm");
						LocalDateTime now = LocalDateTime.now();
						String timestamp = dtf.format(now);
						writer.write(timestamp+"-------------------------------------------");
						writer.write(adding99+" items of "+stocks.get(kaubanniadd)+" is added in Stocks");
						writer.write("-------------------------------------------\n");
					} else {
						break loop2;
					}
					writer.close();
						} catch (IOException e) {
					e.printStackTrace();
				}
				}
				}
				
			}
			public static void two () {
				
				System.out.println("SALES>>>>");
				System.out.println("------------------------------------------------");
				System.out.println("Items\t|\tPrice\t\t Sold");
				System.out.println("________________________________________________");
				for (i=0;i<howmany.size();i++) {
				System.out.printf("%s\t|\t%,.1f\t\t  %d%n",stocks.get(i),price.get(i),statistic.get(i));
				
				}
				 
				System.out.println("------------------------------------------------");
			}
			public static void three() {
				
				System.out.println("ORDER>>>>");
				System.out.println("-------------------------------------------");
				System.out.println("Id  CUSTOMERS");
				System.out.println("-------------------------------------------");
				for (i=0;i<customers.size();i++) {
				System.out.println("("+i+") "+customers.get(i));
				}
				System.out.println("-------------------------------------------");
				System.out.println("Enter id number for Customer name: ");
				numofcustomers = scan.nextByte();
				System.out.println("Customer name: "+customers.get(numofcustomers));
				System.out.println("-------------------------------------------");
				System.out.println("Id  Items\t|\tPrice");
				System.out.println("___________________________________________");
				for (i=0;i<stocks.size();i++) {
				System.out.println("("+i+") "+String.format("%s\t|\t%,.2f",stocks.get(i),price.get(i)));
				}
				System.out.println("-------------------------------------------");
				
				loop1: while (true) {
				System.out.println("Enter id no. Pick Items [99]Exit");
				choices = scan.nextInt();
				
				if (choices < price.size()) {
				if (quantity.get(choices) != 0) {
				System.out.println("How many "+stocks.get(choices)+" items? ");
				howmany1 = scan.nextInt();
				
				int updated_stocks = quantity.get(choices) - howmany1;
				quantity.set(choices, updated_stocks);
				howmany.set(choices, howmany1);
					
					demand = statistic.get(choices);
					demand += howmany.get(choices);
					statistic.set(choices, demand);
					total = price.get(choices) * howmany1;
				multi.set(choices, total);
					demand = 0;
					
				} else {
				System.out.println("\u001B[33m"+"[The Item is out of stock!]"+"\u001B[0m "); 
				}
				
				
				} else if (choices == 99) {
					System.out.println("-------------------------------------------");
					for(i = 0; i < stocks.size();i++)
				System.out.printf("%s\t%d\t%,.2f%n",stocks.get(i),howmany.get(i),multi.get(i));
				
					for(int totaltotal: howmany) 
						sum+=totaltotal;
				        totalhowmany = sum;
				        sum = sum - sum;
				    for(double totaltotal1: multi) 
						sum1+=totaltotal1;
					    total98 = sum1;
					    sum1 = sum1 - sum1;
			 
				System.out.println("-------------------------------------------");
				
				System.out.printf("Total\t%d\t%,.2f%n",totalhowmany,total98);
				System.out.println("-------------------------------------------");
				//Updating the numbers to avoid conflict when read before terminated
				
						
				/////////////////////////////////////////////////////////////
				
				
				
				break loop1;
				} else {
				System.out.println("Invalid Input. Try again");
				}
				}
				filename = "Delivery History.txt";
				
				try {
				
					
					ArrayList<Integer> b = new ArrayList<Integer>(howmany);
					ArrayList<Double> c = new ArrayList<Double>(multi);
				    d = totalhowmany;
				    e = total98;
				    for(int j=0;j<howmany.size();j++) {
						howmany.set(j, 0);
						multi.set(j, 0.0);
				    }
				   
						totalhowmany = totalhowmany - totalhowmany;
						total98 = total98 - total98;
				FileWriter writer = new FileWriter (filename,true);
				writer.write("------------------------------------------------------------------------\n");
				DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MM-dd-yyyy | HH:mm");
				LocalDateTime now = LocalDateTime.now();
				String timestamp = dtf.format(now);
				
				writer.write("Customer Name\t\tDate/Time\n");
				writer.write("________________________________________________________________________\n");
				writer.write(customers.get(numofcustomers)+"\t\t"+timestamp);
				writer.write("\n------------------------------------------------------------------------\n");
				writer.write("Items\t\tPrice\n");
				writer.write("------------------------------------------------------------------------\n");
				for(i = 0; i < stocks.size();i++) {
				writer.write(String.format("%s\t%d\t%,.2f%n",stocks.get(i),(int)b.get(i),c.get(i)));
				}
				
				writer.write("------------------------------------------------------------------------\n");
				writer.write(String.format("Total\t%d\t%,.2f%n",(int)d,e));
				writer.write("------------------------------------------------------------------------\n");
				writer.write(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>\n");
				writer.write("::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::\n");
				writer.write("------------------------------------------------------------------------\n");
				writer.write("::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::\n");
				writer.write(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>\n");
				
				for(i = 0; i < stocks.size()-1;i++)
				b.set(i,0);
				c.set(i,0.0);
				d = d-d;
				e = e-e;
				
				writer.close();
				    
				} catch (IOException e) {
					System.out.println("\n\u001B[90mNo data\n\u001B[0m");
			
				
				}
			}
		
			public static void four () {
				System.out.println("DELIVERIES>>>>");
				
				try {
				BufferedReader reader = new BufferedReader (new FileReader (filename));
				String line;
				while((line = reader.readLine()) != null) {
				System.out.println(line);
				}
				reader.close();
				} catch (IOException e) {
					System.out.println("\n\u001B[90m\t\t\t\t\t\t\t\t\t\t\t\t-- No data --\n\u001B[0m");
				
				}
			}
			public static void five() {
				System.out.println("STOCK REPLENISHMENT>>>>\n-------------------------------------------\n[Id][Stocks]    [Price]");
				System.out.println("-------------------------------------------");
				for (i=0;i<stocks.size();i++) {
				System.out.println("\u001B[33m("+i+") \u001B[33m[x]\u001B[0m"+String.format("%s\t\u001B[33m[x]\u001B[0m%,.2f",stocks.get(i),price.get(i)));
				}
				System.out.println("-------------------------------------------\n[Id][Customers]");
				System.out.println("-------------------------------------------");
				for (i=0;i<customers.size();i++) {
					System.out.println("\u001B[33m("+i+") \u001B[33m[x]\u001B[0m"+customers.get(i));
					}
				System.out.println("-------------------------------------------");
				
				loop4: while(true) {
				System.out.println("[s]Stocks & Price [c]Customers [x]Exit");
				char characters = scan.next().charAt(0);
				
				switch(characters) {
				
				case 's':
			
				loop5: while(true) {
					System.out.println("[1]Add [2]Remove [3]Replace  [9]Exit");
					byte rep2 = fix.nextByte();
					if (rep2 == 9)
						break loop5;
					
					switch(rep2) {
					case 1:
						System.out.println("-------------------------------------------");
						for (i=0;i<stocks.size();i++) {
				System.out.println("\u001B[33m("+i+") \u001B[33m[x]\u001B[0m"+String.format("%s\t\u001B[33m[x]\u001B[0m%,.2f",stocks.get(i),price.get(i)));
				}
						System.out.println("-------------------------------------------");
						System.out.println("Enter name to Add Items");
						String add2 = scan.next();
						stocks.add(add2);
						quantity.add(0);
						System.out.println("Enter number to Add Price");
						double add1 = scan.nextInt();
						price.add(add1);
						howmany.add(0);
						multi.add(0.0);
						statistic.add(demand);
						
						break;
					case 2:
						System.out.println("-------------------------------------------");
						for (i=0;i<stocks.size();i++) {
				System.out.println("\u001B[33m("+i+") \u001B[33m[x]\u001B[0m"+String.format("%s\t\u001B[33m[x]\u001B[0m%,.2f",stocks.get(i),price.get(i)));
				}
						System.out.println("-------------------------------------------");
						System.out.println("Pick id number to Remove Items & Price");
						byte remove2 = scan.nextByte();
						stocks.remove(remove2);
						price.remove(remove2);
						howmany.remove(remove2);
						multi.remove(remove2);
						statistic.add((int)remove2);
						break;
					case 3:
						System.out.println("-------------------------------------------");
						for (i=0;i<stocks.size();i++) {
				System.out.println("\u001B[33m("+i+") \u001B[33m[x]\u001B[0m"+String.format("%s\t\u001B[33m[x]\u001B[0m%,.2f",stocks.get(i),price.get(i)));
				}
						System.out.println("-------------------------------------------");
						System.out.println("What Items to replace?");
						int replacenum2 = scan.nextInt();
						System.out.println("Enter name Change Item name");
						String replace2 = scan.next();
						stocks.set(replacenum2, replace2);
						System.out.println("What id number to replace?");
						int replacenum1 = scan.nextInt();
						System.out.println("Change Price");
						double replace1 = scan.nextInt();
						price.set(replacenum1, replace1);
						
						break;
					case 9:
						break loop5;
						default:
							System.out.println("Invalid Input!");
							break;
					}
					}
					break;
				case 'c':
					
					loop7: while(true) {
					System.out.println("[1]Add [2]Remove [3]Replace  [9]Exit");
					byte edit = fix.nextByte();
					if(edit == 9) 
						break loop7;
					 
					switch(edit) {
					case 1:
						System.out.println("-------------------------------------------");
						for (i=0;i<customers.size();i++) {
					System.out.println("\u001B[33m("+i+") \u001B[33m[x]\u001B[0m"+customers.get(i));
					}
						System.out.println("-------------------------------------------");
						System.out.println("What name to add in customers?");
						String customer = scan.next();
						customers.add(customer);
						
						break;
					case 2:
						System.out.println("-------------------------------------------");
						for (i=0;i<customers.size();i++) {
					System.out.println("\u001B[33m("+i+") \u001B[33m[x]\u001B[0m"+customers.get(i));
					}
						System.out.println("-------------------------------------------");
						System.out.println("What id number to Remove in the customers");
						byte remove = scan.nextByte();
						customers.remove(remove);
						break;
					case 3:
						System.out.println("-------------------------------------------");
						for (i=0;i<customers.size();i++) {
					System.out.println("\u001B[33m("+i+") \u001B[33m[x]\u001B[0m"+customers.get(i));
					}
						System.out.println("-------------------------------------------");
						System.out.println("Enter name to replace");
						String replace = scan.next();
						System.out.println("What id number to replace for "+replace+"?");
						byte replacenum = scan.nextByte();
						customers.set(replacenum, replace);
						break;
						default:
						System.out.println("Invalid Input!");
						break;
					}
					}
					break;
				
				case 'x':
				System.out.println("UPDATED REPLENISHMENT>>>>");
				System.out.println("------------------------------");
				for (i=0;i<stocks.size();i++) {
				System.out.println("("+i+") "+String.format("%s\t%,.2f",stocks.get(i),price.get(i)));
				}
				System.out.println("------------------------------");
				System.out.println("::::::::::::::::::::::::::::::");
				System.out.println("------------------------------");
				for (i=0;i<customers.size();i++) {
					System.out.println("("+i+") "+customers.get(i));
					}
				System.out.println("------------------------------");
				break loop4;
				
				default:
				System.out.println("Invalid Input!");
				break;
				}
				}
			}
			public static void six() {
				System.out.println("INVENTORY RECORD>>>>");
				System.out.println("__________________________________________________________________________________"
						+ "_____________________________________________________________________________________________________________\n");
				try {
					BufferedReader reader = new BufferedReader (new FileReader(filename1));
					String line;
					while((line = reader.readLine()) != null) {
						System.out.println(line);
					}
					reader.close();
				} catch (Exception e) {
					System.out.println("\n\u001B[90m\t\t\t\t\t\t\t\t\t\t\t\t-- No data --\n\u001B[0m");
				}
			}
				
			public static void exit() {
				System.out.println("\u001B[33m"+"===<[Exit Inventory Management system[x]>==="
						+ ""+"\u001B[0m");
			}
		
			}