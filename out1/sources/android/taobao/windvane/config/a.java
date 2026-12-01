package android.taobao.windvane.config;

import android.taobao.windvane.connect.e;
import c1.n;
import com.alibaba.analytics.core.model.Log;
import java.io.UnsupportedEncodingException;
import y.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends android.taobao.windvane.connect.c<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WVConfigUpdateCallback f232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f233b;

    public a(f fVar, WVConfigUpdateCallback wVConfigUpdateCallback, String str) {
        this.f232a = wVConfigUpdateCallback;
        this.f233b = str;
    }

    @Override // android.taobao.windvane.connect.c
    public final void onError(int i10, String str) {
        WVConfigUpdateCallback wVConfigUpdateCallback = this.f232a;
        if (wVConfigUpdateCallback != null) {
            WVConfigManager.b bVar = (WVConfigManager.b) wVConfigUpdateCallback;
            bVar.a(this.f233b, str);
            bVar.b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR, 0);
        }
        n.a();
        super.onError(i10, str);
    }

    @Override // android.taobao.windvane.connect.c
    public final void onFinish(e eVar, int i10) {
        byte[] bArr;
        e eVar2 = eVar;
        WVConfigUpdateCallback wVConfigUpdateCallback = this.f232a;
        if (wVConfigUpdateCallback == null) {
            return;
        }
        if (eVar2 == null || (bArr = eVar2.f279c) == null) {
            ((WVConfigManager.b) wVConfigUpdateCallback).b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NULL_DATA, 0);
            return;
        }
        try {
            String str = new String(bArr, "utf-8");
            Log.DEFAULT_PRIORITY.equals(y.a.f16948m);
            int iB = f.b(str);
            if (iB <= 0) {
                ((WVConfigManager.b) wVConfigUpdateCallback).b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NO_VERSION, 0);
            } else {
                c1.b.h("wv_main_config", "commonwv-data", str);
                ((WVConfigManager.b) wVConfigUpdateCallback).b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, iB);
            }
        } catch (UnsupportedEncodingException e10) {
            ((WVConfigManager.b) wVConfigUpdateCallback).b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.ENCODING_ERROR, 0);
            e10.getMessage();
            n.g();
        }
    }
}
