package com.aliexpress.android.moduleaidetail.ui.headerimage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "<anonymous parameter 0>", "<anonymous parameter 1>", "invoke", "(ZZ)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class HeaderVideoLifecycle$1 extends Lambda implements kv1.p<Boolean, Boolean, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HeaderVideoLifecycle$1 INSTANCE = new HeaderVideoLifecycle$1();

    public HeaderVideoLifecycle$1() {
        super(2);
    }

    @NotNull
    public final Boolean invoke(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1583270335") ? (Boolean) iSurgeon.surgeon$dispatch("-1583270335", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)}) : Boolean.FALSE;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
    }
}
