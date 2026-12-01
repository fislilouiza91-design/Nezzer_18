package com.aliexpress.android.home.base.lawfulpermission.ru;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.lawfulpermission.BaseLawfulPermChecker;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import com.aliexpress.service.utils.x;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import l40.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/home/base/lawfulpermission/ru/LawfulPermCheckerRU;", "Lcom/aliexpress/android/home/base/lawfulpermission/BaseLawfulPermChecker;", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LawfulPermCheckerRU extends BaseLawfulPermChecker {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.home.base.lawfulpermission.BaseLawfulPermChecker
    @NotNull
    public final AEBasicDialogFragment d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "649519823") ? (AEBasicDialogFragment) iSurgeon.surgeon$dispatch("649519823", new Object[]{this}) : new PermissionListDialogRU();
    }

    @Override // com.aliexpress.android.home.base.lawfulpermission.BaseLawfulPermChecker
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-901610920")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-901610920", new Object[]{this})).booleanValue();
        }
        String strG = tg0.e.q().g();
        if (x.a(strG, "RU") && f.a.b(strG)) {
            return !ib0.a.c().a(i.l(strG, "key_lawful_dialog_shown"), false);
        }
        return false;
    }
}
