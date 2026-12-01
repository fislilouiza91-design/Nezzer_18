package ts1;

import android.app.Application;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f69685a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f69686a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Application f69687b;

        public a(Application application) {
            this.f69687b = application;
        }
    }

    /* JADX INFO: renamed from: ts1.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC0966b {
    }

    public b(Context context) {
        this.f69685a = new a((Application) context.getApplicationContext());
    }
}
