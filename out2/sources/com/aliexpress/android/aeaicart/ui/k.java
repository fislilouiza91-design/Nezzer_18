package com.aliexpress.android.aeaicart.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.manage.ReachLimitProduct;
import com.aliexpress.android.aeaicart.ui.dialog.CartManageDialog;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$repackageAndReload$5$1;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements CartManageDialog.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PageViewModel$repackageAndReload$5$1 a;

    public k(PageViewModel$repackageAndReload$5$1 pageViewModel$repackageAndReload$5$1) {
        this.a = pageViewModel$repackageAndReload$5$1;
    }

    @Override // com.aliexpress.android.aeaicart.ui.dialog.CartManageDialog.b
    public final void a(@NotNull String str, @NotNull List<? extends ReachLimitProduct> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1960160424")) {
            iSurgeon.surgeon$dispatch("-1960160424", new Object[]{this, str, list});
            return;
        }
        kotlin.jvm.internal.i.f(list, "selectedItems");
        if (list.isEmpty()) {
            return;
        }
        invoke(str, list);
    }
}
