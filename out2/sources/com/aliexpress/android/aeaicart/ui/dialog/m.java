package com.aliexpress.android.aeaicart.ui.dialog;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.manage.ReachLimitGroup;
import com.aliexpress.android.aeaicart.types.manage.ReachLimitProduct;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m implements ou.f.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CartManageDialog a;
    public final /* synthetic */ List<ReachLimitProduct> b;

    /* JADX WARN: Multi-variable type inference failed */
    public m(CartManageDialog cartManageDialog, List<? extends ReachLimitProduct> list) {
        this.a = cartManageDialog;
        this.b = list;
    }

    @Override // ou.f.b
    public final void a(int i, @NotNull ou.f.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1481139153")) {
            iSurgeon.surgeon$dispatch("-1481139153", new Object[]{this, Integer.valueOf(i), aVar});
            return;
        }
        List<ReachLimitProduct> list = this.b;
        CartManageDialog cartManageDialog = this.a;
        if (i != 0) {
            CartManageDialog.b bVarJ2 = cartManageDialog.J2();
            if (bVarJ2 != null) {
                bVarJ2.a("ISLAND_ASYNC_DELETE", list);
                return;
            }
            return;
        }
        CartManageDialog.b bVarJ3 = cartManageDialog.J2();
        if (bVarJ3 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!kotlin.jvm.internal.i.a(((ReachLimitProduct) obj).groupType, ReachLimitGroup.GROUP_TYPE_UNAVAILABLE)) {
                    arrayList.add(obj);
                }
            }
            bVarJ3.a("ISLAND_ASYNC_MOVE_WISHLIST", arrayList);
        }
    }
}
