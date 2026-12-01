package com.aliexpress.module.shippingaddress.pojo;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.MailingAddress;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AddressListTipInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String LEVEL_ERROR = "error";
    public String actionUrl;
    public String level;
    public String text;

    public static AddressListTipInfo from(MailingAddress mailingAddress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "36845339")) {
            return (AddressListTipInfo) iSurgeon.surgeon$dispatch("36845339", new Object[]{mailingAddress});
        }
        if (mailingAddress instanceof CompatMailingAddress) {
            return ((CompatMailingAddress) mailingAddress).tipInfo;
        }
        return null;
    }

    public static boolean isValid(AddressListTipInfo addressListTipInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620211386")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1620211386", new Object[]{addressListTipInfo})).booleanValue();
        }
        return (addressListTipInfo == null || TextUtils.isEmpty(addressListTipInfo.text)) ? false : true;
    }

    public boolean hasActionUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1946255805") ? ((Boolean) iSurgeon.surgeon$dispatch("-1946255805", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(this.actionUrl);
    }

    public boolean isErrorLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1224851556") ? ((Boolean) iSurgeon.surgeon$dispatch("-1224851556", new Object[]{this})).booleanValue() : "error".equalsIgnoreCase(this.level);
    }
}
