package com.taobao.message.opensdk.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ClickableTextView extends AppCompatTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int ALLOWED_STATUS = 1;
    public static final String APP_MONITOR_TAG_MESSAGE = "messageBox";
    public static final String AUTO_LINK_STATUS_KEY = "autoLinkStatus";
    public static final String AUTO_LINK_STATUS_SEPARATOR = "###";
    public static final int NOT_ALLOWED_STATUS = 0;
    public static final int UNDEFINED_STATUS = -1;
    public static int autoLinkMaskStatus = -1;

    public ClickableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1172321745")) {
            iSurgeon.surgeon$dispatch("1172321745", new Object[]{this});
            return;
        }
        if (autoLinkMaskStatus == -1) {
            autoLinkMaskStatus = 1;
        }
        setAutoLinkMask(autoLinkMaskStatus == 1 ? 15 : 0);
    }

    public static void setNotAllowedAutoLinkStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023075209")) {
            iSurgeon.surgeon$dispatch("-2023075209", new Object[0]);
        } else {
            autoLinkMaskStatus = 0;
        }
    }

    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1521582412")) {
            iSurgeon.surgeon$dispatch("1521582412", new Object[]{this, charSequence, bufferType});
            return;
        }
        try {
            super/*android.widget.TextView*/.setText(charSequence, bufferType);
        } catch (Exception e) {
            setNotAllowedAutoLinkStatus();
            setAutoLinkMask(0);
            super/*android.widget.TextView*/.setText(charSequence);
            MessageLog.e("ClickableTextView", "setText exception: " + Log.getStackTraceString(e));
        }
    }

    public ClickableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public ClickableTextView(Context context) {
        super(context);
        init();
    }
}
