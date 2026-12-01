package com.aliexpress.android.aesearch.recommend.module.waterfall.usecase;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.pager.d;
import com.aliexpress.android.aesearch.recommend.module.tabbar.h;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.l;
import kotlinx.coroutines.e0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/e0;", InitSecurityBridge.BLANK_STRING, "Lwx/a;", "<anonymous>", "(Lkotlinx/coroutines/e0;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.RcmdCacheUseCase$loadCachedFloors$2", f = "RcmdCacheUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdCacheUseCase$loadCachedFloors$2 extends SuspendLambda implements p<e0, e<? super List<? extends wx.a>>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdCacheUseCase$loadCachedFloors$2(a aVar, Context context, e<? super RcmdCacheUseCase$loadCachedFloors$2> eVar) {
        super(2, eVar);
        this.this$0 = aVar;
        this.$context = context;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-380118585") ? (e) iSurgeon.surgeon$dispatch("-380118585", new Object[]{this, obj, eVar}) : new RcmdCacheUseCase$loadCachedFloors$2(this.this$0, this.$context, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "519639039")) {
            return iSurgeon.surgeon$dispatch("519639039", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectB = this.this$0.a.b(this.$context);
        if (jSONObjectB == null) {
            return EmptyList.INSTANCE;
        }
        h hVar = new h();
        hVar.C(jSONObjectB);
        if (hVar.U0().isEmpty()) {
            return EmptyList.INSTANCE;
        }
        hVar.X0();
        arrayList.add(hVar);
        JSONObject jSONObjectC = this.this$0.a.c(this.$context);
        if (jSONObjectC != null) {
            d dVar = new d();
            dVar.C(jSONObjectC);
            dVar.Z0();
            arrayList.add(dVar);
        } else {
            d dVar2 = new d();
            dVar2.Z0();
            arrayList.add(dVar2);
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdCacheUseCase", ": ", "loadCachedFloors(cache): loaded ", sb);
            sbA.append(arrayList.size());
            sbA.append(" floors");
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        return arrayList;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super List<? extends wx.a>> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1836706610") ? iSurgeon.surgeon$dispatch("-1836706610", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
