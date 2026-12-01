package com.aliexpress.common.util;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ToastUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public enum ToastType {
        INFO("toast_info"),
        ERROR("toast_error"),
        FATAL("toast_fatal");

        String iconName;

        ToastType(String str) {
            this.iconName = str;
        }

        public String getIconName() {
            return this.iconName;
        }
    }

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static Field f25298a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static Field f25299b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static boolean f25300c = false;

        /* JADX INFO: renamed from: com.aliexpress.common.util.ToastUtil$a$a, reason: collision with other inner class name */
        public static class HandlerC0214a extends Handler {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Handler f25301a;

            public HandlerC0214a(Handler handler) {
                this.f25301a = handler;
            }

            @Override // android.os.Handler
            public final void dispatchMessage(Message message) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1463184156")) {
                    iSurgeon.surgeon$dispatch("-1463184156", new Object[]{this, message});
                    return;
                }
                try {
                    super.dispatchMessage(message);
                } catch (Exception e12) {
                    e12.toString();
                }
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "607871058")) {
                    iSurgeon.surgeon$dispatch("607871058", new Object[]{this, message});
                    return;
                }
                Handler handler = this.f25301a;
                if (handler != null) {
                    handler.handleMessage(message);
                }
            }
        }

        public static void a(Toast toast) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2092857862")) {
                iSurgeon.surgeon$dispatch("2092857862", new Object[]{toast});
            } else {
                try {
                    b(toast);
                } catch (Throwable unused) {
                }
            }
        }

        public static void b(Toast toast) {
            Object obj;
            Handler handler;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "110279878")) {
                iSurgeon.surgeon$dispatch("110279878", new Object[]{toast});
                return;
            }
            if (toast == null) {
                return;
            }
            int i12 = Build.VERSION.SDK_INT;
            if (i12 == 25 || i12 == 24) {
                try {
                    if (!f25300c) {
                        synchronized (a.class) {
                            try {
                                if (!f25300c) {
                                    Field declaredField = Toast.class.getDeclaredField("mTN");
                                    f25298a = declaredField;
                                    declaredField.setAccessible(true);
                                    Field declaredField2 = f25298a.getType().getDeclaredField("mHandler");
                                    f25299b = declaredField2;
                                    declaredField2.setAccessible(true);
                                    f25300c = true;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    Field field = f25298a;
                    if (field == null || f25299b == null || (obj = field.get(toast)) == null || (handler = (Handler) f25299b.get(obj)) == null) {
                        return;
                    }
                    f25299b.set(obj, new HandlerC0214a(handler));
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void a(Toast toast) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "349145398")) {
            iSurgeon.surgeon$dispatch("349145398", new Object[]{toast});
        } else {
            a.a(toast);
            toast.show();
        }
    }

    public static void b(Context context, int i12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850426690")) {
            iSurgeon.surgeon$dispatch("-1850426690", new Object[]{context, str, Integer.valueOf(i12)});
            return;
        }
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        Toast toastMakeText = Toast.makeText(context.getApplicationContext(), str, i12);
        a.a(toastMakeText);
        if (toastMakeText != null) {
            toastMakeText.show();
        }
    }

    public static void c(Context context, String str, ToastType toastType, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "609068541")) {
            iSurgeon.surgeon$dispatch("609068541", new Object[]{context, str, toastType, Integer.valueOf(i12)});
            return;
        }
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        Toast toastMakeText = Toast.makeText(context.getApplicationContext(), str, i12);
        a.a(toastMakeText);
        if (toastMakeText != null) {
            toastMakeText.show();
        }
    }

    public static void d(Context context, int i12, ToastType toastType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922803635")) {
            iSurgeon.surgeon$dispatch("-1922803635", new Object[]{context, Integer.valueOf(i12), toastType});
        } else {
            if (context == null || context.getResources() == null) {
                return;
            }
            c(context, context.getResources().getString(i12), toastType, 1);
        }
    }

    public static void e(Context context, String str, ToastType toastType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "348205922")) {
            iSurgeon.surgeon$dispatch("348205922", new Object[]{context, str, toastType});
        } else {
            c(context, str, toastType, 1);
        }
    }

    public static void f(Context context, int i12, ToastType toastType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148220253")) {
            iSurgeon.surgeon$dispatch("1148220253", new Object[]{context, Integer.valueOf(i12), toastType});
        } else {
            if (context == null || context.getResources() == null) {
                return;
            }
            c(context, context.getResources().getString(i12), toastType, 0);
        }
    }

    public static void g(Context context, String str, ToastType toastType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094228910")) {
            iSurgeon.surgeon$dispatch("-2094228910", new Object[]{context, str, toastType});
        } else {
            c(context, str, toastType, 0);
        }
    }
}
