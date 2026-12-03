public class GameOnline extends Game {
    private int soNguoiChoi;

    public GameOnline(String maGame, String tenGame, double giaBan, int soNguoiChoi){
        super(maGame, tenGame, giaBan);
        this.soNguoiChoi= soNguoiChoi;
    }

    public int getSoNguoiChoi(){
        return soNguoiChoi;
    }

    public void setSoNguoiChoi(int soNguoiChoi){
        this.soNguoiChoi = soNguoiChoi;
    }

    @Override 
    public void choiGame(){
        System.out.println("Dang nhap va choi truc tuyen");
    }

    @Override 
    public double tinhDoanhThu(){
        return getGiaBan() * soNguoiChoi;
    }
}
