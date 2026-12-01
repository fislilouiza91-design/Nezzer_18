package y;

import android.taobao.windvane.jsbridge.WVCallMethodContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.appmonitor.offline.TempEvent;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WVCallMethodContext f17026a;

    public o(WVCallMethodContext wVCallMethodContext) {
        this.f17026a = wVCallMethodContext;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = new HashMap();
        WVCallMethodContext wVCallMethodContext = this.f17026a;
        map.put(TempEvent.TAG_MODULE, wVCallMethodContext.objectName);
        map.put(WVPluginManager.KEY_METHOD, wVCallMethodContext.methodName);
        map.put("params", wVCallMethodContext.params);
        android.taobao.windvane.webview.h hVar = wVCallMethodContext.webview;
        if (hVar != null) {
            map.put("url", hVar.getUrl());
        }
        ke.i.u("AEWindVaneMethodCall", map);
    }
}
