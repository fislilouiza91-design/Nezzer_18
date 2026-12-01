package vh;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f71516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f71517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f71518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f71519d;

    public final String a() {
        StringBuilder sb2 = new StringBuilder("statusCode:");
        sb2.append(this.f71516a);
        sb2.append(", errorCode:");
        sb2.append(this.f71518c);
        sb2.append(", errorMsg:");
        sb2.append(this.f71519d);
        sb2.append(", toastMsg:null, extendParams:null");
        if (this.f71517b != null) {
            sb2.append(", originalDataSize:");
            sb2.append(this.f71517b.length);
        }
        return sb2.toString();
    }
}
