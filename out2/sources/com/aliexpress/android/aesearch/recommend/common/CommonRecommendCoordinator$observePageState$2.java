package com.aliexpress.android.aesearch.recommend.common;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.commonwaterfall.viewmodel.CommonRecommendViewModel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.l;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.flow.p1;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.common.CommonRecommendCoordinator$observePageState$2", f = "CommonRecommendCoordinator.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {})
public final class CommonRecommendCoordinator$observePageState$2 extends SuspendLambda implements p<e0, e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ CommonRecommendViewModel $viewModel;
    int label;
    final /* synthetic */ CommonRecommendCoordinator this$0;

    public static final class a<T> implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ CommonRecommendCoordinator a;

        public a(CommonRecommendCoordinator commonRecommendCoordinator) {
            this.a = commonRecommendCoordinator;
        }

        public final Object emit(Object obj, e eVar) {
            oy.a aVar = (oy.a) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1799720388")) {
                return iSurgeon.surgeon$dispatch("1799720388", new Object[]{this, aVar, eVar});
            }
            CommonRecommendCoordinator commonRecommendCoordinator = this.a;
            if (!commonRecommendCoordinator.t) {
                CommonRecommendCoordinator.e(commonRecommendCoordinator, aVar);
            }
            return l.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonRecommendCoordinator$observePageState$2(CommonRecommendViewModel commonRecommendViewModel, CommonRecommendCoordinator commonRecommendCoordinator, e<? super CommonRecommendCoordinator$observePageState$2> eVar) {
        super(2, eVar);
        this.$viewModel = commonRecommendViewModel;
        this.this$0 = commonRecommendCoordinator;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-613086930") ? (e) iSurgeon.surgeon$dispatch("-613086930", new Object[]{this, obj, eVar}) : new CommonRecommendCoordinator$observePageState$2(this.$viewModel, this.this$0, eVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws KotlinNothingValueException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526760840")) {
            return iSurgeon.surgeon$dispatch("-1526760840", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            g.b(obj);
            p1<oy.a> p1VarU0 = this.$viewModel.U0();
            a aVar = new a(this.this$0);
            this.label = 1;
            if (p1VarU0.d(aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1529522169") ? iSurgeon.surgeon$dispatch("-1529522169", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
