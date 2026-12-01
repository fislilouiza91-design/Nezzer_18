package dx1;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g extends Handler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static g f51791b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<lib.android.paypal.com.magnessdk.b> f51792a;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51793a;

        static {
            int[] iArr = new int[lib.android.paypal.com.magnessdk.c.h.EnumC0744c.values().length];
            f51793a = iArr;
            try {
                iArr[lib.android.paypal.com.magnessdk.c.h.EnumC0744c.GET_REQUEST_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f51793a[lib.android.paypal.com.magnessdk.c.h.EnumC0744c.GET_REQUEST_SUCCEEDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f51793a[lib.android.paypal.com.magnessdk.c.h.EnumC0744c.GET_REQUEST_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f51793a[lib.android.paypal.com.magnessdk.c.h.EnumC0744c.POST_REQUEST_STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f51793a[lib.android.paypal.com.magnessdk.c.h.EnumC0744c.POST_REQUEST_SUCCEEDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f51793a[lib.android.paypal.com.magnessdk.c.h.EnumC0744c.POST_REQUEST_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        lib.android.paypal.com.magnessdk.c.h.EnumC0744c enumC0744cA;
        if (this.f51792a.get() == null || (enumC0744cA = lib.android.paypal.com.magnessdk.c.h.EnumC0744c.a(message.what)) == null) {
            return;
        }
        switch (a.f51793a[enumC0744cA.ordinal()]) {
            case 1:
                lib.android.paypal.com.magnessdk.c.h.d.RAMP_CONFIG_URL.toString();
                boolean z12 = lib.android.paypal.com.magnessdk.log.a.f61099a;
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
        boolean z13 = lib.android.paypal.com.magnessdk.log.a.f61099a;
    }
}
