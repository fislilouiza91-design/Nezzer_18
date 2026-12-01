package com.aliexpress.android.aehome.modules.searchBar.ui;

import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ahe/android/hybridengine/AHERootView;", "it", "Lkotlin/l;", "invoke", "(Lcom/ahe/android/hybridengine/AHERootView;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class AHEEngineAdapter$1 extends Lambda implements l<AHERootView, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AHEEngineAdapter$1 INSTANCE = new AHEEngineAdapter$1();

    public AHEEngineAdapter$1() {
        super(1);
    }

    public final void invoke(@NotNull AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777343847")) {
            iSurgeon.surgeon$dispatch("-777343847", new Object[]{this, aHERootView});
        } else {
            i.f(aHERootView, "it");
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AHERootView) obj);
        return kotlin.l.a;
    }
}
