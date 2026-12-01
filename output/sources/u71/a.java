package u71;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile a f70468d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f70469a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f70470b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f70471c = new ArrayList();

    public static a a() {
        if (f70468d == null) {
            synchronized (a.class) {
                try {
                    if (f70468d == null) {
                        f70468d = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f70468d;
    }

    public final boolean b(String str) {
        return this.f70469a.contains(str);
    }
}
