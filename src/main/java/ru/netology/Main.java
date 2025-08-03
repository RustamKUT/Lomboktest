package ru.netology;

import lombok.val;
import ru.netology.model.PurchaseItem;
import ru.netology.service.CartService;
import ru.netology.util.PriceAscComparator;

import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        /*val item = new PurchaseItem(1, 1_000, 1);
        System.out.println(item);*/

        CartService service = new CartService();
        service.add(new PurchaseItem(1, 1_000, 1));
        service.add(new PurchaseItem(2, 4_000, 4));
        service.add(new PurchaseItem(3, 6_000, 1));
        service.add(new PurchaseItem(4, 7_000, 9));
        service.add(new PurchaseItem(5, 9_000, 3));
        service.add(new PurchaseItem(6, 8_000, 10));

        /*class LocalPriceAscComparator implements Comparator<PurchaseItem> // внутренний класс 1 вариант
        {
            @Override
            public int compare(PurchaseItem o1, PurchaseItem o2) {
                return o1.getItemPrise() - o2.getItemPrise();
            }
        }

        System.out.println(service.sortedBy(new LocalPriceAscComparator()));*/



        /*Comparator<PurchaseItem> comparator = new Comparator<PurchaseItem>() // анонимный класс 2 вариант
        {
            @Override
            public int compare(PurchaseItem o1, PurchaseItem o2) {
                return o1.getItemPrise() - o2.getItemPrise();
            }
        };

        System.out.println(service.sortedBy(comparator));*/



        /*System.out.println(service.sortedBy(
                new Comparator<PurchaseItem>() // Внутри 3 способ
        {
            @Override
            public int compare(PurchaseItem o1, PurchaseItem o2) {
                return o1.getItemPrise() - o2.getItemPrise();
            }
        }
        ));*/


        /*Comparator<PurchaseItem> comparator = (PurchaseItem o1, PurchaseItem o2) -> // 4 Способ
        {
            return o1.getItemPrise() - o2.getItemPrise();
        };

        System.out.println(service.sortedBy((PurchaseItem o1, PurchaseItem o2) -> {
            return o1.getItemPrise() - o2.getItemPrise();
        }));*/



        /*System.out.println(service.sortedBy((o1, o2) -> // 5 способ
        {
            return o1.getItemPrise() - o2.getItemPrise();
        }));*/

        System.out.println(service.sortedBy((o1, o2) -> o1.getItemPrise() - o1.getItemPrise())); // 6 способ





    }
}
