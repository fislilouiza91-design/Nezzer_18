package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHETextViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEHalfBgRichViewWidgetNode extends AHETextViewWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAEHALFBGRICHVIEW_AEHALFBGRICHVIEW = -5936365354804677413L;
    public static final long DXAEHALFBGRICHVIEW_AREABACKGROUNDCOLOR = 8135223834371650731L;
    public static final long DXAEHALFBGRICHVIEW_BACKGROUNDCOLORAREA = -2818880887017547349L;
    public static final long DXAEHALFBGRICHVIEW_BOLDAREA = 1461764383058060578L;
    private String areaBackgroundColor;
    private JSONArray backgroundColorArea;
    private JSONArray boldArea;

    @WidgetNode(id = AHEAEHalfBgRichViewWidgetNode.AHEAEHALFBGRICHVIEW_AEHALFBGRICHVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "605602713") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("605602713", new Object[]{this, obj}) : new AHEAEHalfBgRichViewWidgetNode();
        }
    }

    private void addBackgroundArea(SpannableString spannableString, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1866062728")) {
            iSurgeon.surgeon$dispatch("1866062728", new Object[]{this, spannableString, str, str2});
            return;
        }
        if (!str.contains(str2) || TextUtils.isEmpty(this.areaBackgroundColor)) {
            return;
        }
        int iIndexOf = str.indexOf(str2);
        try {
            spannableString.setSpan(new com.aliexpress.component.ahe.view.widgets.c(Color.parseColor(this.areaBackgroundColor), getTextColor()), iIndexOf, str2.length() + iIndexOf, 33);
        } catch (IllegalArgumentException | StringIndexOutOfBoundsException e) {
            e.printStackTrace();
        }
    }

    private void addBoldArea(SpannableString spannableString, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1284007407")) {
            iSurgeon.surgeon$dispatch("-1284007407", new Object[]{this, spannableString, str, str2});
        } else if (str.contains(str2)) {
            int iIndexOf = str.indexOf(str2);
            spannableString.setSpan(new StyleSpan(1), iIndexOf, str2.length() + iIndexOf, 33);
        }
    }

    private void setSpanText(TextView textView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1446684121")) {
            iSurgeon.surgeon$dispatch("1446684121", new Object[]{this, textView, str});
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        JSONArray jSONArray = this.backgroundColorArea;
        if (jSONArray != null && !jSONArray.isEmpty()) {
            for (int i = 0; i < this.backgroundColorArea.size(); i++) {
                Object obj = this.backgroundColorArea.get(i);
                if (obj instanceof String) {
                    addBackgroundArea(spannableString, str, (String) obj);
                }
            }
        }
        JSONArray jSONArray2 = this.boldArea;
        if (jSONArray2 != null && !jSONArray2.isEmpty()) {
            for (int i2 = 0; i2 < this.boldArea.size(); i2++) {
                Object obj2 = this.boldArea.get(i2);
                if (obj2 instanceof String) {
                    addBoldArea(spannableString, str, (String) obj2);
                }
            }
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-27111166") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-27111166", new Object[]{this, obj}) : new AHEAEHalfBgRichViewWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1242638634")) {
            iSurgeon.surgeon$dispatch("1242638634", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018822670")) {
            iSurgeon.surgeon$dispatch("2018822670", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEHalfBgRichViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEHalfBgRichViewWidgetNode aHEAEHalfBgRichViewWidgetNode = (AHEAEHalfBgRichViewWidgetNode) aHEWidgetNode;
        this.areaBackgroundColor = aHEAEHalfBgRichViewWidgetNode.areaBackgroundColor;
        this.backgroundColorArea = aHEAEHalfBgRichViewWidgetNode.backgroundColorArea;
        this.boldArea = aHEAEHalfBgRichViewWidgetNode.boldArea;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "455329358") ? (View) iSurgeon.surgeon$dispatch("455329358", new Object[]{this, context}) : super.onCreateView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1933945551")) {
            iSurgeon.surgeon$dispatch("1933945551", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1081964180")) {
            iSurgeon.surgeon$dispatch("-1081964180", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }

    public void onSetListAttribute(long j, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267472309")) {
            iSurgeon.surgeon$dispatch("-267472309", new Object[]{this, Long.valueOf(j), jSONArray});
            return;
        }
        if (j == DXAEHALFBGRICHVIEW_BACKGROUNDCOLORAREA) {
            this.backgroundColorArea = jSONArray;
        } else if (j == DXAEHALFBGRICHVIEW_BOLDAREA) {
            this.boldArea = jSONArray;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onSetListAttribute(j, jSONArray);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1066229542")) {
            iSurgeon.surgeon$dispatch("-1066229542", new Object[]{this, Long.valueOf(j), str});
        } else if (j == DXAEHALFBGRICHVIEW_AREABACKGROUNDCOLOR) {
            this.areaBackgroundColor = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    public void setNativeText(TextView textView, CharSequence charSequence) {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212434176")) {
            iSurgeon.surgeon$dispatch("-1212434176", new Object[]{this, textView, charSequence});
            return;
        }
        JSONArray jSONArray2 = this.backgroundColorArea;
        if ((jSONArray2 == null || jSONArray2.isEmpty()) && ((jSONArray = this.boldArea) == null || jSONArray.isEmpty())) {
            super.setNativeText(textView, charSequence);
        } else {
            setSpanText(textView, charSequence.toString());
        }
    }
}
