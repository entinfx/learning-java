public class Atelier {
    private Clothes[] clothes;

    public Atelier(Clothes[] clothes) {
        this.clothes = clothes;
    }

    public void dressMan() {
        for (Clothes clothing : this.clothes) {
            if (clothing instanceof MenClothing menClothing) {
                menClothing.dressMan();
            }
        }
    }

    public void dressWoman() {
        for (Clothes clothing : this.clothes) {
            if (clothing instanceof WomenClothing womenClothing) {
                womenClothing.dressWoman();
            }
        }
    }
}
