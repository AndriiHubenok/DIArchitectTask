package org.cntu;

import org.cntu.code.ManagePersonal;
import org.cntu.code.ManagePersonalImpl;
import org.cntu.model.SalesMan;
import org.cntu.model.SocialPerformanceRecord;

public class Main {
    public static void main(String[] args) {
        /*ManagePersonal manager = new ManagePersonalImpl();

        SalesMan s1 = new SalesMan("Pavlo", "Petrenko", 90133);
        manager.createSalesMan(s1);
        SalesMan s2 = new SalesMan("Andrii", "Shulezhko", 90134);
        manager.createSalesMan(s2);

        SocialPerformanceRecord record1 = new SocialPerformanceRecord(90133, "Exceeded sales target", 9.5, 8.8, 2024);
        SocialPerformanceRecord record2 = new SocialPerformanceRecord(90133, "Improved teamwork", 8.2, 9.1, 2025);
        SocialPerformanceRecord record3 = new SocialPerformanceRecord(90134, "Successfully closed complex deal", 8.2, 9.1, 2025);

        manager.addSocialPerformanceRecord(record1, s1);
        manager.addSocialPerformanceRecord(record2, s1);
        manager.addSocialPerformanceRecord(record3, s2);

        System.out.println("Salesman: " + manager.readSalesMan(90133));
        System.out.println("Performance records:");
        for (var record : manager.readSocialPerformanceRecord(s1)) {
            System.out.println("  - " + record);
        }

        System.out.println("Salesman: " + manager.readSalesMan(90134));
        System.out.println("Performance records:");
        for (var record : manager.readSocialPerformanceRecord(s1)) {
            System.out.println("  - " + record);
        }

        manager.updateSalesmanSocialPerformanceRecord(90134, "Successfully closed complex deal", 8.5, 7.8);

        manager.deleteSalesMan(90133);
        manager.deleteSalesMan(90134);*/
    }
}