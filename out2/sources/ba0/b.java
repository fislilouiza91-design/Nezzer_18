package ba0;

import android.app.Application;
import com.aliexpress.app.init.tasks.InitNetWorkUtil;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f.h((f) this.b);
                break;
            case 1:
                InitNetWorkUtil.onExcute$lambda$1((Application) this.b);
                break;
            default:
                SelectCountryFragmentV2.E2((SelectCountryFragmentV2) this.b);
                break;
        }
    }
}
