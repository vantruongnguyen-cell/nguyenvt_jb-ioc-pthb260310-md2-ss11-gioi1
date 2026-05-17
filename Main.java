package baigioi1;

public class Main {
    public static void main(String[] args) {
        Employee[] employee = {
                new PartTimeEmployee(1,"Nguyễn Văn Trường",22000, 8),
                new FullTimeEmployee(2, "Văn Trường Nguyên", 2340000)
        };

        for(Employee e:employee){
            e.showInfo();
            System.out.println("Salary: "+e.calculateSalary());

            if(e instanceof BonusEligible){
                BonusEligible b = (BonusEligible)e;
                System.out.println("Bonus: "+ b.calculateBonus() );
            }

            System.out.println("-----------------");
        }
    }
}
