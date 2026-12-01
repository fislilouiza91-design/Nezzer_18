package android.taobao.windvane.webview;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f584c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f586b;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("{msg='");
            sb2.append(this.f585a);
            sb2.append("', code=");
            return c.a(sb2, this.f586b, '}');
        }
    }

    public d(int i10, String str, a aVar) {
        this.f582a = i10;
        this.f583b = str;
        this.f584c = aVar;
    }

    public final String toString() {
        return "CoreEventCallbackResult{type=" + this.f582a + ", msg='" + this.f583b + "', errorInfo=" + this.f584c + '}';
    }
}
