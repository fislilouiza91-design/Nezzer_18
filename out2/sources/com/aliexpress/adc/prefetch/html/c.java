package com.aliexpress.adc.prefetch.html;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ Ref.ObjectRef<b.C0022b> b;
    public final /* synthetic */ f.a c;

    public c(String str, Ref.ObjectRef objectRef, f.a aVar) {
        this.a = str;
        this.b = objectRef;
        this.c = aVar;
    }

    public final void a(@NotNull b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "721664717")) {
            iSurgeon.surgeon$dispatch("721664717", new Object[]{this, aVar});
            return;
        }
        boolean zD = aVar.d();
        Ref.ObjectRef<b.C0022b> objectRef = this.b;
        String str = this.a;
        if (zD) {
            com.aliexpress.adc.utils.d.e("CdnHtmlDownLoadHelper downloadCdnHtml success, pageId = " + str);
            ((b.C0022b) objectRef.element).b(3);
        } else {
            StringBuilder sbA = androidx.appcompat.view.a.a("CdnHtmlDownLoadHelper downloadCdnHtml fail, pageId = ", str, " , errorMsg = ");
            sbA.append(aVar.b());
            com.aliexpress.adc.utils.d.e(sbA.toString());
            ((b.C0022b) objectRef.element).b(2);
        }
        this.c.a(aVar);
    }
}
