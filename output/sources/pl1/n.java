package pl1;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f65834a;

    public n(q qVar) {
        this.f65834a = qVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message == null || message.what != 1001) {
            return false;
        }
        this.f65834a.b(8002003);
        return true;
    }
}
