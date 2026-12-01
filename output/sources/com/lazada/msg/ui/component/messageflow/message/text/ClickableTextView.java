package com.lazada.msg.ui.component.messageflow.message.text;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ClickableTextView extends TextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int ALLOWED_STATUS = 1;
    public static final String APP_MONITOR_TAG_MESSAGE = "messageBox";
    public static final String AUTO_LINK_STATUS_KEY = "autoLinkStatus";
    public static final String AUTO_LINK_STATUS_SEPARATOR = "###";
    public static final int NOT_ALLOWED_STATUS = 0;
    public static final int UNDEFINED_STATUS = -1;
    public static int autoLinkMaskStatus = -1;

    public ClickableTextView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a();
    }

    public static void setNotAllowedAutoLinkStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683406717")) {
            iSurgeon.surgeon$dispatch("683406717", new Object[0]);
        } else {
            autoLinkMaskStatus = 0;
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932970891")) {
            iSurgeon.surgeon$dispatch("932970891", new Object[]{this});
            return;
        }
        if (autoLinkMaskStatus == -1) {
            autoLinkMaskStatus = 1;
        }
        setAutoLinkMask(autoLinkMaskStatus == 1 ? 15 : 0);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567990702")) {
            iSurgeon.surgeon$dispatch("-567990702", new Object[]{this, charSequence, bufferType});
            return;
        }
        try {
            super.setText(charSequence, bufferType);
        } catch (Exception e12) {
            setNotAllowedAutoLinkStatus();
            setAutoLinkMask(0);
            super.setText(charSequence);
            MessageLog.e("ClickableTextView", "setText exception: " + Log.getStackTraceString(e12));
        }
    }

    public ClickableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public ClickableTextView(Context context) {
        super(context);
        a();
    }
}
