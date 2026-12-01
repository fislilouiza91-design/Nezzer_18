package rm0;

import android.widget.Toast;
import com.alibaba.global.payment.ui.viewholder2.b1;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.cointask.account.data.RefreshReason;
import com.google.android.play.core.splitinstall.internal.d0;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g implements z0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f67543a;

    public g(b1 b1Var) {
        this.f67543a = b1Var;
    }

    @Override // z0.b
    public final z0.c onEvent(int i12, z0.a aVar, Object... objArr) {
        boolean zEquals;
        if (i12 == 3005) {
            if (objArr.length == 0 || objArr[0] == null) {
                zEquals = false;
            } else {
                try {
                    zEquals = "refreshCoinNum".equals(new JSONObject(objArr[0].toString()).optString("event"));
                } catch (Throwable unused) {
                    zEquals = false;
                }
            }
            if (zEquals) {
                qm0.c.a aVar2 = (qm0.c.a) this.f67543a.f13691a;
                ol.g.a("h5 refreshCoinNum event");
                if (d0.e()) {
                    try {
                        AEApp aEApp = com.aidc.immortal.a.f8351a;
                        if (aEApp != null) {
                            Toast.makeText(aEApp, "金币：收到 refreshCoinNum，开始刷新余额", 0).show();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                aVar2.f66629d.g(RefreshReason.ASSET_CHANGED, "AEHomePage", null, null);
                return new z0.c(true);
            }
        }
        return null;
    }
}
