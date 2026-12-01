package com.aliexpress.android.order.ui;

import androidx.lifecycle.Lifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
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
@DebugMetadata(c = "com.aliexpress.android.order.ui.OrderDetailFragment$initToolbar$1", f = "OrderDetailFragment.kt", i = {}, l = {SecExceptionCode.SEC_ERROR_SIGNATURE_ILLEGEL_KEY}, m = "invokeSuspend", n = {}, s = {})
public final class OrderDetailFragment$initToolbar$1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ com.aliexpress.android.order.ui.toolbar.a $manager;
    int label;
    final /* synthetic */ OrderDetailFragment this$0;

    /* JADX INFO: renamed from: com.aliexpress.android.order.ui.OrderDetailFragment$initToolbar$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.order.ui.OrderDetailFragment$initToolbar$1$1", f = "OrderDetailFragment.kt", i = {}, l = {SecExceptionCode.SEC_ERROR_SIGNATURE_ATLAS_KEY_NOT_EXSITED}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ com.aliexpress.android.order.ui.toolbar.a $manager;
        int label;
        final /* synthetic */ OrderDetailFragment this$0;

        /* JADX INFO: renamed from: com.aliexpress.android.order.ui.OrderDetailFragment$initToolbar$1$1$a */
        public static final class a<T> implements kotlinx.coroutines.flow.d {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ com.aliexpress.android.order.ui.toolbar.a a;

            public a(com.aliexpress.android.order.ui.toolbar.a aVar) {
                this.a = aVar;
            }

            public final Object emit(Object obj, kotlin.coroutines.e eVar) {
                String str = (String) obj;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1765761034")) {
                    return iSurgeon.surgeon$dispatch("-1765761034", new Object[]{this, str, eVar});
                }
                this.a.b(str);
                return kotlin.l.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OrderDetailFragment orderDetailFragment, com.aliexpress.android.order.ui.toolbar.a aVar, kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.this$0 = orderDetailFragment;
            this.$manager = aVar;
        }

        @NotNull
        public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2049764982") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("2049764982", new Object[]{this, obj, eVar}) : new AnonymousClass1(this.this$0, this.$manager, eVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws KotlinNothingValueException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1365005872")) {
                return iSurgeon.surgeon$dispatch("1365005872", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                kotlin.g.b(obj);
                w1<String> w1VarE1 = this.this$0.M2().e1();
                a aVar = new a(this.$manager);
                this.label = 1;
                if (w1VarE1.d(aVar, this) == coroutineSingletons) {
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
            return InstrumentAPI.support(iSurgeon, "-554168897") ? iSurgeon.surgeon$dispatch("-554168897", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailFragment$initToolbar$1(OrderDetailFragment orderDetailFragment, com.aliexpress.android.order.ui.toolbar.a aVar, kotlin.coroutines.e<? super OrderDetailFragment$initToolbar$1> eVar) {
        super(2, eVar);
        this.this$0 = orderDetailFragment;
        this.$manager = aVar;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1012842793") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1012842793", new Object[]{this, obj, eVar}) : new OrderDetailFragment$initToolbar$1(this.this$0, this.$manager, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-190068003")) {
            return iSurgeon.surgeon$dispatch("-190068003", new Object[]{this, obj});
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
        return InstrumentAPI.support(iSurgeon, "-2098308564") ? iSurgeon.surgeon$dispatch("-2098308564", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
