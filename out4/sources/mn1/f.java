package mn1;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.r0;
import com.taobao.message.kit.util.MessageLog;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements d5.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void onNotificationListener(d5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "107666221")) {
            iSurgeon.surgeon$dispatch("107666221", new Object[]{this, cVar});
            return;
        }
        ArrayList<AHETemplateItem> arrayList = cVar.b;
        if (arrayList == null || arrayList.isEmpty()) {
            MessageLog.d("AHEMsgCardTemplateManager", "download template success");
            return;
        }
        MessageLog.e("AHEMsgCardTemplateManager", "download template failed, failedTemplateItems:" + arrayList);
        HashMap map = new HashMap();
        for (AHETemplateItem aHETemplateItem : arrayList) {
            map.put(aHETemplateItem.name, a50.a.d(new StringBuilder(), aHETemplateItem.version, ""));
        }
        r0.b("im_ahe_template_pre_download_failed", map);
    }
}
