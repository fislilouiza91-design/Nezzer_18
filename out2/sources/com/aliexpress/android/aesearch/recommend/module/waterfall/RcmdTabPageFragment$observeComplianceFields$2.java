package com.aliexpress.android.aesearch.recommend.module.waterfall;

import androidx.fragment.app.g0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.aesearch.recommend.module.waterfall.loadmore.RcmdLoadMoreImpl;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/alibaba/fastjson/JSONObject;", AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, "Lkotlin/l;", "<anonymous>", "(Lcom/alibaba/fastjson/JSONObject;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeComplianceFields$2", f = "RcmdTabPageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageFragment$observeComplianceFields$2 extends SuspendLambda implements p<JSONObject, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RcmdTabPageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdTabPageFragment$observeComplianceFields$2(RcmdTabPageFragment rcmdTabPageFragment, kotlin.coroutines.e<? super RcmdTabPageFragment$observeComplianceFields$2> eVar) {
        super(2, eVar);
        this.this$0 = rcmdTabPageFragment;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1406120576")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1406120576", new Object[]{this, obj, eVar});
        }
        RcmdTabPageFragment$observeComplianceFields$2 rcmdTabPageFragment$observeComplianceFields$2 = new RcmdTabPageFragment$observeComplianceFields$2(this.this$0, eVar);
        rcmdTabPageFragment$observeComplianceFields$2.L$0 = obj;
        return rcmdTabPageFragment$observeComplianceFields$2;
    }

    @Nullable
    public final Object invoke(@Nullable JSONObject jSONObject, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-545816978") ? iSurgeon.surgeon$dispatch("-545816978", new Object[]{this, jSONObject, eVar}) : create(jSONObject, eVar).invokeSuspend(l.a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567556506")) {
            return iSurgeon.surgeon$dispatch("-567556506", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        JSONObject jSONObject = (JSONObject) this.L$0;
        RcmdTabPageFragment rcmdTabPageFragment = this.this$0;
        kotlin.jvm.internal.i.c(jSONObject);
        kz.a aVarK2 = RcmdTabPageFragment.K2(rcmdTabPageFragment, jSONObject);
        RcmdTabPageFragment rcmdTabPageFragment2 = this.this$0;
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "observeComplianceFields: enabling compliance, position=", sb);
            sbA.append(rcmdTabPageFragment2.Z2());
            sbA.append(", appearAfterRequestCount=");
            sbA.append(aVarK2.a());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        this.this$0.b3().m1(aVarK2);
        RcmdLoadMoreImpl rcmdLoadMoreImpl = this.this$0.b;
        if (!g0.b(rcmdLoadMoreImpl)) {
            rcmdLoadMoreImpl = null;
        }
        if (rcmdLoadMoreImpl != null) {
            rcmdLoadMoreImpl.f();
        }
        return l.a;
    }
}
