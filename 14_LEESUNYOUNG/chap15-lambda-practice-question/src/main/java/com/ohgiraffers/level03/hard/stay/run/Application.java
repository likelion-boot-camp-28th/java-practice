package com.ohgiraffers.level03.hard.stay.run;

import com.ohgiraffers.level03.hard.stay.controller.StayManager;
import com.ohgiraffers.level03.hard.stay.model.dto.StayDTO;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        StayManager manager = new StayManager();
        manager.addStay(new StayDTO("바다뷰 펜션", "강릉", 120000, 4));
        manager.addStay(new StayDTO("숲속 오두막", "평창", 95000, 5));
        manager.addStay(new StayDTO("시티 호텔", "서울", 150000, 3));
        manager.addStay(new StayDTO("한옥 스테이", "전주", 110000, 5));
        manager.addStay(new StayDTO("호숫가 캠핑", "평창", 70000, 4));

        List<StayDTO> result = manager.search(s-> s.getRegion().equals("평창"));
        System.out.println("[평창 숙소]");
        manager.printAll(result,s->System.out.println(s));

        List<StayDTO> cheapResult = manager.search(s->s.getPrice() <= 100000 && s.getRating() >= 4);
        System.out.println("[10만 원 이하, 별점 4 이상]");
        manager.printAll(cheapResult, s->System.out.println(s));

        List<StayDTO> result2 = manager.search(s-> s.getRegion().equals("제주"));
        System.out.println("[제주 숙소]");
        manager.printAll(result2, s-> System.out.println(s));

        int count = manager.changePrice(s -> s.getRating() == 5, p ->p-p*10/100);
        System.out.println("할인 적용 : " + count + "건");

        List<StayDTO> sorted = manager.sortedList((a,b) -> Integer.compare(a.getPrice(),b.getPrice()));
        System.out.println("[가격 낮은 순]");
        manager.printAll(sorted, s -> System.out.println(s));

    }
}
