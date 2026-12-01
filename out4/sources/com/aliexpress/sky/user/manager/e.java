package com.aliexpress.sky.user.manager;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.sky.auth.user.pojo.HouYiLaunchRuleResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ c a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "645091357")) {
                iSurgeon.surgeon$dispatch("645091357", new Object[]{this});
            } else {
                c.b(e.this.a, this.a, this.b);
            }
        }
    }

    public e(c cVar) {
        this.a = cVar;
    }

    public final Object run(d61.f.b bVar) {
        String displayType;
        String pageUrl;
        HouYiLaunchRuleResult.Content content;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2093834785")) {
            return iSurgeon.surgeon$dispatch("-2093834785", new Object[]{this, bVar});
        }
        try {
            HouYiLaunchRuleResult houYiLaunchRuleResult = (HouYiLaunchRuleResult) new b().request();
            com.aliexpress.service.utils.l.a("RegisterBenefitsManager", "HouYi request result: ".concat(houYiLaunchRuleResult != null ? "not null" : "null"), new Object[0]);
            if (houYiLaunchRuleResult == null || houYiLaunchRuleResult.getResult() == null || houYiLaunchRuleResult.getResult().isEmpty() || (content = ((HouYiLaunchRuleResult.ResultItem) houYiLaunchRuleResult.getResult().get(0)).getContent()) == null) {
                displayType = null;
                pageUrl = null;
            } else {
                pageUrl = content.getPageUrl();
                displayType = content.getDisplayType();
            }
            boolean zF = com.aliexpress.service.utils.x.f(pageUrl);
            c cVar = this.a;
            if (!zF) {
                com.aliexpress.service.utils.l.a("RegisterBenefitsManager", "pageUrl is empty, skip navigate", new Object[0]);
                cVar.i("pageUrl_empty", pageUrl, displayType);
            }
            if (com.aliexpress.service.utils.x.f(pageUrl)) {
                com.aliexpress.service.utils.l.a("RegisterBenefitsManager", "pageUrl=" + pageUrl + ", displayType=" + displayType, new Object[0]);
                c.a(cVar, pageUrl, displayType);
                new Handler(Looper.getMainLooper()).post(new a(pageUrl, displayType));
                return null;
            }
        } catch (Throwable th) {
            dm.j.a("RegisterBenefitsV2_request", th);
        }
        return null;
    }
}
