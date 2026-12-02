package com.ohgiraffers.level02.normal.employee.run;

import com.ohgiraffers.level02.normal.employee.model.dto.EmployeeDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        List<EmployeeDTO> list = List.of(new EmployeeDTO("김도현", "개발", 4200000),
                new EmployeeDTO("이서아", "기획", 3800000),
                new EmployeeDTO("박준호", "개발", 5100000),
                new EmployeeDTO("최하린", "디자인", 3600000),
                new EmployeeDTO("정민재", "개발", 4700000),
                new EmployeeDTO("윤지아", "기획", 4500000));
        List<String> devNmaes = list.stream().filter(e -> e.getDept().equals("개발")).map(EmployeeDTO::getName).toList();
        System.out.println("개발 부서 : " + devNmaes);

        int devSalary = list.stream().filter(e -> e.getDept().equals("개발")).mapToInt(EmployeeDTO::getSalary).sum();
        System.out.println("개발 부서 급여 합 : " + devSalary);

        int maxSalary = list.stream().mapToInt(EmployeeDTO::getSalary).max().getAsInt();
        System.out.println("최고 급여 : " + maxSalary);

        String three = list.stream().sorted((a, b) -> b.getSalary() - a.getSalary()).limit(3).map(EmployeeDTO::getName).collect(Collectors.joining(", "));
        System.out.println("급여 상위 3명 : " + three);
    }
}
