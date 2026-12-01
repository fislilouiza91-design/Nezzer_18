package dr1;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.t.u.datasource.local.UpdateInfo;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ i b;

    public k(i iVar, boolean z) {
        this.b = iVar;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.b;
        boolean z = this.a;
        boolean z2 = !z;
        iVar.getClass();
        if (z) {
            UpdateInfo updateInfoA = hr1.a.b(i.g).a();
            iVar.a.getClass();
            ar1.d dVar = i.h;
            String str = h.a;
            String strB = dVar.b("android_update", "update_cache_hour", ConnectionServiceManager.TYPE_NONE);
            long jIntValue = (TextUtils.isEmpty(strB) || !TextUtils.isDigitsOnly(strB)) ? 0L : Integer.valueOf(strB).intValue() * 3600000;
            String str2 = null;
            if (0 != jIntValue && updateInfoA != null && updateInfoA.lastUpdateTime > 0 && or1.c.b().equals(updateInfoA.appVersion) && updateInfoA.updateList.size() != 0 && System.currentTimeMillis() - updateInfoA.lastUpdateTime < jIntValue) {
                Map<String, UpdateInfo.UpdateData> map = updateInfoA.updateList;
                if (map != null) {
                    for (UpdateInfo.UpdateData updateData : map.values()) {
                        String str3 = h.a;
                        updateData.subFrom = "cache";
                        str2 = updateData.from;
                    }
                }
                String str4 = str2;
                String str5 = h.a;
                iVar.a(str4, "cache", z, JSON.toJSONString(updateInfoA), new String[0]);
            } else {
                hr1.a aVarB = hr1.a.b(i.g);
                aVarB.b = null;
                hr1.a.d("", aVarB.a);
                iVar.g(z2);
            }
        } else {
            i.h.getClass();
            iVar.g(true);
        }
        this.b.f = false;
    }
}
