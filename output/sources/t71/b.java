package t71;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.widget.Toast;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f69019a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f69020b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f69021c = false;

    public static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Handler f69022a;

        @Override // android.os.Handler
        public final void dispatchMessage(Message message) {
            try {
                super.dispatchMessage(message);
            } catch (Exception unused) {
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Handler handler = this.f69022a;
            if (handler != null) {
                handler.handleMessage(message);
            }
        }
    }

    public static void a(Toast toast) {
        Object obj;
        Handler handler;
        if (toast == null) {
            return;
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 == 25 || i12 == 24) {
            try {
                if (!f69021c) {
                    synchronized (b.class) {
                        try {
                            if (!f69021c) {
                                Field declaredField = Toast.class.getDeclaredField("mTN");
                                f69019a = declaredField;
                                declaredField.setAccessible(true);
                                Field declaredField2 = f69019a.getType().getDeclaredField("mHandler");
                                f69020b = declaredField2;
                                declaredField2.setAccessible(true);
                                f69021c = true;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                Field field = f69019a;
                if (field == null || f69020b == null || (obj = field.get(toast)) == null || (handler = (Handler) f69020b.get(obj)) == null) {
                    return;
                }
                Field field2 = f69020b;
                a aVar = new a();
                aVar.f69022a = handler;
                field2.set(obj, aVar);
            } catch (Throwable unused) {
            }
        }
    }
}
