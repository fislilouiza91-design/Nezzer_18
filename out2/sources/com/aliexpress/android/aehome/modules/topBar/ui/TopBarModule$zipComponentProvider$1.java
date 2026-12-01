package com.aliexpress.android.aehome.modules.topBar.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module_shipping_address_service.IShippingAddressService;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ls51/a;", "invoke", "()Ls51/a;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class TopBarModule$zipComponentProvider$1 extends Lambda implements kv1.a<s51.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final TopBarModule$zipComponentProvider$1 INSTANCE = new TopBarModule$zipComponentProvider$1();

    public TopBarModule$zipComponentProvider$1() {
        super(0);
    }

    @Nullable
    public final s51.a invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354862223")) {
            return (s51.a) iSurgeon.surgeon$dispatch("1354862223", new Object[]{this});
        }
        IShippingAddressService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShippingAddressService.class);
        if (serviceInstance != null) {
            return serviceInstance.createZipCodePrepositionComponent();
        }
        return null;
    }
}
