public class Water {
    private int waterMaxHp;
    private int waterHp;
    private int freeze;

    public Water (int waterMaxHp) {
        this.waterMaxHp = waterMaxHp;
        this.waterHp = waterMaxHp;
    }

    public void takeEvaporate(int damage) {
        int absorbed = Math.min(freeze, damage);
        freeze -= absorbed;
        damage -= absorbed;
        waterHp = Math.max(0, waterHp - damage);
    }
    public void gainFreeze(int freezeAmount) {
        freeze += freezeAmount;
    }
    public void resetFreeze() {
        freeze = 0;
    }
    public void restoreWater(int heal) {
        waterHp += heal;
        if (waterHp > waterMaxHp) {
            waterHp = waterMaxHp;
        }
    }
    public int getWater() {
        return waterHp;
    }
    public int getMaxWater() {
        return waterMaxHp;
    }
    public int getFreeze() {
        return freeze;
    }
}

