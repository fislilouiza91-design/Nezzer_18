package com.alibaba.aliexpress.android.search.event;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ir0.a;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\u00072\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/alibaba/aliexpress/android/search/event/EventStreamId;", CodeInputView.EMPTY_TEXT, "Lir0/a;", "result", "<init>", "(Lir0/a;)V", "Ljava/util/HashSet;", CodeInputView.EMPTY_TEXT, "Lkotlin/collections/HashSet;", "kvSet", "formatString", "(Ljava/util/HashSet;)Ljava/lang/String;", "Lir0/a;", "getResult", "()Lir0/a;", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EventStreamId {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final a result;

    public EventStreamId(@NotNull a aVar) {
        i.f(aVar, "result");
        this.result = aVar;
    }

    @NotNull
    public final String formatString(@NotNull HashSet<String> kvSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2088621368")) {
            return (String) iSurgeon.surgeon$dispatch("2088621368", new Object[]{this, kvSet});
        }
        i.f(kvSet, "kvSet");
        return y.N(kvSet, "@", (String) null, (String) null, (l) null, 62);
    }

    @NotNull
    public final a getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-871644170") ? (a) iSurgeon.surgeon$dispatch("-871644170", new Object[]{this}) : this.result;
    }
}
