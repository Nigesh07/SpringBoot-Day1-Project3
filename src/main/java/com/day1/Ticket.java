package com.day1;

public class Ticket {
    private int ticketId;
    private String title;
    private String description;
    private String status;

    private User user;

    public Ticket( int ticketId, String title,String description, String status, User user) {
        this.ticketId = ticketId;
        this.title = title;
        this.description = description;
        this.status = status;

        this.user=user;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayTicketDetails(){
        System.out.println("TicketId:"+ticketId);
        System.out.println("Title:"+title);
        System.out.println("description:"+description);
        System.out.println("status:"+status);

        System.out.println("Assigned User:"+user.getUsername());
    }
    
}
