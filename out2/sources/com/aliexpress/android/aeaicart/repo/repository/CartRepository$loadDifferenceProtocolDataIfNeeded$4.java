package com.aliexpress.android.aeaicart.repo.repository;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0019\u0010\u0005\u001a\u00150\u0000j\u0011`\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlin/ParameterName;", "name", "error", "it", "Lkotlin/l;", "invoke", "(Ljava/lang/Exception;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class CartRepository$loadDifferenceProtocolDataIfNeeded$4 extends Lambda implements l<Exception, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CartRepository$loadDifferenceProtocolDataIfNeeded$4 INSTANCE = new CartRepository$loadDifferenceProtocolDataIfNeeded$4();

    public CartRepository$loadDifferenceProtocolDataIfNeeded$4() {
        super(1);
    }

    public final void invoke(@NotNull Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "404620831")) {
            iSurgeon.surgeon$dispatch("404620831", new Object[]{this, exc});
        } else {
            i.f(exc, "it");
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Exception) obj);
        return kotlin.l.a;
    }
}
