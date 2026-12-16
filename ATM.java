import java.util.*; 
class Account 
{ int ID;
   int password;
   int balance;
   
   Account(int ID , int password , int balance)
   { this.ID = ID;
      this.password = password;
      this.balance = balance;
   }
}

class ATM
{  public static void main(String args[])
   {  int amount , op , id , passwd ;
       Account CA = null;
       
       Account[] accounts = { 
        new Account(101, 1234, 70000),
        new Account(102, 5678, 50000),
        new Account(103, 1111, 90000),
        new Account(104, 2222, 40000),
        new Account(105, 3333, 60000)  };

       Scanner ob = new Scanner(System.in);
       System.out.println("Enter your ID : ");
       id = ob.nextInt();
       System.out.println("Enter your passwd : ");
       passwd = ob.nextInt();
       
       for(Account a : accounts)
       {   if(a.ID == id && a.password == passwd)
           {   CA = a;
                break;
            }
       }
       if(CA == null )
       { System.out.println("ID or Password is wrong! \nTry again!!");
          return;
       }
       else 
       { System.out.println("Login Successfull!!");
       }
       while(true)
       { System.out.println("Enter your choice : \nFor withdrawal press 1 \nFor deposit press 2 \nFor balance press 3 \nFor Change password press 4 \nFor Transfer money enter 5 \nFor Exit press 6");
         op = ob.nextInt();
          if(op == 1)
          { System.out.println("Enter withdrawal amount : ");
           amount = ob.nextInt();
           if(amount >= (CA.balance - 10000))
          { System.out.println("Amount cannot be withdraw! \nTry again!");
           }
           else
           { CA.balance -= amount;
             System.out.println( amount + " successfully withdraw!");
           }
        }
        else if(op == 2)
        { System.out.println("Enter deposit amount : ");
          amount = ob.nextInt();
          CA.balance += amount;
          System.out.println( amount + " successfully deposit! ");
        }
        else if(op == 3)
        { System.out.println("Total amount : " + CA.balance );
        }
        else if(op == 4)
        { System.out.println("Enter your old password : ");
           passwd = ob.nextInt();
           if(passwd == CA.password)
           { System.out.println("Enter new password : ");
              passwd = ob.nextInt();
              CA.password = passwd;
           }
           else
           { System.out.println("Password is wrong! Try again!!");
           }
        }
        else if(op == 5)
        { Account Tid = null;
           System.out.println("Enter Transfer account ID :");
           id = ob.nextInt();
          for(Account a : accounts)
          {   if(a.ID == id )
              {   Tid = a;
                break;
              }
          }
            System.out.println("Enter Amount to transfer : ");
            amount = ob.nextInt();
            if(amount >= (CA.balance - 10000))
          { System.out.println("Amount cannot be transfer! \nTry again!");
           }
           else
           { System.out.println(" Transfer Id balance : " + Tid.balance);
              Tid.balance += amount;
             CA.balance -= amount;
             System.out.println( amount + " successfully transfer!" );
             System.out.println("Transfer Id balance : " + Tid.balance);
           }
        }
        else if(op == 6)
        { System.out.println("Logout Successfully!");
           break;
        }
        else
        { System.out.println(" Invalid choice!! ");
        }
     }
   }
}