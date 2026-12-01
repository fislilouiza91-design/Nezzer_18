package com.aliexpress.android.aesearch.category.module.content;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$buildFeedAsync$2", f = "CategorySubPageViewModel.kt", i = {0}, l = {717, 466}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
public final class CategorySubPageViewModel$buildFeedAsync$2 extends SuspendLambda implements kv1.p<e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ kv1.a<kotlin.l> $onParsed;
    final /* synthetic */ kv1.l<List<? extends IAncItemModel>, kotlin.l> $onResult;
    final /* synthetic */ JSONObject $origin;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CategorySubPageViewModel this$0;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$buildFeedAsync$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$buildFeedAsync$2$1", f = "CategorySubPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements kv1.p<e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ List<IAncItemModel> $feed;
        final /* synthetic */ kv1.l<List<? extends IAncItemModel>, kotlin.l> $onResult;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(kv1.l<? super List<? extends IAncItemModel>, kotlin.l> lVar, List<? extends IAncItemModel> list, kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$onResult = lVar;
            this.$feed = list;
        }

        @NotNull
        public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-285850509") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-285850509", new Object[]{this, obj, eVar}) : new AnonymousClass1(this.$onResult, this.$feed, eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1872077101")) {
                return iSurgeon.surgeon$dispatch("-1872077101", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            this.$onResult.invoke(this.$feed);
            return kotlin.l.a;
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1889901218") ? iSurgeon.surgeon$dispatch("1889901218", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CategorySubPageViewModel$buildFeedAsync$2(CategorySubPageViewModel categorySubPageViewModel, kv1.a<kotlin.l> aVar, JSONObject jSONObject, kv1.l<? super List<? extends IAncItemModel>, kotlin.l> lVar, kotlin.coroutines.e<? super CategorySubPageViewModel$buildFeedAsync$2> eVar) {
        super(2, eVar);
        this.this$0 = categorySubPageViewModel;
        this.$onParsed = aVar;
        this.$origin = jSONObject;
        this.$onResult = lVar;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2056221286") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("2056221286", new Object[]{this, obj, eVar}) : new CategorySubPageViewModel$buildFeedAsync$2(this.this$0, this.$onParsed, this.$origin, this.$onResult, eVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (kotlinx.coroutines.f.c(r3, r4, r6) == r2) goto L22;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            r1 = 2
            com.alibaba.surgeon.bridge.ISurgeon r2 = com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$buildFeedAsync$2.$surgeonFlag
            java.lang.String r3 = "1205444672"
            boolean r4 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r2, r3)
            if (r4 == 0) goto L18
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r4 = 0
            r1[r4] = r6
            r1[r0] = r7
            java.lang.Object r7 = r2.surgeon$dispatch(r3, r1)
            return r7
        L18:
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r6.label
            if (r3 == 0) goto L3f
            if (r3 == r0) goto L2f
            if (r3 != r1) goto L26
            kotlin.g.b(r7)
            goto L7f
        L26:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L2f:
            java.lang.Object r0 = r6.L$2
            com.alibaba.fastjson.JSONObject r0 = (com.alibaba.fastjson.JSONObject) r0
            java.lang.Object r3 = r6.L$1
            com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel r3 = (com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel) r3
            java.lang.Object r4 = r6.L$0
            kotlinx.coroutines.sync.a r4 = (kotlinx.coroutines.sync.a) r4
            kotlin.g.b(r7)
            goto L58
        L3f:
            kotlin.g.b(r7)
            com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel r3 = r6.this$0
            kotlinx.coroutines.sync.b r4 = r3.E
            com.alibaba.fastjson.JSONObject r7 = r6.$origin
            r6.L$0 = r4
            r6.L$1 = r3
            r6.L$2 = r7
            r6.label = r0
            java.lang.Object r0 = r4.a(r6)
            if (r0 != r2) goto L57
            goto L7e
        L57:
            r0 = r7
        L58:
            r7 = 0
            java.util.List r0 = r3.V0(r0)     // Catch: java.lang.Throwable -> L82
            r4.b(r7)
            kv1.a<kotlin.l> r3 = r6.$onParsed
            r3.invoke()
            ax1.b r3 = kotlinx.coroutines.q0.a
            kotlinx.coroutines.s1 r3 = kotlinx.coroutines.internal.u.a
            com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$buildFeedAsync$2$1 r4 = new com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$buildFeedAsync$2$1
            kv1.l<java.util.List<? extends com.aliexpress.anc.core.container.pojo.IAncItemModel>, kotlin.l> r5 = r6.$onResult
            r4.<init>(r5, r0, r7)
            r6.L$0 = r7
            r6.L$1 = r7
            r6.L$2 = r7
            r6.label = r1
            java.lang.Object r7 = kotlinx.coroutines.f.c(r3, r4, r6)
            if (r7 != r2) goto L7f
        L7e:
            return r2
        L7f:
            kotlin.l r7 = kotlin.l.a
            return r7
        L82:
            r0 = move-exception
            r4.b(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$buildFeedAsync$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1487944753") ? iSurgeon.surgeon$dispatch("-1487944753", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
