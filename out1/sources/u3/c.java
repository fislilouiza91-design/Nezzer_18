package u3;

import com.taobao.application.common.Apm;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Apm.OnApmEventListener {
    public final void onEvent(int i10) {
        if (i10 == 1) {
            d.c();
        } else {
            if (i10 != 2) {
                return;
            }
            d.d();
        }
    }
}
