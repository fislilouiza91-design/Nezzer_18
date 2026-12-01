package com.aliexpress.w.library.page.bonus.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/w/library/page/bonus/bean/BonusType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Available", "Pending", "Frozen", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum BonusType {
    Available,
    Pending,
    Frozen;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: com.aliexpress.w.library.page.bonus.bean.BonusType$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final BonusType a(@NotNull String type) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1229249588")) {
                return (BonusType) iSurgeon.surgeon$dispatch("-1229249588", new Object[]{this, type});
            }
            i.f(type, "type");
            if (type.equals("pending")) {
                return BonusType.Pending;
            }
            return type.equals("frozen") ? BonusType.Frozen : BonusType.Available;
        }
    }
}
