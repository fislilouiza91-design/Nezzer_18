package com.aliexpress.android.aesearch.common.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.l;
import kv1.p;
import ky.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", InitSecurityBridge.BLANK_STRING, AHEWrapperView.DATA, "Lkotlin/l;", "<anonymous>", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.common.event.SearchEventBus$subscribe$job$1", f = "SearchEventBus.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SearchEventBus$subscribe$job$1 extends SuspendLambda implements p<Object, e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ kv1.l<T, l> $callback;
    final /* synthetic */ String $eventName;
    final /* synthetic */ Object $observer;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SearchEventBus this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchEventBus$subscribe$job$1(kv1.l<? super T, l> lVar, SearchEventBus searchEventBus, String str, Object obj, e<? super SearchEventBus$subscribe$job$1> eVar) {
        super(2, eVar);
        this.$callback = lVar;
        this.this$0 = searchEventBus;
        this.$eventName = str;
        this.$observer = obj;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1112186351")) {
            return (e) iSurgeon.surgeon$dispatch("1112186351", new Object[]{this, obj, eVar});
        }
        SearchEventBus$subscribe$job$1 searchEventBus$subscribe$job$1 = new SearchEventBus$subscribe$job$1(this.$callback, this.this$0, this.$eventName, this.$observer, eVar);
        searchEventBus$subscribe$job$1.L$0 = obj;
        return searchEventBus$subscribe$job$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-166557481")) {
            return iSurgeon.surgeon$dispatch("-166557481", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        Object obj2 = this.L$0;
        try {
            String str = this.$eventName;
            Object obj3 = this.$observer;
            if (b.a.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(b.a("EventBus"));
                sb.append(": ");
                sb.append("dispatch: " + str + " → " + obj3.getClass().getSimpleName());
                System.out.println((Object) sb.toString());
            }
            kv1.l<T, l> lVar = this.$callback;
            if (obj2 == null) {
                obj2 = null;
            }
            lVar.invoke(obj2);
        } catch (Exception e) {
            SearchEventBus.a(this.this$0, this.$eventName, this.$observer, e);
        }
        return l.a;
    }

    @Nullable
    public final Object invoke(@Nullable Object obj, @Nullable e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-709573899") ? iSurgeon.surgeon$dispatch("-709573899", new Object[]{this, obj, eVar}) : create(obj, eVar).invokeSuspend(l.a);
    }
}
