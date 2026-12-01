package com.aliexpress.android.moduleaidetail.usecase.async;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "it", "Lkotlin/l;", "invoke", "(Ljava/util/Set;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class AIDetailAsyncDispatcher$1 extends Lambda implements l<Set<? extends String>, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AIDetailAsyncDispatcher$1 INSTANCE = new AIDetailAsyncDispatcher$1();

    public AIDetailAsyncDispatcher$1() {
        super(1);
    }

    public final void invoke(@NotNull Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588438118")) {
            iSurgeon.surgeon$dispatch("1588438118", new Object[]{this, set});
        } else {
            i.f(set, "it");
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Set<String>) obj);
        return kotlin.l.a;
    }
}
