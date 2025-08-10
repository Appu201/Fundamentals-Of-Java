package Inheritance;

class AppuSon {
    void SonPhone() {
        System.out.println("It's Son's phone");
    }
}

class Appu extends AppuSon {
    long Sonph = 999999991;

    void phone() {
        System.out.println("It's Appu's phone");
    }
}

class AppuDaughter extends Appu {
    void DaughterPhone() {
        System.out.println("It's Daughter's phone");
    }
}

public class MultiLevel {
    public static void main(String[] args) {
        AppuDaughter ap = new AppuDaughter();
        ap.SonPhone();
        ap.phone();
        ap.DaughterPhone();
    }
}