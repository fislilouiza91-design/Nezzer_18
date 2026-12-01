package android.taobao.windvane.extra.jsbridge;

import android.content.Context;
import c1.n;
import com.iap.ac.android.common.timesync.component.ITimeSyncCallback;
import com.taobao.accs.base.TaoBaseService;
import z0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVACCSService extends TaoBaseService {
    private static final String TAG = "CallbackService";
    private Context mContext = null;

    @Override // com.taobao.accs.base.AccsDataListener
    public void onBind(String str, int i12, TaoBaseService.ExtraInfo extraInfo) {
        n.a();
    }

    @Override // com.taobao.accs.base.TaoBaseService, com.taobao.accs.base.AccsDataListener
    public void onConnected(TaoBaseService.ConnectInfo connectInfo) {
        d.c().d(5002);
        n.a();
    }

    @Override // com.taobao.accs.base.TaoBaseService, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mContext = this;
        n.a();
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        if (n.e()) {
            n.f();
        }
        d.c().e(ITimeSyncCallback.TIME_SYNC_RPC_ERROR, null, null, str, bArr);
    }

    @Override // com.taobao.accs.base.TaoBaseService, com.taobao.accs.base.AccsDataListener
    public void onDisconnected(TaoBaseService.ConnectInfo connectInfo) {
        d.c().d(5003);
        n.a();
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onResponse(String str, String str2, int i12, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        n.a();
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onSendData(String str, String str2, int i12, TaoBaseService.ExtraInfo extraInfo) {
        n.a();
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onUnbind(String str, int i12, TaoBaseService.ExtraInfo extraInfo) {
        n.a();
    }
}
