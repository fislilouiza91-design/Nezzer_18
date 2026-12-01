package dr1;

import android.text.TextUtils;
import com.t.u.datasource.local.UpdateInfo;
import com.t.u.types.PatchType;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j extends c {
    public final /* synthetic */ o b;
    public final /* synthetic */ PatchType c;
    public final /* synthetic */ UpdateInfo.UpdateData d;
    public final /* synthetic */ i e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(i iVar, o oVar, o oVar2, PatchType patchType, boolean z, UpdateInfo.UpdateData updateData) {
        super(oVar);
        this.e = iVar;
        this.b = oVar2;
        this.c = patchType;
        this.d = updateData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map<String, UpdateInfo.UpdateData> map;
        o oVar = this.b;
        if (oVar != null) {
            try {
                h.a.equals(this.c.getKey());
                UpdateInfo.UpdateData updateData = this.d;
                oVar.b(updateData.value, updateData.from);
            } catch (Throwable th) {
                th.printStackTrace();
                i iVar = this.e;
                UpdateInfo.UpdateData updateData2 = this.d;
                PatchType patchType = this.c;
                synchronized (iVar) {
                    try {
                        if (TextUtils.isEmpty(updateData2.subFrom)) {
                            return;
                        }
                        String str = updateData2.subFrom;
                        String str2 = h.a;
                        if (str.equals("cache")) {
                            UpdateInfo updateInfoA = hr1.a.b(i.g).a();
                            if (updateInfoA != null && (map = updateInfoA.updateList) != null) {
                                map.remove(patchType.getKey());
                            }
                            hr1.a.b(i.g).c(updateInfoA);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }
}
