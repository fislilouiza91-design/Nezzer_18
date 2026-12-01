package com.aliexpress.module.msg.base.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.AbilitySpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/v0;", "VM", "Li2/a$a;", AbilitySpanImpl.INVOKE, "()Li2/a$a;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class ViewModelLazy$1 extends Lambda implements kv1.a<i2.a.C0619a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ViewModelLazy$1 INSTANCE = new ViewModelLazy$1();

    public ViewModelLazy$1() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kv1.a
    @NotNull
    public final i2.a.C0619a invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2115666324") ? (i2.a.C0619a) iSurgeon.surgeon$dispatch("2115666324", new Object[]{this}) : i2.a.C0619a.f55558b;
    }
}
