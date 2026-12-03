public abstract class Game {
    private String maGame;
    private String tenGame;
    private double giaBan;

    public Game(String maGame, String tenGame, double giaBan){
        if(giaBan < 0){
            throw new IllegalArgumentException("Gia ban khong hop le");
        }
        this.maGame = maGame;
        this.tenGame = tenGame;
        this.giaBan = giaBan;
    }

    public String getMaGame(){
        return maGame;
    }

    public void setMaGame(String maGame){
        this.maGame=maGame;
    }

    public String getTenGame(){
        return tenGame;
    }

    public void setTenGame(String tenGame){
        this.tenGame=tenGame;
    }

    public double getGiaBan(){
        return giaBan;
    }

    public void setGiaBan(double giaBan){
        if(giaBan<0){
            throw new IllegalArgumentException("Gia ban khong hop le");
        }
        this.giaBan = giaBan;
    }

    public void inThongTin(){
        System.out.println("ID: " + maGame + ",Game: "+ tenGame);
    }

    public abstract double tinhDoanhThu();

    public abstract void choiGame();

    @Override 
    public String toString(){
        return "Game[" + maGame + "," + tenGame + "," + giaBan +"]";
    }


}
