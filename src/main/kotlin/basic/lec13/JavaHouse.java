package com.doublej.basic.lec13;

public class JavaHouse {

    private String address;

    // effective java  에서는 static 이 아닌 내부클래스는 권장하지 않음
    // kotlin 에서는 이 권고사항을 잘 따르고 있음. 내부 클래스를 만들면 static!@! 처럼..
    public class LivingRoom {
        private double area;

        public LivingRoom(double area) {
            this.area = area;
        }

        public String getAddress() {
            return JavaHouse.this.address;
        }
    }

}
