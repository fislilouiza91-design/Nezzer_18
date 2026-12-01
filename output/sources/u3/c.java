package u3;

import com.taobao.application.common.Apm;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Apm.OnApmEventListener {
    @Override // com.taobao.application.common.IApmEventListener
    public final void onEvent(int i12) {
        if (i12 == 1) {
            d.c();
        } else {
            if (i12 != 2) {
                return;
            }
            d.d();
        }
    }
}
