package com.alibaba.aliexpresshd.push;

import com.alibaba.aliexpresshd.push.pojo.NSUpdateUserSettingV2;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k implements d61.f.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f8780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ char f8781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ NotificationExtendView f8782c;

    public k(NotificationExtendView notificationExtendView, long j10, char c10) {
        this.f8782c = notificationExtendView;
        this.f8780a = j10;
        this.f8781b = c10;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1884138840")) {
            return (String) iSurgeon.surgeon$dispatch("1884138840", new Object[]{this, bVar});
        }
        NSUpdateUserSettingV2 nSUpdateUserSettingV2 = new NSUpdateUserSettingV2();
        nSUpdateUserSettingV2.setLocal(LanguageUtil.getAppLanguage(this.f8782c.f8700m));
        nSUpdateUserSettingV2.setMessageTypeId(String.valueOf(this.f8780a));
        nSUpdateUserSettingV2.setStatus(String.valueOf(this.f8781b));
        nSUpdateUserSettingV2.setAppName();
        try {
            nSUpdateUserSettingV2.setMemberSeq(String.valueOf(j61.a.b().c().memberSeq));
            nSUpdateUserSettingV2.request();
            return CodeInputView.EMPTY_TEXT;
        } catch (Exception e10) {
            eu0.i.a("NotificationExtendView_asyncUpdateMsgReceiveSettingExt", e10);
            e10.printStackTrace();
            return CodeInputView.EMPTY_TEXT;
        }
    }
}
