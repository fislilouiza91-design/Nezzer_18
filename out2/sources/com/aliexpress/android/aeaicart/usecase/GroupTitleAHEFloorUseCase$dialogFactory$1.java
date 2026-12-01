package com.aliexpress.android.aeaicart.usecase;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.beans.DialogBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/content/Context;", "ctx", "Lcom/aliexpress/android/aeaicart/ui/dialog/beans/DialogBean;", "bean", "Lcom/aliexpress/android/aeaicart/ui/dialog/d;", "invoke", "(Landroid/content/Context;Lcom/aliexpress/android/aeaicart/ui/dialog/beans/DialogBean;)Lcom/aliexpress/android/aeaicart/ui/dialog/d;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class GroupTitleAHEFloorUseCase$dialogFactory$1 extends Lambda implements kv1.p<Context, DialogBean, com.aliexpress.android.aeaicart.ui.dialog.d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final GroupTitleAHEFloorUseCase$dialogFactory$1 INSTANCE = new GroupTitleAHEFloorUseCase$dialogFactory$1();

    public GroupTitleAHEFloorUseCase$dialogFactory$1() {
        super(2);
    }

    @NotNull
    public final com.aliexpress.android.aeaicart.ui.dialog.d invoke(@NotNull Context context, @Nullable DialogBean dialogBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "15309581")) {
            return (com.aliexpress.android.aeaicart.ui.dialog.d) iSurgeon.surgeon$dispatch("15309581", new Object[]{this, context, dialogBean});
        }
        kotlin.jvm.internal.i.f(context, "ctx");
        return new com.aliexpress.android.aeaicart.ui.dialog.d(context, dialogBean);
    }
}
