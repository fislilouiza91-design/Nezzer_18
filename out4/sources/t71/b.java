package t71;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.widget.Toast;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static Field a = null;
    public static Field b = null;
    public static boolean c = false;

    public static class a extends Handler {
        public Handler a;

        @Override // android.os.Handler
        public final void dispatchMessage(Message message) {
            try {
                super.dispatchMessage(message);
            } catch (Exception unused) {
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Handler handler = this.a;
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
        int i = Build.VERSION.SDK_INT;
        if (i == 25 || i == 24) {
            try {
                if (!c) {
                    synchronized (b.class) {
                        try {
                            if (!c) {
                                Field declaredField = Toast.class.getDeclaredField("mTN");
                                a = declaredField;
                                declaredField.setAccessible(true);
                                Field declaredField2 = a.getType().getDeclaredField("mHandler");
                                b = declaredField2;
                                declaredField2.setAccessible(true);
                                c = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                Field field = a;
                if (field == null || b == null || (obj = field.get(toast)) == null || (handler = (Handler) b.get(obj)) == null) {
                    return;
                }
                Field field2 = b;
                a aVar = new a();
                aVar.a = handler;
                field2.set(obj, aVar);
            } catch (Throwable unused) {
            }
        }
    }
}
