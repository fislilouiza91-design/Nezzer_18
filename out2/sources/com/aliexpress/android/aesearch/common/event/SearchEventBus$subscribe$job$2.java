package com.aliexpress.android.aesearch.common.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.l;
import kv1.a;
import kv1.p;
import ky.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {InitSecurityBridge.BLANK_STRING, "it", "Lkotlin/l;", "<anonymous>", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.common.event.SearchEventBus$subscribe$job$2", f = "SearchEventBus.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SearchEventBus$subscribe$job$2 extends SuspendLambda implements p<Object, e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ a<l> $callback;
    final /* synthetic */ String $eventName;
    final /* synthetic */ Object $observer;
    int label;
    final /* synthetic */ SearchEventBus this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchEventBus$subscribe$job$2(a<l> aVar, SearchEventBus searchEventBus, String str, Object obj, e<? super SearchEventBus$subscribe$job$2> eVar) {
        super(2, eVar);
        this.$callback = aVar;
        this.this$0 = searchEventBus;
        this.$eventName = str;
        this.$observer = obj;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "670431856") ? (e) iSurgeon.surgeon$dispatch("670431856", new Object[]{this, obj, eVar}) : new SearchEventBus$subscribe$job$2(this.$callback, this.this$0, this.$eventName, this.$observer, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "271452022")) {
            return iSurgeon.surgeon$dispatch("271452022", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        try {
            String str = this.$eventName;
            Object obj2 = this.$observer;
            if (b.a.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(b.a("EventBus"));
                sb.append(": ");
                sb.append("dispatch: " + str + " → " + obj2.getClass().getSimpleName());
                System.out.println((Object) sb.toString());
            }
            this.$callback.invoke();
        } catch (Exception e) {
            SearchEventBus.a(this.this$0, this.$eventName, this.$observer, e);
        }
        return l.a;
    }

    @Nullable
    public final Object invoke(@Nullable Object obj, @Nullable e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-589454026") ? iSurgeon.surgeon$dispatch("-589454026", new Object[]{this, obj, eVar}) : create(obj, eVar).invokeSuspend(l.a);
    }
}
