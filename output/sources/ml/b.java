package ml;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f61974c = new b(" unknown error");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f61976b;

    public b(String str) {
        this.f61975a = -1;
        this.f61976b = str;
    }

    public final String toString() {
        String str = this.f61976b;
        int i12 = this.f61975a;
        if (i12 == -1) {
            return str;
        }
        return "code:" + i12 + "  message:" + str;
    }

    public b(int i12, String str) {
        this.f61976b = str;
        this.f61975a = i12;
    }
}
