public class BmiService {
    public int calculate(int weightKg, double heightM) {
        double bmi = weightKg / (heightM * heightM); //формула расчёта ИМТ
        return (int) bmi; //возвращаем целое число
    }
}
