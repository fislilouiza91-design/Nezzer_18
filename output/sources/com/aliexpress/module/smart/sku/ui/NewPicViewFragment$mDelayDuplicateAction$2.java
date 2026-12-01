package com.aliexpress.module.smart.sku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import dh0.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ldh0/h;", AbilitySpanImpl.INVOKE, "()Ldh0/h;", "<anonymous>"}, k = 3, mv = {1, 4, 1})
public final class NewPicViewFragment$mDelayDuplicateAction$2 extends Lambda implements kv1.a<h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final NewPicViewFragment$mDelayDuplicateAction$2 INSTANCE = new NewPicViewFragment$mDelayDuplicateAction$2();

    public NewPicViewFragment$mDelayDuplicateAction$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kv1.a
    @NotNull
    public final h invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-330304315") ? (h) iSurgeon.surgeon$dispatch("-330304315", new Object[]{this}) : new h();
    }
}
