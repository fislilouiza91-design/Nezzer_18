package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEImageWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.res.widget.iconfont.IconView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEGlobalIconFontViewWidgetNode extends AHEImageWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXGLOBALICONFONTVIEW_CODE = 33283524239L;
    public static final long DXGLOBALICONFONTVIEW_GLOBALICONFONTVIEW = 3149582829834774302L;
    public static final long DXGLOBALICONFONTVIEW_ICONFONTCOLOR = -6163992493689323444L;
    public static final long DXGLOBALICONFONTVIEW_ICONFONTSIZE = -437353276880421913L;
    public static final long DXGLOBALICONFONTVIEW_MODE = 36169205049L;
    private String code;
    private int mode = 0;
    private String iconFontColor = "#3B3B3B";
    private int iconFontSize = 26;

    @WidgetNode(id = AHEGlobalIconFontViewWidgetNode.DXGLOBALICONFONTVIEW_GLOBALICONFONTVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1366964748") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1366964748", new Object[]{this, obj}) : new AHEGlobalIconFontViewWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1230050699") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1230050699", new Object[]{this, obj}) : new AHEGlobalIconFontViewWidgetNode();
    }

    public double getDefaultValueForDoubleAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "354178798")) {
            return ((Double) iSurgeon.surgeon$dispatch("354178798", new Object[]{this, Long.valueOf(j)})).doubleValue();
        }
        if (j == this.iconFontSize) {
            return 26.0d;
        }
        if (j == DXGLOBALICONFONTVIEW_ICONFONTCOLOR) {
            this.iconFontColor = String.valueOf(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
        }
        return super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.getDefaultValueForDoubleAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9572183")) {
            iSurgeon.surgeon$dispatch("9572183", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1703503679")) {
            iSurgeon.surgeon$dispatch("-1703503679", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEGlobalIconFontViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEGlobalIconFontViewWidgetNode aHEGlobalIconFontViewWidgetNode = (AHEGlobalIconFontViewWidgetNode) aHEWidgetNode;
        this.code = aHEGlobalIconFontViewWidgetNode.code;
        this.mode = aHEGlobalIconFontViewWidgetNode.mode;
        this.iconFontColor = aHEGlobalIconFontViewWidgetNode.iconFontColor;
        this.iconFontSize = aHEGlobalIconFontViewWidgetNode.iconFontSize;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "554100353")) {
            return (View) iSurgeon.surgeon$dispatch("554100353", new Object[]{this, context});
        }
        if (TextUtils.isEmpty(this.code) || this.mode == 0) {
            return (TextUtils.isEmpty(this.code) || this.mode != 0) ? super.onCreateView(context) : new IconView(context);
        }
        return new AppCompatTextView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-688862334")) {
            iSurgeon.surgeon$dispatch("-688862334", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        long j;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979936665")) {
            iSurgeon.surgeon$dispatch("1979936665", new Object[]{this, context, view});
            return;
        }
        if (!TextUtils.isEmpty(this.code) && this.mode == 0 && (view instanceof IconView)) {
            IconView iconView = (IconView) view;
            try {
                if (this.code.startsWith("&#x")) {
                    String strReplace = this.code.replace("&#x", InitSecurityBridge.BLANK_STRING);
                    this.code = strReplace;
                    j = Long.parseLong(strReplace, 16);
                    int i = bc0.m.a.get((int) j);
                    if (i != 0) {
                        iconView.setDrawableResource(i);
                    }
                } else {
                    j = Long.parseLong(bc0.l.d(this.code), 16);
                }
                int i2 = bc0.m.a.get((int) j);
                if (i2 != 0) {
                    iconView.setDrawableResource(i2);
                }
                String str = this.iconFontColor;
                if (str != null) {
                    iconView.setColorFilter(Color.parseColor(str));
                }
                int i3 = this.iconFontSize;
                if (i3 != 0) {
                    iconView.setSize(o6.d.b(i3, com.aidc.immortal.a.a));
                    return;
                }
                return;
            } catch (Exception unused) {
                iconView.setColorFilter(0);
                return;
            }
        }
        if (TextUtils.isEmpty(this.code) || !(view instanceof AppCompatTextView)) {
            super.onRenderView(context, view);
            return;
        }
        TypedValue.applyDimension(1, this.iconFontSize, context.getResources().getDisplayMetrics());
        AppCompatTextView appCompatTextView = (AppCompatTextView) view;
        appCompatTextView.setTextAppearance(context, 2131952407);
        if (this.code.startsWith("&#xe")) {
            appCompatTextView.setText(bc0.l.b(context, this.code));
        } else {
            int iB = bc0.l.b(context, bc0.l.d(this.code));
            if (iB != 0) {
                appCompatTextView.setText(iB);
            }
        }
        int i4 = this.iconFontSize;
        if (i4 != 0) {
            appCompatTextView.setTextSize(i4);
        }
        String str2 = this.iconFontColor;
        if (str2 != null) {
            try {
                appCompatTextView.setTextColor(Color.parseColor(str2));
            } catch (Exception unused2) {
                appCompatTextView.setTextColor(0);
            }
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484114416")) {
            iSurgeon.surgeon$dispatch("484114416", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == DXGLOBALICONFONTVIEW_ICONFONTSIZE) {
            this.iconFontSize = i;
        } else if (j == DXGLOBALICONFONTVIEW_MODE) {
            this.mode = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "621446925")) {
            iSurgeon.surgeon$dispatch("621446925", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == DXGLOBALICONFONTVIEW_CODE) {
            this.code = str;
        } else if (j == DXGLOBALICONFONTVIEW_ICONFONTCOLOR) {
            this.iconFontColor = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
