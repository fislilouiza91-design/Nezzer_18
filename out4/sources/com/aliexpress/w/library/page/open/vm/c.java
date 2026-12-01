package com.aliexpress.w.library.page.open.vm;

import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static a a(OpenSetAddressFragment openSetAddressFragment) {
        SimpleRepository simpleRepository = new SimpleRepository("mtop.aliexpress.wallet.portal.asyncRegister");
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-579158756") ? (a) iSurgeon.surgeon$dispatch("-579158756", new Object[]{openSetAddressFragment, simpleRepository, aVar}) : (a) new z0(openSetAddressFragment, new b(simpleRepository, aVar)).a(a.class);
    }
}
