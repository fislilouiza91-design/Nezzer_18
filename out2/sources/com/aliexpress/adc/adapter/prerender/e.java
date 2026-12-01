package com.aliexpress.adc.adapter.prerender;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestManager;
import com.aliexpress.adc.manifest.model.ManifestModel;
import com.aliexpress.adc.utils.TaskUtil;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements ManifestManager.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ bs.a a;
    public final /* synthetic */ String b;
    public final /* synthetic */ f.a c;

    public e(bs.a aVar, String str, f.a aVar2) {
        this.a = aVar;
        this.b = str;
        this.c = aVar2;
    }

    public static void b(ManifestModel manifestModel, bs.a aVar, String str, f.a aVar2) {
        bs.a aVar3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1180393838")) {
            iSurgeon.surgeon$dispatch("1180393838", new Object[]{manifestModel, aVar, str, aVar2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$url");
        kotlin.jvm.internal.i.f(aVar2, "this$0");
        String pageModelHtml = manifestModel != null ? manifestModel.getPageModelHtml() : null;
        if (pageModelHtml == null || TextUtils.isEmpty(pageModelHtml)) {
            aVar3 = aVar;
            aVar3.loadUrl(str, null);
        } else {
            aVar3 = aVar;
            aVar3.loadDataWithBaseURL(str, pageModelHtml, "text/html", "utf-8", str);
        }
        aVar2.g(aVar3, "hasHtml", String.valueOf(!TextUtils.isEmpty(pageModelHtml)));
    }

    @Override // com.aliexpress.adc.manifest.ManifestManager.b
    public final void a(@Nullable final ManifestModel manifestModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666920309")) {
            iSurgeon.surgeon$dispatch("1666920309", new Object[]{this, manifestModel});
            return;
        }
        final bs.a aVar = this.a;
        final String str = this.b;
        final f.a aVar2 = this.c;
        TaskUtil.l(new Runnable() { // from class: com.aliexpress.adc.adapter.prerender.d
            @Override // java.lang.Runnable
            public final void run() {
                e.b(manifestModel, aVar, str, aVar2);
            }
        });
    }
}
