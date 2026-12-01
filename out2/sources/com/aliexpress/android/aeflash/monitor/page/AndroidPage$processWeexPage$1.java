package com.aliexpress.android.aeflash.monitor.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.utils.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "<anonymous>", "()V"}, k = 3, mv = {1, 5, 1})
public final class AndroidPage$processWeexPage$1 extends Lambda implements kv1.a<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ AndroidPage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidPage$processWeexPage$1(AndroidPage androidPage) {
        super(0);
        this.this$0 = androidPage;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m184invoke();
        return l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m184invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "464474689")) {
            iSurgeon.surgeon$dispatch("464474689", new Object[]{this});
        } else {
            e eVar = e.a;
            eVar.b(eVar.d(), i.l(this.this$0.i, "weex url is "));
        }
    }
}
