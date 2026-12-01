package com.lazada.msg.ui.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.NotificationTrackProvider;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ NotificationTrackProvider.NoticeEvent a;
    public final /* synthetic */ NotificationTrackProvider.NoticeEvent b;

    public x(NotificationTrackProvider.NoticeEvent noticeEvent, NotificationTrackProvider.NoticeEvent noticeEvent2) {
        this.a = noticeEvent;
        this.b = noticeEvent2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "560037276")) {
            iSurgeon.surgeon$dispatch("560037276", new Object[]{this});
            return;
        }
        NotificationTrackProvider notificationTrackProvider = ConfigManager.getInstance().getNotificationTrackProvider();
        if (notificationTrackProvider != null) {
            notificationTrackProvider.onTrackEvent(this.a);
            NotificationTrackProvider.NoticeEvent noticeEvent = this.b;
            String str = (String) noticeEvent.getExtras().get("agooMsgId");
            String str2 = (String) noticeEvent.getExtras().get("agooTaskId");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            notificationTrackProvider.onAgooClickMsg(n.a(), str, str2);
        }
    }
}
