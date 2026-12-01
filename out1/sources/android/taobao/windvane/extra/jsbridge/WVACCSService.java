package android.taobao.windvane.extra.jsbridge;

import android.content.Context;
import c1.n;
import com.taobao.accs.base.TaoBaseService;
import z0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVACCSService extends TaoBaseService {
    private static final String TAG = "CallbackService";
    private Context mContext = null;

    public void onBind(String str, int i10, TaoBaseService.ExtraInfo extraInfo) {
        n.a();
    }

    public void onConnected(TaoBaseService.ConnectInfo connectInfo) {
        d.c().d(5002);
        n.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super.onCreate();
        this.mContext = this;
        n.a();
    }

    public void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        if (n.e()) {
            n.f();
        }
        d.c().e(5001, null, null, str, bArr);
    }

    public void onDisconnected(TaoBaseService.ConnectInfo connectInfo) {
        d.c().d(5003);
        n.a();
    }

    public void onResponse(String str, String str2, int i10, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        n.a();
    }

    public void onSendData(String str, String str2, int i10, TaoBaseService.ExtraInfo extraInfo) {
        n.a();
    }

    public void onUnbind(String str, int i10, TaoBaseService.ExtraInfo extraInfo) {
        n.a();
    }
}
