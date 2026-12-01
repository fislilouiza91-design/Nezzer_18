package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class AISkuPanelFragment$registerEventBus$1 extends FunctionReferenceImpl implements kv1.q<String, String, Double, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AISkuPanelFragment$registerEventBus$1(Object obj) {
        super(3, obj, AISkuPanelFragment.class, "popHalfH5Page", "popHalfH5Page(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((String) obj, (String) obj2, (Double) obj3);
        return kotlin.l.a;
    }

    public final void invoke(@Nullable String str, @Nullable String str2, @Nullable Double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851145430")) {
            iSurgeon.surgeon$dispatch("1851145430", new Object[]{this, str, str2, d});
        } else {
            AISkuPanelFragment.n3((AISkuPanelFragment) ((CallableReference) this).receiver, str, str2, d);
        }
    }
}
