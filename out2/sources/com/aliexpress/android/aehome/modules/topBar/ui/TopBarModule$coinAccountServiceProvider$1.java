package com.aliexpress.android.aehome.modules.topBar.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.coinsdk.service.ICoinAccountService;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/aliexpress/module/coinsdk/service/ICoinAccountService;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class TopBarModule$coinAccountServiceProvider$1 extends Lambda implements kv1.a<ICoinAccountService> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final TopBarModule$coinAccountServiceProvider$1 INSTANCE = new TopBarModule$coinAccountServiceProvider$1();

    public TopBarModule$coinAccountServiceProvider$1() {
        super(0);
    }

    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final ICoinAccountService m248invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1913889812") ? (ICoinAccountService) iSurgeon.surgeon$dispatch("-1913889812", new Object[]{this}) : com.alibaba.droid.ripper.c.getServiceInstance(ICoinAccountService.class);
    }
}
