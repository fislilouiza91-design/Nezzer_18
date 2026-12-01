package com.aliexpress.android.aesearch.srp.share.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.util.pool.TaskPriority;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/lang/Runnable;", "task", "Lkotlin/l;", "invoke", "(Ljava/lang/Runnable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class SearchListViewModel$Companion$DEFAULT_BACKGROUND_SUBMIT$1 extends Lambda implements l<Runnable, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SearchListViewModel$Companion$DEFAULT_BACKGROUND_SUBMIT$1 INSTANCE = new SearchListViewModel$Companion$DEFAULT_BACKGROUND_SUBMIT$1();

    public SearchListViewModel$Companion$DEFAULT_BACKGROUND_SUBMIT$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Runnable) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1116758746")) {
            iSurgeon.surgeon$dispatch("1116758746", new Object[]{this, runnable});
        } else {
            i.f(runnable, "task");
            c20.b.a.e(TaskPriority.HIGH, "search_list_request", runnable);
        }
    }
}
