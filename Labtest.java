public class Labtest {

    private String testName;
    private double maleMin;
    private double maleMax;
    private double femaleMin;
    private double femaleMax;

    public Labtest(String testName,
                   double maleMin, double maleMax,
                   double femaleMin, double femaleMax) {
        this.testName = testName;
        this.maleMin = maleMin;
        this.maleMax = maleMax;
        this.femaleMin = femaleMin;
        this.femaleMax = femaleMax;
    }

    public String getTestName() {
        return testName;
    }

    public String getReferenceRange(char sex) {
        if (sex == 'M') {
            return maleMin + " - " + maleMax;
        } else {
            return femaleMin + " - " + femaleMax;
        }
    }

    public String interpretResult(double value, char sex) {
        double min = (sex == 'M') ? maleMin : femaleMin;
        double max = (sex == 'M') ? maleMax : femaleMax;

        if (value < min) return "LOW";
        if (value > max) return "HIGH";
        return "NORMAL";
    }
}
