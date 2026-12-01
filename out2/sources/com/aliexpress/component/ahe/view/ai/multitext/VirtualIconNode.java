package com.aliexpress.component.ahe.view.ai.multitext;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bc0.l;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class VirtualIconNode extends AHEWidgetNode implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_AI_ICON_NODE_COLOR = 17177074245540L;
    public static final long AHE_AI_ICON_NODE_NAME = 36442092789L;
    public static final long AHE_AI_ICON_NODE_SIZE = 37893972655L;
    public static final long AHE_VIRTUAL_ICON_NODE = 5930970232474075515L;
    public String content;
    private int iconSize;
    private c mCachedSpans;
    private String name;
    int verticalAlign;
    private int iconColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
    private final d<VirtualIconNode> mSpanCreator = new e();

    @WidgetNode(id = VirtualIconNode.AHE_VIRTUAL_ICON_NODE)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1551219806") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1551219806", new Object[]{this, obj}) : new VirtualIconNode();
        }
    }

    public class a implements f6.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public void onClick(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-654863081")) {
                iSurgeon.surgeon$dispatch("-654863081", new Object[]{this, view});
            } else {
                VirtualIconNode.this.postEvent(new p4.c(18903999933159L));
            }
        }
    }

    public class b implements f6.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final boolean onLongClick(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1628288930")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1628288930", new Object[]{this, view})).booleanValue();
            }
            VirtualIconNode.this.postEvent(new p4.c(-6544685697300501093L));
            return true;
        }
    }

    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "857008651") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("857008651", new Object[]{this, obj}) : new VirtualIconNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1244606147")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1244606147", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        return j == 17177074245540L ? AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR : super.getDefaultValueForIntAttr(j);
    }

    public int getIconColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1999409490") ? ((Integer) iSurgeon.surgeon$dispatch("1999409490", new Object[]{this})).intValue() : this.iconColor;
    }

    public int getIconHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1741937068")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1741937068", new Object[]{this})).intValue();
        }
        int height = super.getHeight();
        return height == 0 ? this.iconSize : height;
    }

    public int getIconSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1966149126") ? ((Integer) iSurgeon.surgeon$dispatch("-1966149126", new Object[]{this})).intValue() : this.iconSize;
    }

    public String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1639118998") ? (String) iSurgeon.surgeon$dispatch("-1639118998", new Object[]{this}) : this.name;
    }

    @Override // com.aliexpress.component.ahe.view.ai.multitext.g
    public String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869412108")) {
            return (String) iSurgeon.surgeon$dispatch("869412108", new Object[]{this});
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.content);
        String str = InitSecurityBridge.BLANK_STRING;
        if (zIsEmpty) {
            return InitSecurityBridge.BLANK_STRING;
        }
        int marginLeft = getMarginLeft();
        int marginRight = getMarginRight();
        StringBuilder sb = new StringBuilder();
        sb.append(marginLeft > 0 ? " " : InitSecurityBridge.BLANK_STRING);
        sb.append(this.content);
        if (marginRight > 0) {
            str = " ";
        }
        sb.append(str);
        return sb.toString();
    }

    public int getVerticalAlign() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-308747667") ? ((Integer) iSurgeon.surgeon$dispatch("-308747667", new Object[]{this})).intValue() : this.verticalAlign;
    }

    public boolean isVirtualWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-245872012")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-245872012", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094573311")) {
            iSurgeon.surgeon$dispatch("-2094573311", new Object[]{this, context, view, Long.valueOf(j)});
            return;
        }
        if (j == 18903999933159L) {
            if (this.mCachedSpans == null) {
                this.mCachedSpans = this.mSpanCreator.a(this);
            }
            if (this.mCachedSpans.a() == null) {
                return;
            }
            this.mCachedSpans.a().b(new a());
            return;
        }
        if (j == -6544685697300501093L) {
            if (this.mCachedSpans == null) {
                this.mCachedSpans = this.mSpanCreator.a(this);
            }
            if (this.mCachedSpans.b() == null) {
                return;
            }
            this.mCachedSpans.b().c(new b());
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1254230313")) {
            iSurgeon.surgeon$dispatch("-1254230313", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        super.onClone(aHEWidgetNode, z);
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof VirtualIconNode)) {
            return;
        }
        VirtualIconNode virtualIconNode = (VirtualIconNode) aHEWidgetNode;
        this.iconSize = virtualIconNode.iconSize;
        this.name = virtualIconNode.name;
        this.iconColor = virtualIconNode.iconColor;
        this.verticalAlign = virtualIconNode.verticalAlign;
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1341828102")) {
            iSurgeon.surgeon$dispatch("1341828102", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == 17177074245540L) {
            this.iconColor = i;
            return;
        }
        if (j == 37893972655L) {
            this.iconSize = i;
        } else if (j == 7022890534141113682L) {
            this.verticalAlign = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1824607267")) {
            iSurgeon.surgeon$dispatch("1824607267", new Object[]{this, Long.valueOf(j), str});
        } else if (j == 36442092789L) {
            this.name = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    public void setAppendTransY(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1929220793")) {
            iSurgeon.surgeon$dispatch("1929220793", new Object[]{this, Integer.valueOf(i)});
        } else {
            setAppendTransY(i, false);
        }
    }

    @Override // com.aliexpress.component.ahe.view.ai.multitext.g
    public Spanned toSpanned() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-162569003")) {
            return (Spanned) iSurgeon.surgeon$dispatch("-162569003", new Object[]{this});
        }
        if (this.mCachedSpans == null) {
            this.mCachedSpans = this.mSpanCreator.a(this);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        String strConcat = this.name;
        if (!TextUtils.isEmpty(strConcat)) {
            if (!strConcat.startsWith("icon_")) {
                strConcat = "icon_".concat(strConcat);
            }
            String strA = l.a(AHEngine.p(), strConcat);
            this.content = strA;
            if (!TextUtils.isEmpty(strA)) {
                int marginLeft = getMarginLeft();
                if (marginLeft > 0) {
                    spannableStringBuilder.append((CharSequence) " ");
                    spannableStringBuilder.setSpan(new h6.e(marginLeft), 0, 1, 33);
                }
                spannableStringBuilder.append((CharSequence) this.content);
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
            }
        }
        return spannableStringBuilder;
    }

    public void setAppendTransY(int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-323651781")) {
            iSurgeon.surgeon$dispatch("-323651781", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        if (this.mCachedSpans == null) {
            this.mCachedSpans = this.mSpanCreator.a(this);
        }
        if (this.mCachedSpans.c() == null) {
            return;
        }
        for (Object obj : this.mCachedSpans.c()) {
            if (obj instanceof com.aliexpress.component.ahe.view.ai.multitext.a) {
                com.aliexpress.component.ahe.view.ai.multitext.a aVar = (com.aliexpress.component.ahe.view.ai.multitext.a) obj;
                if (z) {
                    i += aVar.a();
                }
                aVar.b(i);
            }
        }
    }
}
