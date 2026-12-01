package com.taobao.message.ripple;

import androidx.annotation.NonNull;
import androidx.collection.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.ripple.datasource.dataobject.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RippleMessageSummaryManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static i<IMessageSummaryTransform<Message, CallContext>> messageSummaryHooks = new i<>();

    public static IMessageSummaryTransform<Message, CallContext> getMessageSummaryTransform(@NonNull Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1224338361") ? (IMessageSummaryTransform) iSurgeon.surgeon$dispatch("1224338361", new Object[]{num}) : (IMessageSummaryTransform) messageSummaryHooks.e(num.intValue(), (Integer) null);
    }

    public static void registerMessageSummaryTansform(@NonNull Integer num, @NonNull IMessageSummaryTransform<Message, CallContext> iMessageSummaryTransform) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073266572")) {
            iSurgeon.surgeon$dispatch("2073266572", new Object[]{num, iMessageSummaryTransform});
        } else {
            messageSummaryHooks.g(num.intValue(), iMessageSummaryTransform);
        }
    }
}
