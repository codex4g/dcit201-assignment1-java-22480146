/*
 * Name: Ntremah Prince Obeng
 * Student ID: 22480146
 * Question: 4-Abstraction
 */

import java.time.zone.ZoneOffsetTransition;

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message){
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient(){
        return recipient;
    }

    public String getMessage(){
        return message;
    }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send(){
        if(!isValidRecipient()){
            return "FAILED: Invalid recipient for " + getChannel() + " notification";
        }

        String preview = message;

        if(message.length() > 30){
            preview = message.substring(0, 30) + "....";
        }

        return "SENT via: " + getChannel() + " to " + recipient + " | Message: " + preview + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}
