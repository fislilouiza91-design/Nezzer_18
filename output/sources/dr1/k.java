package dr1;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.t.u.datasource.local.UpdateInfo;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f51566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f51567b;

    public k(i iVar, boolean z12) {
        this.f51567b = iVar;
        this.f51566a = z12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f51567b;
        boolean z12 = this.f51566a;
        boolean z13 = !z12;
        iVar.getClass();
        if (z12) {
            UpdateInfo updateInfoA = hr1.a.b(i.f51549g).a();
            iVar.f51554a.getClass();
            ar1.d dVar = i.f51550h;
            String str = h.f51547a;
            String strB = dVar.b("android_update", "update_cache_hour", "0");
            long jIntValue = (TextUtils.isEmpty(strB) || !TextUtils.isDigitsOnly(strB)) ? 0L : Integer.valueOf(strB).intValue() * 3600000;
            String str2 = null;
            if (0 != jIntValue && updateInfoA != null && updateInfoA.lastUpdateTime > 0 && or1.c.b().equals(updateInfoA.appVersion) && updateInfoA.updateList.size() != 0 && System.currentTimeMillis() - updateInfoA.lastUpdateTime < jIntValue) {
                Map<String, UpdateInfo.UpdateData> map = updateInfoA.updateList;
                if (map != null) {
                    for (UpdateInfo.UpdateData updateData : map.values()) {
                        String str3 = h.f51547a;
                        updateData.subFrom = ManifestProperty.FetchType.CACHE;
                        str2 = updateData.from;
                    }
                }
                String str4 = str2;
                String str5 = h.f51547a;
                iVar.a(str4, ManifestProperty.FetchType.CACHE, z12, JSON.toJSONString(updateInfoA), new String[0]);
            } else {
                hr1.a aVarB = hr1.a.b(i.f51549g);
                aVarB.f55228b = null;
                hr1.a.d("", aVarB.f55227a);
                iVar.g(z13);
            }
        } else {
            i.f51550h.getClass();
            iVar.g(true);
        }
        this.f51567b.f51559f = false;
    }
}
