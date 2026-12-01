package cr1;

import android.os.Process;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.t.u.datasource.local.UpdateInfo;
import com.taobao.agoo.control.data.BaseDO;
import dr1.i;
import dr1.o;
import java.util.Iterator;
import java.util.Map;
import kr1.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends c implements o {
    public boolean a;

    @Override // dr1.o
    public final void b(JSONObject jSONObject, String str) {
        UpdateInfo.UpdateData updateData;
        i.k.getClass();
        UpdateInfo updateInfoA = hr1.a.b(i.g).a();
        if (updateInfoA != null && (updateData = updateInfoA.updateList.get(BaseDO.JSON_CMD)) != null) {
            updateData.valid = false;
            hr1.a aVarB = hr1.a.b(i.g);
            aVarB.getClass();
            Map<String, UpdateInfo.UpdateData> map = updateInfoA.updateList;
            if (map != null) {
                UpdateInfo updateInfo = aVarB.b;
                if (updateInfo == null) {
                    aVarB.b = updateInfoA;
                } else {
                    updateInfo.updateList.putAll(map);
                }
                aVarB.b.updateList.remove(BaseDO.JSON_CMD);
                aVarB.b.lastUpdateTime = System.currentTimeMillis();
                hr1.a.d(JSON.toJSONString(aVarB.b), aVarB.a);
            }
        }
        try {
            Iterator it = jSONObject.getJSONArray("cmds").iterator();
            while (it.hasNext()) {
                if (((JSONObject) it.next()).containsValue("reset")) {
                    this.a = true;
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // kr1.c
    public final void e() {
        if (this.a) {
            this.a = false;
            Process.killProcess(Process.myPid());
        }
    }

    @Override // dr1.o
    public final void c(o.a aVar) {
    }
}
