package club.model;

public abstract class Membership{

    private final String id;
    private final String name;
    protected final int months;

    private static int count=0;

    public Membership(String name, int months){
            if (months < 1 || months > 24) {
            throw new InvalidDurationException(
                "Invalid duration: " + months + " (allowed 1 to 24)"
            );
        }
            this.name=name;
            this.months=months;
            
            count++;
            this.id=String.format("FC%03d", count);
        }
        public Membership(String name){
            this(name, 1);
        }

        public String getID(){
            return id;
        }

        public String getName(){
            return name;
        }

        public int getMonths(){
            return months;
        }

        public abstract String type();

        protected abstract double monthlyFee();

        public double totalFee(){
            return monthlyFee() * months;
        }

        public String receipt(){
            return String.format(java.util.Locale.US, "%s %s %s %d month(s) Rs. %.2f", id,name,type(),months,totalFee());
        }

        public static int getCreated(){
            return count;
        }
}