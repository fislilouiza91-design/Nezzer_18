package com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import fz.b;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lfz/b;", "it", InitSecurityBridge.BLANK_STRING, "invoke", "(Lfz/b;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class DaiCacheDataSource$resetWithCurrentList$1$1 extends Lambda implements l<b, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Set<String> $currentProductIds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DaiCacheDataSource$resetWithCurrentList$1$1(Set<String> set) {
        super(1);
        this.$currentProductIds = set;
    }

    @NotNull
    public final Boolean invoke(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1059705946")) {
            return (Boolean) iSurgeon.surgeon$dispatch("1059705946", new Object[]{this, bVar});
        }
        i.f(bVar, "it");
        return Boolean.valueOf(this.$currentProductIds.contains(bVar.c()));
    }
}
