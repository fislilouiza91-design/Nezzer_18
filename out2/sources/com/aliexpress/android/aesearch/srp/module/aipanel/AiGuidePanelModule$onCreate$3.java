package com.aliexpress.android.aesearch.srp.module.aipanel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/aipanel/f;", "event", "Lkotlin/l;", "<anonymous>", "(Lcom/aliexpress/android/aesearch/srp/module/aipanel/f;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelModule$onCreate$3", f = "AiGuidePanelModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AiGuidePanelModule$onCreate$3 extends SuspendLambda implements p<f, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ j00.d $context;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AiGuidePanelModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiGuidePanelModule$onCreate$3(AiGuidePanelModule aiGuidePanelModule, j00.d dVar, kotlin.coroutines.e<? super AiGuidePanelModule$onCreate$3> eVar) {
        super(2, eVar);
        this.this$0 = aiGuidePanelModule;
        this.$context = dVar;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088438209")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("2088438209", new Object[]{this, obj, eVar});
        }
        AiGuidePanelModule$onCreate$3 aiGuidePanelModule$onCreate$3 = new AiGuidePanelModule$onCreate$3(this.this$0, this.$context, eVar);
        aiGuidePanelModule$onCreate$3.L$0 = obj;
        return aiGuidePanelModule$onCreate$3;
    }

    @Nullable
    public final Object invoke(@NotNull f fVar, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1823365910") ? iSurgeon.surgeon$dispatch("-1823365910", new Object[]{this, fVar, eVar}) : create(fVar, eVar).invokeSuspend(l.a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1111563589")) {
            return iSurgeon.surgeon$dispatch("1111563589", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        f fVar = (f) this.L$0;
        if (fVar instanceof f.b) {
            AiGuidePanelModule.q(this.this$0, (f.b) fVar, this.$context);
        } else if (fVar instanceof f.a) {
            AiGuidePanelModule aiGuidePanelModule = this.this$0;
            String str = aiGuidePanelModule.h;
            f.a aVar = (f.a) fVar;
            aiGuidePanelModule.h = aVar.a();
            AiGuidePanelView aiGuidePanelView = this.this$0.f;
            if (aiGuidePanelView != null) {
                aiGuidePanelView.updateKeywordSelection(aVar.a(), str);
            }
        }
        return l.a;
    }
}
