package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {InitSecurityBridge.BLANK_STRING, "Lkz/b;", "<anonymous parameter 0>", "Lcom/alibaba/fastjson/JSONObject;", "<anonymous parameter 1>", "<anonymous>", "(Ljava/util/List;Lcom/alibaba/fastjson/JSONObject;)Lcom/alibaba/fastjson/JSONObject;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeSharedPage$1", f = "RcmdTabPageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageFragment$observeSharedPage$1 extends SuspendLambda implements q<List<? extends kz.b>, JSONObject, kotlin.coroutines.e<? super JSONObject>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    int label;
    final /* synthetic */ RcmdTabPageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdTabPageFragment$observeSharedPage$1(RcmdTabPageFragment rcmdTabPageFragment, kotlin.coroutines.e<? super RcmdTabPageFragment$observeSharedPage$1> eVar) {
        super(3, eVar);
        this.this$0 = rcmdTabPageFragment;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026698471")) {
            return iSurgeon.surgeon$dispatch("1026698471", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        return this.this$0.Y2().u1(this.this$0.Z2());
    }

    @Nullable
    public final Object invoke(@NotNull List<kz.b> list, @Nullable JSONObject jSONObject, @Nullable kotlin.coroutines.e<? super JSONObject> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1526350688") ? iSurgeon.surgeon$dispatch("-1526350688", new Object[]{this, list, jSONObject, eVar}) : new RcmdTabPageFragment$observeSharedPage$1(this.this$0, eVar).invokeSuspend(l.a);
    }
}
