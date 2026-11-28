public class Main {
    public static void main(String[] args){
        // ตั้งค่าหน้าจอและเต่า
        Turtle.bgcolor("lightblue");
        Turtle bob = new Turtle(); //ชื่อ bob เพราะครั้งก่อนน้องไม่ไป ครั้งนี้ให้แก้มือใหม่
        bob.speed(5); // เลขน้อย = วาดเร็ว

        // ส่วนที่ 1: ตัวหมวกรูปสามเหลี่ยมสีแดง
        // ลากเส้นจากฐานไปยอดหลาย ๆ เส้นจนเต็มรูป
        bob.penColor("red");
        bob.width(4);
        for (int baseX = -100; baseX <= 100; baseX += 2) {
            bob.up();
            bob.setPosition(baseX, -60);
            bob.down();
            bob.setPosition(0, 130);
        }

        // ส่วนที่ 2: ขอบหมวกสีขาว ใช้เส้นหนา ๆ หนึ่งเส้น
        bob.up();
        bob.setPosition(-110, -70);
        bob.penColor("white");
        bob.width(45);
        bob.down();
        bob.setPosition(110, -70);

        // ส่วนที่ 3: สีขาวบนยอดหมวก
        bob.up();
        bob.setPosition(0, 135);
        bob.dot("white", 50);

    }
}
