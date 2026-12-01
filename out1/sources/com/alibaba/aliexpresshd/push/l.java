package com.alibaba.aliexpresshd.push;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements d61.b<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ char f8783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NotificationExtendView f8784b;

    public l(NotificationExtendView notificationExtendView, char c10) {
        this.f8784b = notificationExtendView;
        this.f8783a = c10;
    }

    public final void a(d61.a<String> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-570462640")) {
            iSurgeon.surgeon$dispatch("-570462640", new Object[]{this, aVar});
        }
    }

    public final void b(d61.a<String> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1733712091")) {
            iSurgeon.surgeon$dispatch("-1733712091", new Object[]{this, aVar});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("buyerId", String.valueOf(j61.a.b().c().adminSeq));
            if (com.aliexpress.service.utils.x.e("NotificationTrendsEdm")) {
                return;
            }
            aj1.j.c(this.f8784b.getPage(), this.f8783a == 'Y' ? "NotificationTrendsEdm_Open" : "NotificationTrendsEdm_Closed", map);
        } catch (Exception e10) {
            eu0.i.a("NotificationExtendView_asyncUpdateMsgReceiveSettingExt", e10);
            com.aliexpress.service.utils.l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }
}
