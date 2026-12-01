package com.aliexpress.android.home.base.lawfulpermission.kr;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.lawfulpermission.BaseLawfulPermChecker;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import com.aliexpress.service.utils.x;
import ib0.a;
import kotlin.Metadata;
import l40.f;
import org.jetbrains.annotations.NotNull;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/home/base/lawfulpermission/kr/LawfulPermCheckerKR;", "Lcom/aliexpress/android/home/base/lawfulpermission/BaseLawfulPermChecker;", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LawfulPermCheckerKR extends BaseLawfulPermChecker {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.home.base.lawfulpermission.BaseLawfulPermChecker
    @NotNull
    public final AEBasicDialogFragment d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1600433897") ? (AEBasicDialogFragment) iSurgeon.surgeon$dispatch("-1600433897", new Object[]{this}) : new PermissionListDialogKR();
    }

    @Override // com.aliexpress.android.home.base.lawfulpermission.BaseLawfulPermChecker
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792633584")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-792633584", new Object[]{this})).booleanValue();
        }
        return !a.c().a("new_user_landing_need_enter_landing", true) && a.c().a("new_user_landing_need_show_new_user_kr_lawful", true) && f.a.a() && x.a(e.q().g(), "KR");
    }
}
