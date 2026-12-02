
package club.app;

import club.model.*;

public class Main {

    public static void main(String[] args) {

        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan",12);

        for (Membership m : members) {
            System.out.println("Created: " + m.receipt());
        }

        try {
            Membership invalid =
                new BasicMembership("Tina", 0);
        }
        catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        int[] memberIndex = {2, 2, 3, 0};
        int[] freezeDays = {20, 15, 30, 10};

        for (int i = 0; i < memberIndex.length; i++) {

            Membership m = members[memberIndex[i]];

            if (m instanceof Freezable) {

                Freezable f = (Freezable) m;

                try {
                    f.freeze(freezeDays[i]);

                    System.out.println(
                        m.getName() + ": frozen " +
                        freezeDays[i] + " day(s)"
                    );
                }
                catch (FreezeLimitException e) {

                    System.out.println(
                        m.getName() + ": " + e.getMessage()
                    );
                }

            } else {

                System.out.println(
                    m.getName() +
                    ": freezing not available for " +
                    m.type()
                );
            }
        }

        double total = 0;

        for (Membership m : members) {
            total += m.totalFee();
        }

        System.out.println(
            "Memberships created: " + Membership.getCreated()
        );

        System.out.printf(
            java.util.Locale.US,
            "Total fees: Rs. %.2f%n",
            total
        );
    }
}
