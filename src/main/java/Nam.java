public class Nam {
    public int Nam ( int nam) {
        if (nam < 1 || nam > 9999) {
            throw new IllegalArgumentException("Nam khong hop le");
        }
        if ( nam % 4 == 0 && nam % 100 != 0 || nam % 400 == 0) {
            return 1;
        } else {
            return 0;
        }
    }
}

