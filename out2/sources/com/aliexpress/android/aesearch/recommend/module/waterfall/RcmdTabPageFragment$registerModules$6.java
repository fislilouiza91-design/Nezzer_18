package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.flow.p1;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerModules$6", f = "RcmdTabPageFragment.kt", i = {}, l = {SecExceptionCode.SEC_ERROR_DYN_ENC}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageFragment$registerModules$6 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ com.aliexpress.android.aesearch.recommend.module.marketingfloor.b $marketingFloorModule;
    int label;
    final /* synthetic */ RcmdTabPageFragment this$0;

    public static final class a<T> implements kotlinx.coroutines.flow.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ com.aliexpress.android.aesearch.recommend.module.marketingfloor.b a;

        public a(com.aliexpress.android.aesearch.recommend.module.marketingfloor.b bVar) {
            this.a = bVar;
        }

        public final Object emit(Object obj, kotlin.coroutines.e eVar) {
            hz.c cVar = (hz.c) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "373162688")) {
                return iSurgeon.surgeon$dispatch("373162688", new Object[]{this, cVar, eVar});
            }
            this.a.j(cVar);
            return l.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdTabPageFragment$registerModules$6(RcmdTabPageFragment rcmdTabPageFragment, com.aliexpress.android.aesearch.recommend.module.marketingfloor.b bVar, kotlin.coroutines.e<? super RcmdTabPageFragment$registerModules$6> eVar) {
        super(2, eVar);
        this.this$0 = rcmdTabPageFragment;
        this.$marketingFloorModule = bVar;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1761720312") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1761720312", new Object[]{this, obj, eVar}) : new RcmdTabPageFragment$registerModules$6(this.this$0, this.$marketingFloorModule, eVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws KotlinNothingValueException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1720921362")) {
            return iSurgeon.surgeon$dispatch("-1720921362", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            p1<hz.c> p1VarX1 = this.this$0.b3().x1();
            a aVar = new a(this.$marketingFloorModule);
            this.label = 1;
            if (p1VarX1.d(aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-348275459") ? iSurgeon.surgeon$dispatch("-348275459", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
