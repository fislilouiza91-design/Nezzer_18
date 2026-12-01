package lib.android.paypal.com.magnessdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum MagnesSource {
    DEFAULT(19),
    PAYPAL(10),
    EBAY(11),
    BRAINTREE(12),
    SIMILITY(17),
    VENMO(18);

    private int version;

    MagnesSource(int i12) {
        this.version = i12;
    }

    public int getVersion() {
        return this.version;
    }
}
