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
    public static NetState e = NetState.NET_2G;
    public static volatile i f;
    public final Context a;
    public final b b;
    public final TelephonyManager c;
    public final a d = new a();

    public class a extends PhoneStateListener {
        public a() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onDataConnectionStateChanged(int i, int i2) {
            if (i.e == NetState.NET_WIFI) {
                return;
            }
            if (i != 0) {
                if (i == 1 || i == 2) {
                    NetState netStateD = o.d(i.this.a);
                    if (netStateD != null) {
                        i.e = netStateD;
                        return;
                    }
                    return;
                }
                if (i != 3) {
                    return;
                }
            }
            i.e = NetState.NET_NO;
        }
    }

    public static class b extends BroadcastReceiver {

        public class a implements Runnable {
            @Override // java.lang.Runnable
            public final void run() {
                if (i.f != null) {
                    NetState netStateD = o.d(i.f.a);
                    if (netStateD == null) {
                        netStateD = i.e;
                    }
                    i.e = netStateD;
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
        this.a = applicationContext;
        this.c = (TelephonyManager) applicationContext.getSystemService("phone");
        NetState netStateD = o.d(applicationContext);
        e = netStateD;
        if (netStateD == null) {
            e = NetState.NET_NO;
        }
        this.b = new b();
    }
}
