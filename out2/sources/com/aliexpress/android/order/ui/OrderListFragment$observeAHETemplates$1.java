package com.aliexpress.android.order.ui;

import androidx.lifecycle.Lifecycle;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.w1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.order.ui.OrderListFragment$observeAHETemplates$1", f = "OrderListFragment.kt", i = {}, l = {590}, m = "invokeSuspend", n = {}, s = {})
public final class OrderListFragment$observeAHETemplates$1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    int label;
    final /* synthetic */ OrderListFragment this$0;

    /* JADX INFO: renamed from: com.aliexpress.android.order.ui.OrderListFragment$observeAHETemplates$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.order.ui.OrderListFragment$observeAHETemplates$1$1", f = "OrderListFragment.kt", i = {}, l = {591}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        int label;
        final /* synthetic */ OrderListFragment this$0;

        /* JADX INFO: renamed from: com.aliexpress.android.order.ui.OrderListFragment$observeAHETemplates$1$1$a */
        public static final class a<T> implements kotlinx.coroutines.flow.d {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ OrderListFragment a;

            public a(OrderListFragment orderListFragment) {
                this.a = orderListFragment;
            }

            public final Object emit(Object obj, kotlin.coroutines.e eVar) {
                OrderAHEAdapterDelegate orderAHEAdapterDelegate;
                List<? extends AHETemplateItem> list = (List) obj;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1725993816")) {
                    return iSurgeon.surgeon$dispatch("-1725993816", new Object[]{this, list, eVar});
                }
                if (list != null && (orderAHEAdapterDelegate = this.a.b) != null) {
                    orderAHEAdapterDelegate.x(list);
                }
                return kotlin.l.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OrderListFragment orderListFragment, kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.this$0 = orderListFragment;
        }

        @NotNull
        public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1129593489") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1129593489", new Object[]{this, obj, eVar}) : new AnonymousClass1(this.this$0, eVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws KotlinNothingValueException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "967364951")) {
                return iSurgeon.surgeon$dispatch("967364951", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                kotlin.g.b(obj);
                w1<List<AHETemplateItem>> w1VarA1 = this.this$0.P2().a1();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (w1VarA1.d(aVar, this) == coroutineSingletons) {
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
        public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "91400230") ? iSurgeon.surgeon$dispatch("91400230", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListFragment$observeAHETemplates$1(OrderListFragment orderListFragment, kotlin.coroutines.e<? super OrderListFragment$observeAHETemplates$1> eVar) {
        super(2, eVar);
        this.this$0 = orderListFragment;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1483276898") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1483276898", new Object[]{this, obj, eVar}) : new OrderListFragment$observeAHETemplates$1(this.this$0, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "207283140")) {
            return iSurgeon.surgeon$dispatch("207283140", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            androidx.lifecycle.x viewLifecycleOwner = this.this$0.getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner, "viewLifecycleOwner");
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (androidx.lifecycle.l0.b(viewLifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
        }
        return kotlin.l.a;
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1874173357") ? iSurgeon.surgeon$dispatch("-1874173357", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
