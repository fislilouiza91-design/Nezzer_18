package android.taobao.windvane.webview;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f1112c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f1113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1114b;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("{msg='");
            sb2.append(this.f1113a);
            sb2.append("', code=");
            return c.a(sb2, this.f1114b, '}');
        }
    }

    public d(int i12, String str, a aVar) {
        this.f1110a = i12;
        this.f1111b = str;
        this.f1112c = aVar;
    }

    public final String toString() {
        return "CoreEventCallbackResult{type=" + this.f1110a + ", msg='" + this.f1111b + "', errorInfo=" + this.f1112c + '}';
    }
}
