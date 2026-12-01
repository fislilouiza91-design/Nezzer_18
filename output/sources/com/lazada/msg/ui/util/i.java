package com.lazada.msg.ui.util;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.provider.MultiLanguageProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class i implements MultiLanguageProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f48207a;

    @Override // com.taobao.message.kit.provider.MultiLanguageProvider
    public final String getString(String str, String str2) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1739196911")) {
            return (String) iSurgeon.surgeon$dispatch("-1739196911", new Object[]{this, str, str2});
        }
        Context context = this.f48207a;
        if (context != null) {
            if ("message_read".equals(str)) {
                string = context.getResources().getString(2131889038);
            } else if (MultiLanguageProvider.MESSAGE_UN_READ.equals(str)) {
                string = context.getString(2131889102);
            } else if (MultiLanguageProvider.MESSAGE_DRAFT.equals(str)) {
                string = context.getString(2131888997);
            } else {
                string = MultiLanguageProvider.MESSAGE_FAILED_TOSEND.equals(str) ? context.getString(2131889002) : null;
            }
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        return str2;
    }
}
