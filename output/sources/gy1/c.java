package gy1;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f54162b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f54161a = i12;
        this.f54162b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f54161a) {
            case 0:
                ((b) this.f54162b).d();
                break;
            default:
                c1.b.h("wv_main_config", "locale", ((JSONObject) this.f54162b).toString());
                break;
        }
    }
}
