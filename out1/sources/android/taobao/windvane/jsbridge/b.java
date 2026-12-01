package android.taobao.windvane.jsbridge;

import android.os.AsyncTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends AsyncTask<Void, Integer, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WVJsBridge.a f538a;

    public b(WVJsBridge.a aVar) {
        this.f538a = aVar;
    }

    @Override // android.os.AsyncTask
    public final Void doInBackground(Void[] voidArr) {
        WVJsBridge.a aVar = this.f538a;
        WVJsBridge.this.callMethod(aVar.f473a, aVar.f474b);
        return null;
    }
}
