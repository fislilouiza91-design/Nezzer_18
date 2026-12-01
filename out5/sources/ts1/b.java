package ts1;

import android.app.Application;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public final a a;

    public static class a {
        public final HashSet a = new HashSet();
        public final Application b;

        public a(Application application) {
            this.b = application;
        }
    }

    /* JADX INFO: renamed from: ts1.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC0156b {
    }

    public b(Context context) {
        this.a = new a((Application) context.getApplicationContext());
    }
}
