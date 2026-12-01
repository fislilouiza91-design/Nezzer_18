package com.aliexpress.android.ktx.arch;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.c1;
import androidx.lifecycle.e1;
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
public final class AppKtKt$lazyViewModelProvider$2 extends Lambda implements kv1.a<v0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ FragmentActivity $this_lazyViewModelProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppKtKt$lazyViewModelProvider$2(FragmentActivity fragmentActivity) {
        super(0);
        this.$this_lazyViewModelProvider = fragmentActivity;
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final v0 m617invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1639177037")) {
            return (v0) iSurgeon.surgeon$dispatch("-1639177037", new Object[]{this});
        }
        FragmentActivity fragmentActivity = this.$this_lazyViewModelProvider;
        i.f(fragmentActivity, "owner");
        e1 viewModelStore = fragmentActivity.getViewModelStore();
        z0.b defaultViewModelProviderFactory = fragmentActivity.getDefaultViewModelProviderFactory();
        i2.a aVarA = c1.a(fragmentActivity);
        i.f(viewModelStore, "store");
        i.f(defaultViewModelProviderFactory, "factory");
        i.f(aVarA, "defaultCreationExtras");
        i.n();
        throw null;
    }
}
