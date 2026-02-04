public class Question2{

    // Version 1: Two double parameters
    public double calculateClassAverage(double score1, double score2) {
        return (score1 + score2) / 2.0;
    }

    // Version 2: Three double parameters
    public double calculateClassAverage(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3.0;
    }

    // Version 3: An array of doubles
    public double calculateClassAverage(double[] scores) {
        if (scores.length == 0)  // Checks if array is empty so that we avoid dividing by zero
        {
            return 0.0;
        }

        double sum = 0;
        for (double s : scores) {
            sum += s;
        }
        return sum / scores.length;
    }

}
