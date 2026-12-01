package ol;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.alibaba.sdk.android.media.utils.NetState;
import kotlin.jvm.internal.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static NetState f64880e = NetState.NET_2G;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile i f64881f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f64882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f64883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TelephonyManager f64884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f64885d = new a();

    public class a extends PhoneStateListener {
        public a() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onDataConnectionStateChanged(int i12, int i13) {
            if (i.f64880e == NetState.NET_WIFI) {
                return;
            }
            if (i12 != 0) {
                if (i12 == 1 || i12 == 2) {
                    NetState netStateD = o.d(i.this.f64882a);
                    if (netStateD != null) {
                        i.f64880e = netStateD;
                        return;
                    }
                    return;
                }
                if (i12 != 3) {
                    return;
                }
            }
            i.f64880e = NetState.NET_NO;
        }
    }

    public static class b extends BroadcastReceiver {

        public class a implements Runnable {
            @Override // java.lang.Runnable
            public final void run() {
                if (i.f64881f != null) {
                    NetState netStateD = o.d(i.f64881f.f64882a);
                    if (netStateD == null) {
                        netStateD = i.f64880e;
                    }
                    i.f64880e = netStateD;
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            new Thread(new a()).start();
        }
    }

    public i(Application application) {
        Context applicationContext = application.getApplicationContext();
        this.f64882a = applicationContext;
        this.f64884c = (TelephonyManager) applicationContext.getSystemService("phone");
        NetState netStateD = o.d(applicationContext);
        f64880e = netStateD;
        if (netStateD == null) {
            f64880e = NetState.NET_NO;
        }
        this.f64883b = new b();
    }
}
