package dx1;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g extends Handler {
    public static g b;
    public WeakReference<lib.android.paypal.com.magnessdk.b> a;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[lib.android.paypal.com.magnessdk.c.h.EnumC0121c.values().length];
            a = iArr;
            try {
                iArr[lib.android.paypal.com.magnessdk.c.h.EnumC0121c.GET_REQUEST_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[lib.android.paypal.com.magnessdk.c.h.EnumC0121c.GET_REQUEST_SUCCEEDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[lib.android.paypal.com.magnessdk.c.h.EnumC0121c.GET_REQUEST_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[lib.android.paypal.com.magnessdk.c.h.EnumC0121c.POST_REQUEST_STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[lib.android.paypal.com.magnessdk.c.h.EnumC0121c.POST_REQUEST_SUCCEEDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[lib.android.paypal.com.magnessdk.c.h.EnumC0121c.POST_REQUEST_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        lib.android.paypal.com.magnessdk.c.h.EnumC0121c enumC0121cA;
        if (this.a.get() == null || (enumC0121cA = lib.android.paypal.com.magnessdk.c.h.EnumC0121c.a(message.what)) == null) {
            return;
        }
        switch (a.a[enumC0121cA.ordinal()]) {
            case 1:
                lib.android.paypal.com.magnessdk.c.h.d.RAMP_CONFIG_URL.toString();
                boolean z = lib.android.paypal.com.magnessdk.log.a.a;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            default:
                return;
        }
        Objects.toString(message.obj);
        boolean z2 = lib.android.paypal.com.magnessdk.log.a.a;
    }
}
