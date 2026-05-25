/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registration1;

/**
 *
 * @author ST10464247 Tumelo MAHAPE
 */
public class Login {
    //Declearation 
     private String firstName;
    private String lastName;
      private String cellPhoneNumber;
    // variables for checking login
    private String storedUserName;
    private String storedPassword;
   
   
    public Login(String fname, String lname)        {
        this.firstName = fname;
        this.lastName = lname;
    }
   
    public boolean checkUserName(String username)   {
        return username.contains("_") && username.length() <= 5;
    }
   
    public boolean checkPasswordComplexity(String password) {
        //password must be at least 8 characters, one capital lettar, one number, one special characters eg(!@#$%^&*?<>)
        boolean passwordOkay = false;
        boolean hasNumber = false;
        boolean hasCap = false;
        boolean hasChar =false;
        char current;
       
        if (password.length() >= 8)             {
            for (int i = 0; i < password.length(); i++)     {
                current = password.charAt(i);
               
                if (Character.isUpperCase(current))         {
                    hasCap = true;
                   
                }
           
                if  (Character.isDigit(current))            {
                    hasNumber = true;
                }
               
                if (!(Character.isLetterOrDigit(current)))   {
                    hasChar = true;
                }
            }
            if (hasNumber && hasCap && hasChar)           {
                passwordOkay = true;
            }
            return passwordOkay;
        }
        return false;
    }
   
    public boolean checkCellPhoneNumber(String number)          {
        //regex for international number ( e.g. +27xxxxxxxxx)
        String regex = "^\\+\\d{11,13}$";
        return number.matches(regex);
       
    }
   
    public String registerUser(String userName, String password, String cellNumber, String fName, String lName)     {
        StringBuilder message = new StringBuilder();
        this.firstName = fName;
        this.lastName = lName;
           
    if (!checkUserName(userName))       {
        return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
    }
   
    message.append("username successfully captured.\n");
   
    if (!checkPasswordComplexity(password))     {
        return " Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and special character. ";
    }
    message.append("Password successfully captured.\n");
   
    if (!checkCellPhoneNumber(cellNumber))         {
        return "Cell phone number incorrectly formatted or does not contain international code.";
    }
    message.append("Cell phone number successfully added.\n");
   
    this.storedUserName = userName;
    this.storedPassword = password;
    this.cellPhoneNumber = cellNumber;
   
    System.out.println(message.toString());
   
    return "Registration successful.";
   
}

public boolean loginUser(String username, String password)      {
    return username.equals(this.storedUserName) && password.equals(this.storedPassword);
}

public String returnLoginStatus(String userName, String password)   {
   if (loginUser(userName, password))       {
       
       // here I trigger the messaging application because the login was successful
       runQuickChatMessagingSystem();
       
        return "Welcome "  + this.firstName + " " + this.lastName + ", it is great to see you again.";
   } else {
       return "Username or password incorrect, please try again." ;
      
}
   }
 
//this is where the code of part 2 starts, continuation of part 1 
public static void runQuickChatMessagingSystem() {
    java.util.Scanner input = new java.util.Scanner(System.in);
    
    System.out.println("Welcome to QuickChat.");
    System.out.println("-------------------------");

    System.out.print("Enter total number of messages you wish to process: ");
    int maxMessages = input.nextInt();
    input.nextLine(); // Clear buffer

    int totalMessagesSentCount = 0;
    int sequentialMessageIndex = 0; 
    boolean systemRunning = true;

    while (systemRunning) {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("Option 1) Send Messages");
        System.out.println("Option 2) Show recently sent messages");
        System.out.println("Option 3) Quit");
        System.out.print("Select an option: ");
        
        int mainMenuChoice = input.nextInt();
        input.nextLine(); // Clear buffer

        switch (mainMenuChoice) {
            case 1:
                if (sequentialMessageIndex >= maxMessages) {
                    System.out.println("Limit reached. You can only enter the preset " + maxMessages + " messages.");
                    break;
                }

                // Calling  the Message class 
                Message msgObj = new Message();
                System.out.println("\n[System Info] Message ID generated: " + msgObj.getMessageID());

                // Recipient Number Loop
                while (true) {
                    System.out.print("Enter Recipient Number (e.g., +27718693002): ");
                    String cellInput = input.nextLine();
                    String verificationResult = msgObj.checkRecipientCell(cellInput);
                    System.out.println(verificationResult);
                    if (verificationResult.contains("successfully captured")) break;
                }

                //  Message Body Loop
                while (true) {
                    System.out.print("Enter message text (max 250 chars): ");
                    String bodyInput = input.nextLine();
                    String contentResult = msgObj.validateAndSetMessageBody(bodyInput);
                    if (contentResult.equals("Message ready to send.")) {
                        System.out.println("Message sent");
                        break;
                    } else {
                        System.out.println(contentResult);
                    }
                }

                //  Creating the unique hash code pattern
                msgObj.createMessageHash(sequentialMessageIndex);

                // 4. Processing Status Selection Options
                System.out.println("\nChoose action handling processing options:");
                System.out.println("1 - Send Message");
                System.out.println("2 - Disregard Message");
                System.out.println("3 - Store Message to send later");
                System.out.print("Choice: ");
                int processingAction = input.nextInt();
                input.nextLine();

                System.out.println(msgObj.sentMessage(processingAction));

                if (processingAction == 1) {
                    totalMessagesSentCount++;
                }

                // Displaying summary layout blocks
                System.out.println("\n=== MESSAGE RECORD SUMMARY ===");
                System.out.println("Message ID:   " + msgObj.getMessageID());
                System.out.println("Message Hash: " + msgObj.getMessageHash());
                System.out.println("Recipient:    " + msgObj.getRecipient());
                System.out.println("Message:      " + msgObj.getMessageBody());
                System.out.println("==============================");

                sequentialMessageIndex++;
                break;

            case 2:
                System.out.println("\nComing Soon.");
                break;

            case 3:
                systemRunning = false;
                break;
        }
    }
    System.out.println("\nTotal absolute volume of messages sent: " + totalMessagesSentCount);
}
}

    

     


