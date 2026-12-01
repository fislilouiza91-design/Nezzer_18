package com.aliexpress.android.aeaicart.viewmodel.floor;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/Context;", "ctx", "Lou/b;", "invoke", "(Landroid/content/Context;)Lou/b;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class ProductAHEFloorViewModel$loadingDialogFactory$1 extends Lambda implements l<Context, ou.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ProductAHEFloorViewModel$loadingDialogFactory$1 INSTANCE = new ProductAHEFloorViewModel$loadingDialogFactory$1();

    public ProductAHEFloorViewModel$loadingDialogFactory$1() {
        super(1);
    }

    @NotNull
    public final ou.b invoke(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256209235")) {
            return (ou.b) iSurgeon.surgeon$dispatch("256209235", new Object[]{this, context});
        }
        kotlin.jvm.internal.i.f(context, "ctx");
        return new ou.b(context, context.getString(2131888176));
    }
}
