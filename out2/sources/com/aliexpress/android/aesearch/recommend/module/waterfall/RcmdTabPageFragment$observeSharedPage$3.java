package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/alibaba/fastjson/JSONObject;", "page", "Lkotlin/l;", "<anonymous>", "(Lcom/alibaba/fastjson/JSONObject;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeSharedPage$3", f = "RcmdTabPageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageFragment$observeSharedPage$3 extends SuspendLambda implements p<JSONObject, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RcmdTabPageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdTabPageFragment$observeSharedPage$3(RcmdTabPageFragment rcmdTabPageFragment, kotlin.coroutines.e<? super RcmdTabPageFragment$observeSharedPage$3> eVar) {
        super(2, eVar);
        this.this$0 = rcmdTabPageFragment;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1311751967")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1311751967", new Object[]{this, obj, eVar});
        }
        RcmdTabPageFragment$observeSharedPage$3 rcmdTabPageFragment$observeSharedPage$3 = new RcmdTabPageFragment$observeSharedPage$3(this.this$0, eVar);
        rcmdTabPageFragment$observeSharedPage$3.L$0 = obj;
        return rcmdTabPageFragment$observeSharedPage$3;
    }

    @Nullable
    public final Object invoke(@Nullable JSONObject jSONObject, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1915357395") ? iSurgeon.surgeon$dispatch("-1915357395", new Object[]{this, jSONObject, eVar}) : create(jSONObject, eVar).invokeSuspend(l.a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902717477")) {
            return iSurgeon.surgeon$dispatch("1902717477", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        JSONObject jSONObject = (JSONObject) this.L$0;
        RcmdTabPageFragment rcmdTabPageFragment = this.this$0;
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "observeSharedPage: position=", sb);
            sbA.append(rcmdTabPageFragment.Z2());
            sbA.append(", pageIsNull=");
            System.out.println((Object) a8.a.b(sbA, jSONObject == null, sb));
        }
        if (jSONObject == null) {
            return l.a;
        }
        if (this.this$0.g()) {
            RcmdTabPageFragment rcmdTabPageFragment2 = this.this$0;
            RcmdTabPageFragment.J2(rcmdTabPageFragment2, rcmdTabPageFragment2.Y2().g1());
        }
        this.this$0.b3().X0(jSONObject, this.this$0.Y2().r1());
        return l.a;
    }
}
