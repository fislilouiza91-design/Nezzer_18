package com.aliexpress.android.aesearch.common.addcartoverlay.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AddCartOverlayRequestUseCase$1 extends Lambda implements kv1.a<Integer> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AddCartOverlayRequestUseCase$1 INSTANCE = new AddCartOverlayRequestUseCase$1();

    public AddCartOverlayRequestUseCase$1() {
        super(0);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Integer m367invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "935086056")) {
            return (Integer) iSurgeon.surgeon$dispatch("935086056", new Object[]{this});
        }
        return 1;
    }
}
