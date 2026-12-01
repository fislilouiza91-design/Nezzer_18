package com.aliexpress.android.ktx.arch;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.d1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/v0;", "VM", "invoke", "()Landroid/arch/lifecycle/ViewModel;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
public final class AppKtKt$lazyViewModelProvider$4 extends Lambda implements kv1.a<v0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ z0.b $provider;
    final /* synthetic */ FragmentActivity $this_lazyViewModelProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppKtKt$lazyViewModelProvider$4(FragmentActivity fragmentActivity, z0.b bVar) {
        super(0);
        this.$this_lazyViewModelProvider = fragmentActivity;
        this.$provider = bVar;
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final v0 m619invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1215530315")) {
            return (v0) iSurgeon.surgeon$dispatch("-1215530315", new Object[]{this});
        }
        d1.b(this.$this_lazyViewModelProvider, this.$provider);
        i.n();
        throw null;
    }
}
