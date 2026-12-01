package b40;

import aj1.j;
import android.app.Activity;
import android.content.SharedPreferences;
import c40.l;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.aliexpress.android.aehome.page.NewHomeFragment;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                String str = (String) this.b;
                try {
                    HashMap map = new HashMap();
                    map.put("globalTrack", str);
                    map.put("fatigueTz", t30.a.b());
                    j.c("Page_Houyi", "Global_Track", map);
                } catch (Throwable th) {
                    l.b("PoplayerTrack_trackGlobalTrack", th);
                    LogUtil.e("PoplayerTrack", "trackGlobalTrack", th, new Object[0]);
                    return;
                }
                break;
            case 1:
                MainActivity.N((MainActivity) this.b);
                break;
            case 2:
                NewHomeFragment.F2((NewHomeFragment) this.b);
                break;
            case 3:
                AIProductDetailFragment.Z2((AIProductDetailFragment) this.b);
                break;
            case 4:
                i8.e.a((Activity) this.b);
                break;
            default:
                r20.d.c((SharedPreferences) this.b);
                break;
        }
    }
}
