import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) throws AlertException {
		
		ArrayList<Message> messages = new ArrayList<>();

	        messages.add(new BoardMessage("nizan", "Meeting at 10am", new Date(), BoardMessage.Priority.REGULAR, "General"));
	        messages.add(new BoardMessage("talia", "Pool closed next week", new Date(), BoardMessage.Priority.URGENT, "Facilities"));

	        messages.add(new EmailMessage("maayan", "Project attached", new Date(), "Project Submission", null));
	        messages.add(new EmailMessage("elad", "Invoice for October attached", new Date(), "Invoice October", null));

	        messages.add(new DisasterAlert("911", "Flood warning "));
	        messages.add(new DisasterAlert("911", "Earthquake warning "));	       
	           
	            Scanner scanner = new Scanner(System.in);
	          
	            int choice=99;
	         	   
	        	   while (choice!=0) {
	                   System.out.println("\n--- Menu ---");
	                   System.out.println("1. add message");
	                   System.out.println("2. delete message");
	                   System.out.println("3. print all messages");
	                   System.out.println("4. search word in all messages");
	                   System.out.println("5. print all digital messages");
	                   System.out.println("6. print all the alerts");
	                   System.out.println("0. Exit");
	                   System.out.print("Enter your choice: ");
	                   	                   
	                choice = scanner.nextInt();

	        	   switch (choice) {
               
	        	   case 1:
	        		    System.out.println("\n--- Choose Message Type ---");
	        		    System.out.println("1. EmailMessage");
	        		    System.out.println("2. BoardMessage");
	        		    System.out.println("3. DisasterAlert");
	        		    System.out.println("0. Back");

	        		    System.out.print("Enter your choice: ");
	        		    int type = scanner.nextInt();
	        		    scanner.nextLine(); 

	        		    switch (type) {

	        		    case 1: 
	        		        System.out.print("Enter sender: ");
	        		        String es = scanner.nextLine();

	        		        System.out.print("Enter content: ");
	        		        String ec = scanner.nextLine();

	        		        System.out.print("Enter subject: ");
	        		        String sub = scanner.nextLine();

	        		        EmailMessage email = new EmailMessage(es, ec, sub);

	        		        System.out.print("Add attachments? (y/n): ");
	        		        String addAtt = scanner.nextLine().trim().toLowerCase();

	        		        while (addAtt.equals("y")) {

	        		            System.out.print("Enter file name: ");
	        		            String fname = scanner.nextLine();

	        		            System.out.print("Enter file type: ");
	        		            String ftype = scanner.nextLine();

	        		            System.out.print("Enter file size: ");
	        		            long fsize = scanner.nextLong();
	        		            scanner.nextLine();

	        		            File file = new File(fname, ftype, fsize);
	        		            email.addAttachment(file);

	        		            System.out.print("Add another file? (y/n): ");
	        		            addAtt = scanner.nextLine().trim().toLowerCase();
	        		        }

	        		        messages.add(email);
	        		        System.out.println("EmailMessage added.");
	        		        break;


	        		        case 2: 
	        		            System.out.print("Enter sender: ");
	        		            String bs = scanner.nextLine();

	        		            System.out.print("Enter content: ");
	        		            String bc = scanner.nextLine();

	        		            System.out.print("Enter board name: ");
	        		            String board = scanner.nextLine();

	        		            System.out.print("Choose Priority (1=REGULAR, 2=URGENT): ");
	        		            int priChoice = scanner.nextInt();
	        		            scanner.nextLine();

	        		            BoardMessage.Priority pr = 
	        		                (priChoice == 2 ? BoardMessage.Priority.URGENT : BoardMessage.Priority.REGULAR);

	        		            messages.add(new BoardMessage(bs, bc, new Date(), pr, board));
	        		            System.out.println("BoardMessage added.");
	        		            break;

	        		        case 3: 
	        		            System.out.print("Enter content: ");
	        		            String dc = scanner.nextLine();         
	        		                messages.add(new DisasterAlert(dc));
	        		                System.out.println("DisasterAlert added.");
	        		           
	        		            break;

	        		        case 0:
	        		            break;

	        		        default:
	        		            System.out.println("Invalid choice");
	        		    }

	        		    break;

	        	          
	        	   case 2:
	        		    if (messages.isEmpty()) {
	        		        System.out.println("No messages to delete");
	        		        break;
	        		    }

	        		    System.out.println("Choose a message to delete:");
	        		    for (int i = 0; i < messages.size(); i++) {
	        		        System.out.println((i + 1) + ". " + messages.get(i).generatePreview());
	        		    }

	        		    System.out.print("Enter number to delete: ");
	        		    int del = scanner.nextInt();
	        		    scanner.nextLine();

	        		    if (del < 1 || del > messages.size()) {
	        		        System.out.println("Invalid choice.");
	        		    } else {
	        		        Message removed = messages.remove(del - 1);
	        		        System.out.println("Deleted: " + removed.generatePreview());
	        		    }

	        		    break;
                  
                   case 3:
                	   for (Message m : messages) {
           	            System.out.println(m.toString());}
           	          break;
                  
                   case 4:
                	    scanner.nextLine(); 
                	    System.out.print("Enter words to search (separated with spaces): ");
                	    String line = scanner.nextLine();

                	    String[] parts = line.split("\\s+");
                	    ArrayList<String> words = new ArrayList<>();

                	    for (String w : parts) {
                	        if (!w.trim().isEmpty()) {
                	            words.add(w.trim());
                	        }
                	    }

                	    int count = 0;
                	    for (Message m : messages) {
                	        if (m.find(words)) {
                	            count++;
                	        }
                	    }

                	    System.out.println("Messages containing one of the words: " + count);
                	    break;

                       
                   case 5:
                	   for (Message m : messages) {
                	        if (m instanceof IDigital) {
                	            System.out.println(m);
                	        }
                	    }
                       break;
                       
                   case 6:
                	   for (Message m : messages) {
                	        if (m instanceof DisasterAlert) {
                	            System.out.println(m);
                	        }
                	    }
            	   
                	   break;
                       
                   case 0:
                       System.out.println("Exiting , good bye.");
                       break;
                 
                   default:
                       System.out.println("Invalid choice. Please try again.");
               }
	        	   
	           }
       		    scanner.close(); 

	        	   
	        	   
	        }
	} 

