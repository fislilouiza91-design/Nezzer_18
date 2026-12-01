package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.data.model.selectAddress.SelectContentInfo;
import com.lazada.msg.ui.fragment.MessageListFragment;
import com.taobao.downloader.util.DownloadErrorCode;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u implements EventListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public WeakReference<MessageListFragment> a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean onEvent(Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998910602")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-998910602", new Object[]{this, event})).booleanValue();
        }
        MessageListFragment messageListFragment = this.a.get();
        if (messageListFragment == null || messageListFragment.U2() == null) {
            return false;
        }
        tm1.a aVarU2 = messageListFragment.U2();
        switch (event.key) {
            case 104:
                Object obj = event.ext;
                if (obj instanceof SelectContentInfo) {
                    aVarU2.h((SelectContentInfo) obj);
                }
                return true;
            case DownloadErrorCode.MV_CANTWRITE /* 105 */:
                aVarU2.p();
                return true;
            case 106:
                aVarU2.q();
                return true;
            case 107:
                aVarU2.o();
                return true;
            default:
                return true;
        }
    }
}
