package com.aliexpress.android.aesearch.category.module.content.floor.lv3;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class CategoryLv3FloorDelegate$1 extends Lambda implements kv1.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CategoryLv3FloorDelegate$1 INSTANCE = new CategoryLv3FloorDelegate$1();

    public CategoryLv3FloorDelegate$1() {
        super(0);
    }

    @NotNull
    public final String invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1631212215") ? (String) iSurgeon.surgeon$dispatch("-1631212215", new Object[]{this}) : InitSecurityBridge.BLANK_STRING;
    }
}
