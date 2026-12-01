package com.aliexpress.component.ahe.view.ai.multitext;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.AHEAEPopCountdownViewWidgetNode;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class VirtualTextNode extends AHEWidgetNode implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_VIRTUAL_TEXT_NODE = 5930970615339847575L;
    public static int DEFAULT_TEXT_SIZE;
    int fontSize;
    private int lineHeight;
    private c mCachedSpans;
    private final d<VirtualTextNode> mSpanCreator;
    int textDecorationLine;
    int textStyle;
    int verticalAlign;
    String fontFamily = "regular";
    CharSequence text = InitSecurityBridge.BLANK_STRING;
    int color = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;

    @WidgetNode(id = VirtualTextNode.AHE_VIRTUAL_TEXT_NODE)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-109218986") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-109218986", new Object[]{this, obj}) : new VirtualTextNode();
        }
    }

    public class a implements f6.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public void onClick(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-351425309")) {
                iSurgeon.surgeon$dispatch("-351425309", new Object[]{this, view});
            } else {
                VirtualTextNode.this.postEvent(new p4.c(18903999933159L));
            }
        }
    }

    public class b implements f6.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final boolean onLongClick(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "90151466")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("90151466", new Object[]{this, view})).booleanValue();
            }
            VirtualTextNode.this.postEvent(new p4.c(-6544685697300501093L));
            return true;
        }
    }

    public VirtualTextNode() {
        if (DEFAULT_TEXT_SIZE == 0 && AHEngine.p() != null) {
            DEFAULT_TEXT_SIZE = o6.d.c(AHEngine.p(), 12.0f);
        }
        this.fontSize = DEFAULT_TEXT_SIZE;
        this.textStyle = 0;
        this.mSpanCreator = new i();
    }

    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "364711359") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("364711359", new Object[]{this, obj}) : new VirtualTextNode();
    }

    public int getColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2025380229") ? ((Integer) iSurgeon.surgeon$dispatch("2025380229", new Object[]{this})).intValue() : this.color;
    }

    public int getDecorationLine() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1837084732") ? ((Integer) iSurgeon.surgeon$dispatch("-1837084732", new Object[]{this})).intValue() : this.textDecorationLine;
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2048758775")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2048758775", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == 17177074245540L) {
            return AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        }
        if (j == AHEAEPopCountdownViewWidgetNode.DXAEPOPCOUNTDOWNVIEW_FONTSIZE) {
            return DEFAULT_TEXT_SIZE;
        }
        if (j == 4685059187929305417L) {
            return Integer.MAX_VALUE;
        }
        if (j == -7001976782623288795L || j == -1589356413427545047L || j == -435593654112940591L || j == 6086495633913771275L) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270898262")) {
            return (String) iSurgeon.surgeon$dispatch("270898262", new Object[]{this, Long.valueOf(j)});
        }
        return j == -1608910353835416797L ? "regular" : super.getDefaultValueForStringAttr(j);
    }

    public String getFontFamily() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1272190146") ? (String) iSurgeon.surgeon$dispatch("-1272190146", new Object[]{this}) : this.fontFamily;
    }

    public int getFontSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1991087080") ? ((Integer) iSurgeon.surgeon$dispatch("-1991087080", new Object[]{this})).intValue() : this.fontSize;
    }

    public int getLineHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "475281133") ? ((Integer) iSurgeon.surgeon$dispatch("475281133", new Object[]{this})).intValue() : this.lineHeight;
    }

    @Override // com.aliexpress.component.ahe.view.ai.multitext.g
    public String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14944984")) {
            return (String) iSurgeon.surgeon$dispatch("14944984", new Object[]{this});
        }
        int marginLeft = getMarginLeft();
        int marginRight = getMarginRight();
        StringBuilder sb = new StringBuilder();
        String str = InitSecurityBridge.BLANK_STRING;
        sb.append(marginLeft > 0 ? " " : InitSecurityBridge.BLANK_STRING);
        sb.append((Object) this.text);
        if (marginRight > 0) {
            str = " ";
        }
        sb.append(str);
        return sb.toString();
    }

    public int getTextStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "189766852") ? ((Integer) iSurgeon.surgeon$dispatch("189766852", new Object[]{this})).intValue() : this.textStyle;
    }

    public int getVerticalAlign() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1533326279") ? ((Integer) iSurgeon.surgeon$dispatch("-1533326279", new Object[]{this})).intValue() : this.verticalAlign;
    }

    public boolean isVirtualWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-215089880")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-215089880", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366230733")) {
            iSurgeon.surgeon$dispatch("1366230733", new Object[]{this, context, view, Long.valueOf(j)});
            return;
        }
        if (j == 18903999933159L) {
            if (this.mCachedSpans == null) {
                this.mSpanCreator.a(this);
            }
            if (this.mCachedSpans.a() == null) {
                return;
            }
            this.mCachedSpans.a().b(new a());
            return;
        }
        if (j == -6544685697300501093L) {
            if (this.mCachedSpans == null) {
                this.mSpanCreator.a(this);
            }
            if (this.mCachedSpans.b() == null) {
                return;
            }
            this.mCachedSpans.b().c(new b());
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1130895989")) {
            iSurgeon.surgeon$dispatch("-1130895989", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        super.onClone(aHEWidgetNode, z);
        if (aHEWidgetNode instanceof VirtualTextNode) {
            VirtualTextNode virtualTextNode = (VirtualTextNode) aHEWidgetNode;
            this.text = virtualTextNode.text;
            this.color = virtualTextNode.color;
            this.fontSize = virtualTextNode.fontSize;
            this.textStyle = virtualTextNode.textStyle;
            this.fontFamily = virtualTextNode.fontFamily;
            this.lineHeight = virtualTextNode.lineHeight;
            this.verticalAlign = virtualTextNode.verticalAlign;
            this.textDecorationLine = virtualTextNode.textDecorationLine;
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-510515125")) {
            return (View) iSurgeon.surgeon$dispatch("-510515125", new Object[]{this, context});
        }
        return null;
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372610234")) {
            iSurgeon.surgeon$dispatch("1372610234", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == 17177074245540L) {
            this.color = i;
            return;
        }
        if (j == AHEAEPopCountdownViewWidgetNode.DXAEPOPCOUNTDOWNVIEW_FONTSIZE) {
            this.fontSize = i;
            return;
        }
        if (-1589356413427545047L == j) {
            int i2 = this.textStyle;
            this.textStyle = i > 0 ? i2 | 1 : i2 & (-2);
            return;
        }
        if (j == -435593654112940591L) {
            if (i == 1) {
                this.textStyle |= 2;
                return;
            } else {
                this.textStyle &= -3;
                return;
            }
        }
        if (j == 6086495633913771275L) {
            this.lineHeight = i;
            return;
        }
        if (j == 7022890534141113682L) {
            this.verticalAlign = i;
        } else if (5714370984117152103L == j) {
            this.textDecorationLine = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1750506711")) {
            iSurgeon.surgeon$dispatch("1750506711", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 38178040921L) {
            this.text = str;
        } else if (j == -1608910353835416797L) {
            this.fontFamily = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.aliexpress.component.ahe.view.ai.multitext.g
    public Spanned toSpanned() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-616646239")) {
            return (Spanned) iSurgeon.surgeon$dispatch("-616646239", new Object[]{this});
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.mCachedSpans == null) {
            this.mCachedSpans = this.mSpanCreator.a(this);
        }
        int marginLeft = getMarginLeft();
        if (marginLeft > 0) {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new h6.e(marginLeft), 0, 1, 33);
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(this.text);
        c cVar = this.mCachedSpans;
        if (cVar != null && cVar.c() != null) {
            Iterator<Object> it = this.mCachedSpans.c().iterator();
            while (it.hasNext()) {
                spannableStringBuilder.setSpan(it.next(), length, spannableStringBuilder.length(), 33);
            }
        }
        int marginRight = getMarginRight();
        if (marginRight > 0) {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new h6.e(marginRight), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }
}
