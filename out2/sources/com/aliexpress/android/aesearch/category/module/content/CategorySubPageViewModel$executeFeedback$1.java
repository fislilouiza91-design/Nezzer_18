package com.aliexpress.android.aesearch.category.module.content;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$executeFeedback$1", f = "CategorySubPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class CategorySubPageViewModel$executeFeedback$1 extends SuspendLambda implements kv1.p<e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ String $appId;
    final /* synthetic */ JSONObject $extInfo;
    int label;
    final /* synthetic */ CategorySubPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategorySubPageViewModel$executeFeedback$1(CategorySubPageViewModel categorySubPageViewModel, String str, JSONObject jSONObject, kotlin.coroutines.e<? super CategorySubPageViewModel$executeFeedback$1> eVar) {
        super(2, eVar);
        this.this$0 = categorySubPageViewModel;
        this.$appId = str;
        this.$extInfo = jSONObject;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-94325405") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-94325405", new Object[]{this, obj, eVar}) : new CategorySubPageViewModel$executeFeedback$1(this.this$0, this.$appId, this.$extInfo, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1832100893")) {
            return iSurgeon.surgeon$dispatch("-1832100893", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        this.this$0.J.a(this.$extInfo, this.$appId, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$executeFeedback$1.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m327invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1524013203")) {
                    iSurgeon2.surgeon$dispatch("-1524013203", new Object[]{this});
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m327invoke();
                return kotlin.l.a;
            }
        }, new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$executeFeedback$1.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void invoke(@Nullable String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1377713064")) {
                    iSurgeon2.surgeon$dispatch("-1377713064", new Object[]{this, str});
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((String) obj2);
                return kotlin.l.a;
            }
        });
        return kotlin.l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-397261902") ? iSurgeon.surgeon$dispatch("-397261902", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
