package l51;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.windvane.plugin.AEPagePlugin;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f60524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f60525c;

    public /* synthetic */ a(Object obj, Object obj2, int i12) {
        this.f60523a = i12;
        this.f60524b = obj;
        this.f60525c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f60523a) {
            case 0:
                AEPagePlugin.m134hasCalendarPermissions$lambda8((AEPagePlugin) this.f60524b, (WVCallBackContext) this.f60525c);
                break;
            default:
                ((oa.a) this.f60524b).b((JSONObject) this.f60525c);
                break;
        }
    }
}
