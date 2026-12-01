package com.aliexpress.module.global.payment.wallet.binding;

import androidx.databinding.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/l;", AbilitySpanImpl.INVOKE, "(Z)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class WalletInputLayoutBinding$setValidAttrChanged$newValue$1 extends Lambda implements l<Boolean, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ h $validAttrChanged;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletInputLayoutBinding$setValidAttrChanged$newValue$1(h hVar) {
        super(1);
        this.$validAttrChanged = hVar;
    }

    @Override // kv1.l
    public /* bridge */ /* synthetic */ kotlin.l invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return kotlin.l.f58020a;
    }

    public final void invoke(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1077256387")) {
            iSurgeon.surgeon$dispatch("-1077256387", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.$validAttrChanged.a();
        }
    }
}
