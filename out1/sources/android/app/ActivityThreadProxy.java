package android.app;

import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.aliexpress.turtle.base.pojo.AopStrategy;
import com.aliexpress.turtle.base.pojo.SystemHandlerStrategy;
import com.ugc.aaf.base.util.j;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import q71.f;
import z51.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ActivityThreadProxy {
    private static final String TAG = "ActivityThreadProxy";
    private static volatile ActivityThreadProxy sInstance;
    private boolean DEBUG = false;
    private boolean DEBUG_MESSAGE = false;

    public class H implements Handler.Callback {
        private static final String TAG = "ActivityThreadProxy$H";
        private final Handler mH;
        private final Handler.Callback origin;

        public H(Handler handler, Handler.Callback callback) {
            this.mH = handler;
            this.origin = callback;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            SystemHandlerStrategy systemHandlerStrategy;
            try {
                Handler.Callback callback = this.origin;
                if (callback != null) {
                    callback.handleMessage(message);
                }
                this.mH.handleMessage(message);
                return true;
            } catch (Throwable th2) {
                if (ActivityThreadProxy.this.DEBUG && a.a() != 4) {
                    th2.toString();
                    message.toString();
                }
                try {
                    String name = th2.getClass().getName();
                    if (!TextUtils.isEmpty(name)) {
                        String message2 = th2.getMessage();
                        AopStrategy aopStrategyA = f.f().a();
                        if (aopStrategyA != null && aopStrategyA.isEnabled() && (systemHandlerStrategy = aopStrategyA.sysHandlerStrategy) != null && systemHandlerStrategy.isEnabled()) {
                            boolean unused = ActivityThreadProxy.this.DEBUG;
                            if (systemHandlerStrategy.isFixAll()) {
                                if (ActivityThreadProxy.this.DEBUG) {
                                    th2.toString();
                                }
                            } else if (systemHandlerStrategy.exceptionMatch(name, message2, th2)) {
                                if (ActivityThreadProxy.this.DEBUG) {
                                    th2.toString();
                                }
                            } else if (ActivityThreadProxy.this.DEBUG) {
                                th2.toString();
                            }
                            return true;
                        }
                        boolean unused2 = ActivityThreadProxy.this.DEBUG;
                        SystemHandlerStrategy systemHandlerStrategyC = j.c();
                        if (systemHandlerStrategyC.isEnabled()) {
                            if (systemHandlerStrategyC.exceptionMatch(name, message2, th2)) {
                                if (ActivityThreadProxy.this.DEBUG) {
                                    th2.toString();
                                }
                                return true;
                            }
                            if (ActivityThreadProxy.this.DEBUG) {
                                th2.toString();
                            }
                        }
                    }
                } catch (Throwable unused3) {
                }
                throw th2;
            }
        }
    }

    private ActivityThreadProxy() {
    }

    public static ActivityThreadProxy getInstance() {
        if (sInstance == null) {
            synchronized (ActivityThreadProxy.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ActivityThreadProxy();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    private void hookActivityThreadHandlerImpl() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mH");
            declaredField.setAccessible(true);
            Handler handler = (Handler) declaredField.get(objInvoke);
            Field declaredField2 = Handler.class.getDeclaredField("mCallback");
            declaredField2.setAccessible(true);
            declaredField2.set(handler, new H(handler, (Handler.Callback) declaredField2.get(handler)));
        } catch (Throwable th2) {
            if (this.DEBUG) {
                th2.toString();
            }
        }
    }

    public void hookActivityThreadHandler() {
        try {
            f.f().getClass();
            if (Build.VERSION.SDK_INT <= 30) {
                hookActivityThreadHandlerImpl();
            }
        } catch (Throwable unused) {
        }
    }
}
