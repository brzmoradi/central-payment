package ir.tamin.finance.payment.dto.file;

public class StreamStats {

    private long count = 0;
    private long sum = 0;

    public void add(Long value) {
        if (value != null) {
            sum += value;
        }
        count++;
    }

    public long getSum() {
        return sum;
    }

    public long getCount() {
        return count;
    }
}
