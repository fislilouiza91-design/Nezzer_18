package s;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alipay.alipaysecuritysdk.rds.v2.face.RDSClient;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f15699a;

    public f(h hVar) {
        this.f15699a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f15699a;
        while (!hVar.f15703c.isEmpty()) {
            try {
                if (hVar.f15703c.pollFirst() != null) {
                    hVar.f15702b = CodeInputView.EMPTY_TEXT;
                    if (RDSClient.isDebug()) {
                        String str = hVar.f15702b;
                    } else {
                        continue;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        hVar.f15704d = null;
    }
}
