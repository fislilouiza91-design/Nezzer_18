package com.aliexpress.android.placeorder.types.address;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.WithUtParams;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AddressData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public List<MailingAddressView> addresses;

    @Nullable
    public String cornerMode;
    public boolean disableUpdate;

    @Nullable
    public String targetAddressLanguage;

    @Nullable
    public String title;

    @Nullable
    @JSONField(alternateNames = {"toast"}, name = "toastString")
    public String toastString;

    @Nullable
    public WithUtParams.UtParams utParams;

    @Nullable
    public MailingAddressView currentAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1293804762")) {
            return (MailingAddressView) iSurgeon.surgeon$dispatch("1293804762", new Object[]{this});
        }
        List<MailingAddressView> list = this.addresses;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.addresses.get(0);
    }
}
