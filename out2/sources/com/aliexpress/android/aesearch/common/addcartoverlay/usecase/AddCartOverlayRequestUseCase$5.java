package com.aliexpress.android.aesearch.common.addcartoverlay.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AddCartOverlayRequestUseCase$5 extends Lambda implements kv1.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AddCartOverlayRequestUseCase$5 INSTANCE = new AddCartOverlayRequestUseCase$5();

    public AddCartOverlayRequestUseCase$5() {
        super(0);
    }

    @NotNull
    public final String invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1733706179") ? (String) iSurgeon.surgeon$dispatch("1733706179", new Object[]{this}) : "4.7";
    }
}
