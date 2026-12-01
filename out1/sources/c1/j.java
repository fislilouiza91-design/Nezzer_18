package c1;

import android.os.Handler;
import com.ahe.jscore.sdk.api.AHECallBackContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements i.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f4587a;

    public j(Handler handler) {
        this.f4587a = handler;
    }

    @Override // c1.i.b
    public final void error(String str) {
        Handler handler = this.f4587a;
        if (handler != null) {
            handler.sendEmptyMessage(405);
        }
    }

    @Override // c1.i.b
    public final void success() {
        Handler handler = this.f4587a;
        if (handler != null) {
            handler.sendEmptyMessage(AHECallBackContext.FAIL_CODE_404);
        }
    }
}
