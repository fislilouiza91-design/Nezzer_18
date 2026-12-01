package zm1;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.pdo.MessageDO;
import com.taobao.message.kit.util.Env;
import com.taobao.message.uicommon.model.Event;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public FragmentActivity a;
    public f b;
    public e c;

    public final e a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2118923184") ? (e) iSurgeon.surgeon$dispatch("-2118923184", new Object[]{this}) : this.c;
    }

    public final String b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2059969178") ? (String) iSurgeon.surgeon$dispatch("2059969178", new Object[]{this, Integer.valueOf(i)}) : this.a.getString(i);
    }

    public final void c(Event event, MessageDO messageDO, ArrayList arrayList, ArrayList arrayList2, go1.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-201651470")) {
            iSurgeon.surgeon$dispatch("-201651470", new Object[]{this, event, messageDO, arrayList, arrayList2, bVar});
            return;
        }
        if (arrayList.size() == arrayList2.size() && arrayList.size() > 0) {
            if (Env.isDebug()) {
                arrayList.add("internal_debug_info");
                arrayList2.add("show debug info");
            }
            HashMap map = new HashMap();
            String[] strArr = new String[arrayList.size()];
            int i = 0;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                map.put(Integer.valueOf(i), Integer.valueOf(i2));
                strArr[i] = (String) arrayList2.get(i2);
                i++;
            }
            if (i == 0) {
                return;
            }
            new AlertDialog.Builder(this.a).setItems(strArr, new g(this, map, arrayList, messageDO, bVar, event)).show();
            kp1.a.v(messageDO);
        }
    }
}
