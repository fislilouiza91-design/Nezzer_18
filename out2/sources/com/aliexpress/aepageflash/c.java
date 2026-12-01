package com.aliexpress.aepageflash;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.track.PageFlashTrackUtil;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements b61.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PageFlashCenter a;
    public final /* synthetic */ IPageFlash b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ String d;
    public final /* synthetic */ js.c e;
    public final /* synthetic */ String f;
    public final /* synthetic */ gx0.a g;

    public c(PageFlashCenter pageFlashCenter, IPageFlash iPageFlash, Object obj, String str, js.c cVar, String str2, gx0.a aVar) {
        this.a = pageFlashCenter;
        this.b = iPageFlash;
        this.c = obj;
        this.d = str;
        this.e = cVar;
        this.f = str2;
        this.g = aVar;
    }

    public final void onBusinessResult(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899336117")) {
            iSurgeon.surgeon$dispatch("-899336117", new Object[]{this, businessResult});
            return;
        }
        int i = businessResult.mResultCode;
        js.c cVar = this.e;
        String str = this.d;
        String str2 = this.f;
        PageFlashCenter pageFlashCenter = this.a;
        if (i != 0 || businessResult.getData() == null) {
            PageFlashTrackUtil.a aVar = PageFlashTrackUtil.b;
            aVar.g(str, cVar.b(), aVar.a(businessResult), false);
        } else {
            IPageFlash iPageFlash = this.b;
            iPageFlash.onReceiveResponse(businessResult, this.c);
            PageFlashTrackUtil.a aVar2 = PageFlashTrackUtil.b;
            aVar2.g(str, cVar.b(), aVar2.a(businessResult), true);
            pageFlashCenter.A(str, iPageFlash, str2, businessResult.getData());
        }
        gx0.a aVar3 = this.g;
        if (aVar3 != null) {
            aVar3.onBusinessResult(businessResult);
        }
        pageFlashCenter.e.remove(str2);
        LinkedHashSet linkedHashSet = pageFlashCenter.g;
        if (linkedHashSet.size() > 10000) {
            linkedHashSet.clear();
        }
        linkedHashSet.add(str2);
    }
}
