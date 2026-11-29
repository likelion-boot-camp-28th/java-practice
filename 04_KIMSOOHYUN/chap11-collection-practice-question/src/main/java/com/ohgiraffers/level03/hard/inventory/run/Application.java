package com.ohgiraffers.level03.hard.inventory.run;

import com.ohgiraffers.level03.hard.inventory.controller.InventoryManager;
import com.ohgiraffers.level03.hard.inventory.model.comparator.NameAscending;
import com.ohgiraffers.level03.hard.inventory.model.comparator.PriceDescending;
import com.ohgiraffers.level03.hard.inventory.model.dto.ItemDTO;

import java.util.Map;

public class Application {

    public static void main(String[] args) {

        // 1. 상품 6개를 InventoryManager에 넣는다
        InventoryManager inventoryManager = new InventoryManager();
        inventoryManager.addItem(new ItemDTO("P104", "노트", "문구", 3000, 50));
        inventoryManager.addItem(new ItemDTO("P101", "무선 마우스", "전자", 25000, 10));
        inventoryManager.addItem(new ItemDTO("P106", "볼펜", "문구", 1500, 0));
        inventoryManager.addItem(new ItemDTO("P103", "키보드", "전자", 45000, 5));
        inventoryManager.addItem(new ItemDTO("P102", "텀블러", "생활", 18000, 0));
        inventoryManager.addItem(new ItemDTO("P105", "수건", "생활", 8000, 20));
        // 2. 재고가 0인 상품을 지우고 지운 개수를 출력한다
        System.out.println("품절 삭제 : " + inventoryManager.removeSoldOut() + "개");
        // 3. 코드순, 가격 높은 순, 이름순 목록을 차례로 출력한다
        System.out.println("== 코드순 ==");
        for(ItemDTO itemDto : inventoryManager.sortedByCode()) {
            System.out.println(itemDto.toString());
        }
        System.out.println("== 가격 높은 순 ==");
        for(ItemDTO itemDto : inventoryManager.sortedBy(new PriceDescending())) {
            System.out.println(itemDto.toString());
        }
        System.out.println("== 이름순 ==");
        for(ItemDTO itemDto : inventoryManager.sortedBy(new NameAscending())) {
            System.out.println(itemDto.toString());
        }
        // 4. 분류별 재고 합계를 분류 이름순으로 출력한다
        System.out.println("== 분류별 재고 ==");
        for(Map.Entry<String, Integer> itemDto : inventoryManager.sumByCategory().entrySet()) {
            System.out.println(itemDto.getKey() + " : " + itemDto.getValue() + "개");
        }
    }
}

//품절 삭제 : 2개
//== 코드순 ==
//P101 무선 마우스 (전자) 25000원, 재고 10개
//P103 키보드 (전자) 45000원, 재고 5개
//P104 노트 (문구) 3000원, 재고 50개
//P105 수건 (생활) 8000원, 재고 20개
//== 가격 높은 순 ==
//P103 키보드 (전자) 45000원, 재고 5개
//P101 무선 마우스 (전자) 25000원, 재고 10개
//P105 수건 (생활) 8000원, 재고 20개
//P104 노트 (문구) 3000원, 재고 50개
//== 이름순 ==
//P104 노트 (문구) 3000원, 재고 50개
//P101 무선 마우스 (전자) 25000원, 재고 10개
//P105 수건 (생활) 8000원, 재고 20개
//P103 키보드 (전자) 45000원, 재고 5개
//== 분류별 재고 ==
//문구 : 50개
//생활 : 20개
//전자 : 15개