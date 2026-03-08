package day2;

class Date1 {
    private int dd = 20;
    private int mm = 2;
    private int yy = 2000;

    public int getDd() {
        return dd;
    }

    public void setDd(int dd) {
        this.dd = dd;
    }

    public int getMm() {
        return mm;
    }

    public void setMm(int mm) {
        this.mm = mm;
    }

    public int getYy() {
        return yy;
    }

    public void setYy(int yy) {
        this.yy = yy;
    }
}

public class SetGet {
    public static void main(String[] args) {

        Date1 d1 = new Date1();
        d1.setDd(21);
        d1.setMm(3);
        d1.setYy(2001);
        System.out.println(d1.getDd());
        System.out.println(d1.getMm());
        System.out.println(d1.getYy());

        d1.getDd();
        System.out.println(d1.getDd());

        d1.getMm();
        System.out.println(d1.getMm());

        d1.getYy();
        System.out.println(d1.getYy());

    }
}