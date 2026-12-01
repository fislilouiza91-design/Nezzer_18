package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.message.service.IMessageService;
import com.aliexpress.module.message.service.widgets.MsgRemindView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEIMMessageViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEIMMESSAGEVIEW_AEIMMESSAGEVIEW = -9070052711192554869L;
    public static final long DXAEIMMESSAGEVIEW_BADGETEXTCOLOR = -5823545509892815451L;
    public static final long DXAEIMMESSAGEVIEW_BADGEVIEWCOLOR = -3373008446309871973L;
    public static final long DXAEIMMESSAGEVIEW_FORCEDISPLAYREDDOT = -2967169231084222151L;
    public static final long DXAEIMMESSAGEVIEW_ICONCOLOR = 2996147367631721393L;
    public static final long DXAEIMMESSAGEVIEW_ICONTYPE = 3509390045048604755L;
    private int badgeTextColor;
    private int badgeViewColor;
    private boolean forceDisplayRedDot;
    private int iconColor;
    private String iconType;

    @WidgetNode(id = AHEAEIMMessageViewWidgetNode.DXAEIMMESSAGEVIEW_AEIMMESSAGEVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2101812470") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("2101812470", new Object[]{this, obj}) : new AHEAEIMMessageViewWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "404379487") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("404379487", new Object[]{this, obj}) : new AHEAEIMMessageViewWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685927635")) {
            iSurgeon.surgeon$dispatch("-1685927635", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "771786539")) {
            iSurgeon.surgeon$dispatch("771786539", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEIMMessageViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEIMMessageViewWidgetNode aHEAEIMMessageViewWidgetNode = (AHEAEIMMessageViewWidgetNode) aHEWidgetNode;
        this.badgeTextColor = aHEAEIMMessageViewWidgetNode.badgeTextColor;
        this.badgeViewColor = aHEAEIMMessageViewWidgetNode.badgeViewColor;
        this.forceDisplayRedDot = aHEAEIMMessageViewWidgetNode.forceDisplayRedDot;
        this.iconColor = aHEAEIMMessageViewWidgetNode.iconColor;
        this.iconType = aHEAEIMMessageViewWidgetNode.iconType;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1053596139") ? (View) iSurgeon.surgeon$dispatch("1053596139", new Object[]{this, context}) : com.alibaba.droid.ripper.c.getServiceInstance(IMessageService.class).buildMsgRemindView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1346172396")) {
            iSurgeon.surgeon$dispatch("1346172396", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "284436847")) {
            iSurgeon.surgeon$dispatch("284436847", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view instanceof MsgRemindView) {
            MsgRemindView msgRemindView = (MsgRemindView) view;
            if (this.iconColor != 0) {
                msgRemindView.setMsgIconColorFilter(new PorterDuffColorFilter(this.iconColor, PorterDuff.Mode.SRC_ATOP));
            }
            if ("Bubble".equals(this.iconType)) {
                msgRemindView.setUiIconType(MsgRemindView.IconType.BUBBLE);
            } else if ("Bell".equals(this.iconType)) {
                msgRemindView.setUiIconType(MsgRemindView.IconType.BELL);
            } else if ("BellV2".equals(this.iconType)) {
                msgRemindView.setUiIconType(MsgRemindView.IconType.BELL_V2);
            }
            int i = this.badgeTextColor;
            if (i != 0) {
                msgRemindView.setBadgeTextColor(i);
            }
            int i2 = this.badgeViewColor;
            if (i2 != 0) {
                msgRemindView.setBadgeViewColor(i2);
            }
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "682827866")) {
            iSurgeon.surgeon$dispatch("682827866", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == DXAEIMMESSAGEVIEW_BADGETEXTCOLOR) {
            this.badgeTextColor = i;
            return;
        }
        if (j == DXAEIMMESSAGEVIEW_BADGEVIEWCOLOR) {
            this.badgeViewColor = i;
            return;
        }
        if (j == DXAEIMMESSAGEVIEW_FORCEDISPLAYREDDOT) {
            this.forceDisplayRedDot = i != 0;
        } else if (j == 2996147367631721393L) {
            this.iconColor = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "719867511")) {
            iSurgeon.surgeon$dispatch("719867511", new Object[]{this, Long.valueOf(j), str});
        } else if (j == DXAEIMMESSAGEVIEW_ICONTYPE) {
            this.iconType = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
