package com.aliexpress.android.order.ui;

import androidx.lifecycle.Lifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.toolbar.OrderListToolbarManager;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.g1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.order.ui.OrderListFragment$initToolbar$2", f = "OrderListFragment.kt", i = {}, l = {821}, m = "invokeSuspend", n = {}, s = {})
public final class OrderListFragment$initToolbar$2 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ OrderListToolbarManager $manager;
    int label;
    final /* synthetic */ OrderListFragment this$0;

    /* JADX INFO: renamed from: com.aliexpress.android.order.ui.OrderListFragment$initToolbar$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.order.ui.OrderListFragment$initToolbar$2$1", f = "OrderListFragment.kt", i = {}, l = {823}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ OrderListToolbarManager $manager;
        int label;
        final /* synthetic */ OrderListFragment this$0;

        /* JADX INFO: renamed from: com.aliexpress.android.order.ui.OrderListFragment$initToolbar$2$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {InitSecurityBridge.BLANK_STRING, "title", "Lx70/j;", "info", "Lkotlin/Pair;", "<anonymous>", "(Ljava/lang/String;Lx70/j;)Lkotlin/Pair;"}, k = 3, mv = {1, 7, 1})
        @DebugMetadata(c = "com.aliexpress.android.order.ui.OrderListFragment$initToolbar$2$1$1", f = "OrderListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00701 extends SuspendLambda implements kv1.q<String, x70.j, kotlin.coroutines.e<? super Pair<? extends String, ? extends x70.j>>, Object> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            public C00701(kotlin.coroutines.e<? super C00701> eVar) {
                super(3, eVar);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "95505269")) {
                    return iSurgeon.surgeon$dispatch("95505269", new Object[]{this, obj});
                }
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.g.b(obj);
                return new Pair((String) this.L$0, (x70.j) this.L$1);
            }

            @Nullable
            public final Object invoke(@NotNull String str, @Nullable x70.j jVar, @Nullable kotlin.coroutines.e<? super Pair<String, x70.j>> eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-825035528")) {
                    return iSurgeon.surgeon$dispatch("-825035528", new Object[]{this, str, jVar, eVar});
                }
                C00701 c00701 = new C00701(eVar);
                c00701.L$0 = str;
                c00701.L$1 = jVar;
                return c00701.invokeSuspend(kotlin.l.a);
            }
        }

        /* JADX INFO: renamed from: com.aliexpress.android.order.ui.OrderListFragment$initToolbar$2$1$a */
        public static final class a<T> implements kotlinx.coroutines.flow.d {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ OrderListToolbarManager a;

            public a(OrderListToolbarManager orderListToolbarManager) {
                this.a = orderListToolbarManager;
            }

            public final Object emit(Object obj, kotlin.coroutines.e eVar) {
                Pair pair = (Pair) obj;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "59404792")) {
                    return iSurgeon.surgeon$dispatch("59404792", new Object[]{this, pair, eVar});
                }
                this.a.f((String) pair.component1(), (x70.j) pair.component2());
                return kotlin.l.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OrderListFragment orderListFragment, OrderListToolbarManager orderListToolbarManager, kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.this$0 = orderListFragment;
            this.$manager = orderListToolbarManager;
        }

        @NotNull
        public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1212996860") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1212996860", new Object[]{this, obj, eVar}) : new AnonymousClass1(this.this$0, this.$manager, eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1171737954")) {
                return iSurgeon.surgeon$dispatch("1171737954", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                kotlin.g.b(obj);
                g1 g1Var = new g1(this.this$0.P2().m1(), this.this$0.P2().o1(), new C00701(null));
                a aVar = new a(this.$manager);
                this.label = 1;
                if (g1Var.d(aVar, this) == coroutineSingletons) {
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
            return InstrumentAPI.support(iSurgeon, "-2087328143") ? iSurgeon.surgeon$dispatch("-2087328143", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListFragment$initToolbar$2(OrderListFragment orderListFragment, OrderListToolbarManager orderListToolbarManager, kotlin.coroutines.e<? super OrderListFragment$initToolbar$2> eVar) {
        super(2, eVar);
        this.this$0 = orderListFragment;
        this.$manager = orderListToolbarManager;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "593805623") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("593805623", new Object[]{this, obj, eVar}) : new OrderListFragment$initToolbar$2(this.this$0, this.$manager, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780212593")) {
            return iSurgeon.surgeon$dispatch("-780212593", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            androidx.lifecycle.x viewLifecycleOwner = this.this$0.getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner, "viewLifecycleOwner");
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$manager, null);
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
        return InstrumentAPI.support(iSurgeon, "-164710562") ? iSurgeon.surgeon$dispatch("-164710562", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
