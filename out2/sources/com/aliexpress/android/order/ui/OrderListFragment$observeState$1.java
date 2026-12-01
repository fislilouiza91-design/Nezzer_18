package com.aliexpress.android.order.ui;

import androidx.lifecycle.Lifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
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
@DebugMetadata(c = "com.aliexpress.android.order.ui.OrderListFragment$observeState$1", f = "OrderListFragment.kt", i = {}, l = {919}, m = "invokeSuspend", n = {}, s = {})
public final class OrderListFragment$observeState$1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    int label;
    final /* synthetic */ OrderListFragment this$0;

    /* JADX INFO: renamed from: com.aliexpress.android.order.ui.OrderListFragment$observeState$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.order.ui.OrderListFragment$observeState$1$1", f = "OrderListFragment.kt", i = {}, l = {920}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        int label;
        final /* synthetic */ OrderListFragment this$0;

        /* JADX INFO: renamed from: com.aliexpress.android.order.ui.OrderListFragment$observeState$1$1$a */
        public static final class a<T> implements kotlinx.coroutines.flow.d {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ OrderListFragment a;

            public a(OrderListFragment orderListFragment) {
                this.a = orderListFragment;
            }

            public final Object emit(Object obj, kotlin.coroutines.e eVar) {
                com.aliexpress.android.order.viewmodel.w wVar = (com.aliexpress.android.order.viewmodel.w) obj;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "440592401")) {
                    return iSurgeon.surgeon$dispatch("440592401", new Object[]{this, wVar, eVar});
                }
                boolean z = wVar instanceof com.aliexpress.android.order.viewmodel.w.b;
                OrderListFragment orderListFragment = this.a;
                if (z) {
                    OrderListFragment.M2(orderListFragment);
                } else if (wVar instanceof com.aliexpress.android.order.viewmodel.w.c) {
                    OrderListFragment.N2(orderListFragment, ((com.aliexpress.android.order.viewmodel.w.c) wVar).a());
                } else if (wVar instanceof com.aliexpress.android.order.viewmodel.w.a) {
                    OrderListFragment.L2(orderListFragment, ((com.aliexpress.android.order.viewmodel.w.a) wVar).a());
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
            return InstrumentAPI.support(iSurgeon, "-1710997835") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1710997835", new Object[]{this, obj, eVar}) : new AnonymousClass1(this.this$0, eVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws KotlinNothingValueException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-842005807")) {
                return iSurgeon.surgeon$dispatch("-842005807", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                kotlin.g.b(obj);
                w1<com.aliexpress.android.order.viewmodel.w> w1VarJ1 = this.this$0.P2().j1();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (w1VarJ1.d(aVar, this) == coroutineSingletons) {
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
            return InstrumentAPI.support(iSurgeon, "1077633312") ? iSurgeon.surgeon$dispatch("1077633312", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListFragment$observeState$1(OrderListFragment orderListFragment, kotlin.coroutines.e<? super OrderListFragment$observeState$1> eVar) {
        super(2, eVar);
        this.this$0 = orderListFragment;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1375409448") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1375409448", new Object[]{this, obj, eVar}) : new OrderListFragment$observeState$1(this.this$0, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850463298")) {
            return iSurgeon.surgeon$dispatch("-1850463298", new Object[]{this, obj});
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
        return InstrumentAPI.support(iSurgeon, "1577128397") ? iSurgeon.surgeon$dispatch("1577128397", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
