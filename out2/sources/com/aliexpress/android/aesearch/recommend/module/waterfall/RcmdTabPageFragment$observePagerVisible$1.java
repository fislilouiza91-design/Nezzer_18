package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {InitSecurityBridge.BLANK_STRING, "visible", "Lkotlin/l;", "<anonymous>", "(Z)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observePagerVisible$1", f = "RcmdTabPageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageFragment$observePagerVisible$1 extends SuspendLambda implements p<Boolean, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ RcmdTabPageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdTabPageFragment$observePagerVisible$1(RcmdTabPageFragment rcmdTabPageFragment, kotlin.coroutines.e<? super RcmdTabPageFragment$observePagerVisible$1> eVar) {
        super(2, eVar);
        this.this$0 = rcmdTabPageFragment;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49091130")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("49091130", new Object[]{this, obj, eVar});
        }
        RcmdTabPageFragment$observePagerVisible$1 rcmdTabPageFragment$observePagerVisible$1 = new RcmdTabPageFragment$observePagerVisible$1(this.this$0, eVar);
        rcmdTabPageFragment$observePagerVisible$1.Z$0 = ((Boolean) obj).booleanValue();
        return rcmdTabPageFragment$observePagerVisible$1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), (kotlin.coroutines.e<? super l>) obj2);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ANCContainerView aNCContainerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1363077396")) {
            return iSurgeon.surgeon$dispatch("-1363077396", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        boolean z = this.Z$0;
        RcmdTabPageFragment rcmdTabPageFragment = this.this$0;
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("RcmdTabPage"));
            sb.append(": ");
            sb.append("observePagerVisible: visible=" + z + ", position=" + rcmdTabPageFragment.Z2());
            System.out.println((Object) sb.toString());
        }
        if (z && (aNCContainerView = this.this$0.a) != null) {
            aNCContainerView.triggerExposure();
        }
        return l.a;
    }

    @Nullable
    public final Object invoke(boolean z, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "993639824");
        Boolean boolValueOf = Boolean.valueOf(z);
        return zSupport ? iSurgeon.surgeon$dispatch("993639824", new Object[]{this, boolValueOf, eVar}) : create(boolValueOf, eVar).invokeSuspend(l.a);
    }
}
