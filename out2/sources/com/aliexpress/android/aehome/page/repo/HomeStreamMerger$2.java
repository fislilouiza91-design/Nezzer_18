package com.aliexpress.android.aehome.page.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function0;", InitSecurityBridge.BLANK_STRING, "it", "Lkotlin/l;", "invoke", "(Lkv1/a;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class HomeStreamMerger$2 extends Lambda implements kv1.l<kv1.a<? extends String>, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HomeStreamMerger$2 INSTANCE = new HomeStreamMerger$2();

    public HomeStreamMerger$2() {
        super(1);
    }

    public final void invoke(@NotNull kv1.a<String> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1825357678")) {
            iSurgeon.surgeon$dispatch("-1825357678", new Object[]{this, aVar});
        } else {
            kotlin.jvm.internal.i.f(aVar, "it");
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((kv1.a<String>) obj);
        return kotlin.l.a;
    }
}
