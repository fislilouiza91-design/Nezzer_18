package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.EditText;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHETextInputViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAETextInputViewWidgetNode extends AHETextInputViewWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAETEXTINPUTVIEW_FONTFAMILY = -1608910353835416797L;
    public static final long AHE_AETEXTINPUTVIEW = 6438291266845925L;
    private String fontFamily = InitSecurityBridge.BLANK_STRING;

    @WidgetNode(id = AHEAETextInputViewWidgetNode.AHE_AETEXTINPUTVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1835405264") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1835405264", new Object[]{this, obj}) : new AHEAETextInputViewWidgetNode();
        }
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1873997244")) {
            return (String) iSurgeon.surgeon$dispatch("1873997244", new Object[]{this, Long.valueOf(j)});
        }
        return j == -1608910353835416797L ? InitSecurityBridge.BLANK_STRING : super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.getDefaultValueForStringAttr(j);
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-475954715")) {
            iSurgeon.surgeon$dispatch("-475954715", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
        } else {
            if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAETextInputViewWidgetNode)) {
                return;
            }
            super.onClone(aHEWidgetNode, z);
            this.fontFamily = ((AHEAETextInputViewWidgetNode) aHEWidgetNode).fontFamily;
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1753377329")) {
            iSurgeon.surgeon$dispatch("1753377329", new Object[]{this, Long.valueOf(j), str});
        } else if (j == -1608910353835416797L) {
            this.fontFamily = str;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHETextInputWidgetNode*/.onSetStringAttribute(j, str);
        }
    }

    public void setNativeTextGravity(EditText editText, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949944609")) {
            iSurgeon.surgeon$dispatch("949944609", new Object[]{this, editText, Integer.valueOf(i)});
            return;
        }
        super/*com.ahe.android.hybridengine.widget.AHETextInputWidgetNode*/.setNativeTextGravity(editText, i);
        Context context = editText.getContext();
        v7.a.c.getClass();
        Typeface typefaceD = v7.a.a.d(context, 0, "regular");
        if (typefaceD != null) {
            editText.setTypeface(typefaceD);
        }
    }
}
