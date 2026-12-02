package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args){
        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Mira", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership member : members){
            System.out.println("Created: " + member.receipt());
        }

        try{
            new BasicMembership("Tina", 0);
        } 
        catch (RuntimeException e){
            System.out.println("Rejected: " + e.getMessage());
        }

        processFreeze(members, "Mira", 20);
        processFreeze(members, "Mira", 15);
        processFreeze(members, "Karan", 30);
        processFreeze(members, "Asha", 10);

        double total = 0;
        for (Membership member : members){
            total += member.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf("Total fees: Rs. %.2f%n", total);
    }

    private static void processFreeze(Membership[] members, String name, int days){
        for (Membership member : members){
            if (member.getName().equals(name)){
                if (member instanceof Freezable){
                    Freezable freezable = (Freezable) member;
                    try {
                        freezable.freeze(days);
                        System.out.println(name + ": frozen "+ freezable.getFrozenDays() + " day(s)");
                    } 
                    catch (FreezeLimitException e){
                        System.out.println(name + ": " + e.getMessage());
                    }
                } 
                else{
                    System.out.println(name + ": freezing not available for "+ member.type());
                }
                return;
            }
        }
    }
}
