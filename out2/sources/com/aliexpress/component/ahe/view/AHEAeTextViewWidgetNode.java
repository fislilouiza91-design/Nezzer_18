package com.aliexpress.component.ahe.view;

import android.graphics.Typeface;
import android.text.Html;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHETextViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.model.bean.AdcStatusBarBean;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAeTextViewWidgetNode extends AHETextViewWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAETEXTVIEW_HTMLTEXT = 3234380036921181282L;
    public static final long DXAETEXTVIEW_ISINCLUDEFONTPADDING = -2823321345956782334L;
    public static final long DX_AETEXTVIEW = 2939492780234449872L;
    public static final long DX_AETEXTVIEW_FONTFAMILY = -1608910353835416797L;
    String textFontFamily = "regular";
    String htmlText = InitSecurityBridge.BLANK_STRING;
    boolean isIncludeFontPadding = true;

    @WidgetNode(ids = {-2672364288628517304L, 2939492780234449872L})
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "987642450") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("987642450", new Object[]{this, obj}) : new AHEAeTextViewWidgetNode();
        }
    }

    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "409112763") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("409112763", new Object[]{this, obj}) : new AHEAeTextViewWidgetNode();
    }

    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2057774489")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2057774489", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (!(aHEWidgetNode instanceof AHEAeTextViewWidgetNode)) {
            return false;
        }
        AHEAeTextViewWidgetNode aHEAeTextViewWidgetNode = (AHEAeTextViewWidgetNode) aHEWidgetNode;
        if (isSameText(this.htmlText, aHEAeTextViewWidgetNode.htmlText) && isSameText(this.textFontFamily, aHEAeTextViewWidgetNode.textFontFamily)) {
            return normalTextChanged(aHEWidgetNode);
        }
        return true;
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892461197")) {
            return ((Integer) iSurgeon.surgeon$dispatch("892461197", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == -2823321345956782334L) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804151590")) {
            return (String) iSurgeon.surgeon$dispatch("-804151590", new Object[]{this, Long.valueOf(j)});
        }
        return j == -1608910353835416797L ? "regular" : super.getDefaultValueForStringAttr(j);
    }

    public int getDirection() {
        boolean zP;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780189331")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1780189331", new Object[]{this})).intValue();
        }
        try {
            zP = com.aliexpress.service.utils.a.p(com.aidc.immortal.a.a);
        } catch (Exception unused) {
            zP = false;
        }
        return zP ? 1 : 0;
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1550324103")) {
            iSurgeon.surgeon$dispatch("1550324103", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        super.onClone(aHEWidgetNode, z);
        if (aHEWidgetNode instanceof AHEAeTextViewWidgetNode) {
            AHEAeTextViewWidgetNode aHEAeTextViewWidgetNode = (AHEAeTextViewWidgetNode) aHEWidgetNode;
            this.textFontFamily = aHEAeTextViewWidgetNode.textFontFamily;
            this.isIncludeFontPadding = aHEAeTextViewWidgetNode.isIncludeFontPadding;
            this.htmlText = aHEAeTextViewWidgetNode.htmlText;
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478936906")) {
            iSurgeon.surgeon$dispatch("-1478936906", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        super.onSetIntAttribute(j, i);
        if (j == -2823321345956782334L) {
            this.isIncludeFontPadding = i == 1;
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1193254611")) {
            iSurgeon.surgeon$dispatch("1193254611", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        super.onSetStringAttribute(j, str);
        if (j == -1608910353835416797L) {
            this.textFontFamily = str;
        } else if (j == 3234380036921181282L) {
            this.htmlText = str;
        }
    }

    public void setNativeText(TextView textView, CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "390468327")) {
            iSurgeon.surgeon$dispatch("390468327", new Object[]{this, textView, charSequence});
            return;
        }
        if (TextUtils.isEmpty(this.htmlText)) {
            super.setNativeText(textView, charSequence);
            return;
        }
        try {
            setText(Html.fromHtml(this.htmlText));
            textView.setText(Html.fromHtml(this.htmlText));
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("DXAeTextViewWidgetNode", e, new Object[0]);
            super.setNativeText(textView, charSequence);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    public void setNativeTextStyle(TextView textView, int i) {
        int i2;
        int i3 = 1;
        byte b = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "752152663")) {
            iSurgeon.surgeon$dispatch("752152663", new Object[]{this, textView, Integer.valueOf(i)});
        }
        textView.setTypeface(Typeface.defaultFromStyle(0));
        textView.setIncludeFontPadding(this.isIncludeFontPadding);
        if (i == 0) {
            i2 = 0;
        } else if (i == 1) {
            i2 = 1;
        } else if (i == 2) {
            i2 = 2;
        } else if (i != 3) {
            i2 = 0;
        } else {
            i2 = 3;
        }
        Typeface typefaceC = bc0.j.a.c(textView.getContext(), i2, this.textFontFamily);
        if (typefaceC != null) {
            textView.setTypeface(typefaceC);
            return;
        }
        String str = this.textFontFamily;
        str.getClass();
        switch (str.hashCode()) {
            case -1078030475:
                if (!str.equals("medium")) {
                    b = -1;
                }
                break;
            case 3029637:
                if (!str.equals("bold")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 3559065:
                if (!str.equals("thin")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 93818879:
                if (!str.equals("black")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 102970646:
                if (!str.equals(AdcStatusBarBean.STATUS_BAR_STYLE_LIGHT)) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 1086463900:
                if (!str.equals("regular")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                textView.setTypeface(Typeface.create("sans-serif-medium", i2));
                break;
            case 1:
                if (i == 2) {
                    i3 = 3;
                } else if (i != 0) {
                    i3 = i2;
                }
                textView.setTypeface(Typeface.defaultFromStyle(i3));
                break;
            case 2:
                textView.setTypeface(Typeface.create("sans-serif-thin", i2));
                break;
            case 3:
                textView.setTypeface(Typeface.create("sans-serif-black", i2));
                break;
            case 4:
                textView.setTypeface(Typeface.create("sans-serif-light", i2));
                break;
            case 5:
                textView.setTypeface(Typeface.defaultFromStyle(i2));
                break;
        }
    }
}
