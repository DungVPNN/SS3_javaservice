package javaweb.btth.model.enitty;

public class Student {
    private String maSv;
    private String hoTen;
    private Double diemTb;

    public Student(String maSv, String hoTen, Double diemTb) {
        this.maSv = maSv;
        this.hoTen = hoTen;
        this.diemTb = diemTb;
    }
    public String getMaSv() {
        return maSv;
    }

    public void setMaSv(String maSv) {
        this.maSv = maSv;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public Double getDiemTb() {
        return diemTb;
    }

    public void setDiemTb(Double diemTb) {
        this.diemTb = diemTb;
    }
}
