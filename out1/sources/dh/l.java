package dh;

import android.text.TextUtils;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.aliexpresshd.notification.Seid;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Seid a(PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5413642")) {
            return (Seid) iSurgeon.surgeon$dispatch("-5413642", new Object[]{pushMessageExt});
        }
        try {
            if (TextUtils.isEmpty(pushMessageExt.getSeid())) {
                return null;
            }
            Seid seid = (Seid) JSON.parseObject(pushMessageExt.getSeid(), Seid.class);
            sf.a.a("push_flow_", "parseSeid,bizType: " + seid.getBizType() + ",bizCode:" + seid.getBizCode());
            return seid;
        } catch (Throwable th2) {
            sf.a.b("push_flow_", "parseSeid error, " + th2.getMessage());
            HashMap map = new HashMap();
            androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), CodeInputView.EMPTY_TEXT, map, AHESnapshotModel.KEY_ERROR_MSG);
            aj1.j.f("Page_Push", "ParseSeid_Error", map);
            return null;
        }
    }
}
