package com.day1;

public class main {
    public static void main(String[] args) {
         User u1=new User(1, "abc", "123");
       User u2=new User(2, "def", "456");

       Ticket t1=new Ticket(1,"Log in","not able to login","open",u1);
       Ticket t2=new Ticket(2,"Image ","image not viewed clearly ","open",u2);
       Ticket t3=new Ticket(3,"Transaction","money not transferred corrctly","In progress",u2);

       u1.displayUserDetails();
       t1.displayTicketDetails();
    }
}
