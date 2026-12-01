package com.ahe.android.hybridengine.widget.richtext;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import g6.g;
import p4.j;
import p4.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@WidgetNode(id = AHETextSpanWidgetNode.AHETEXTSPAN_TEXTSPAN)
public class AHETextSpanWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHETEXTSPAN_TEXTSPAN = -2672364301597372865L;
    public static final long DXTEXTSPAN_BORDERWIDTHBOTTOM = -7546047556260837628L;
    public static final long DXTEXTSPAN_BORDERWIDTHLEFT = 1317227382400967960L;
    public static final long DXTEXTSPAN_BORDERWIDTHRIGHT = 9159148641061676940L;
    public static final long DXTEXTSPAN_BORDERWIDTHTOP = 3321771109451140287L;
    public static final long DXTEXTSPAN_ENABLETEXTSIZESTRATEGY = 4822617398935994384L;
    public static final long DXTEXTSPAN_FONT = 34149272427L;
    public static final long DXTEXTSPAN_ISBOLD = 9423384817756195L;
    public static final long DXTEXTSPAN_ISITALIC = 3527554185889034042L;
    public static final long DXTEXTSPAN_ISTRUNCATED = -1735247218921453423L;
    public static final long DXTEXTSPAN_LINK = 35873943762L;
    public static final long DXTEXTSPAN_ONLINK = 9859228430928305L;
    public static final long DXTEXTSPAN_ONPRESS = 5176476879387311985L;
    public static final long DXTEXTSPAN_PRESS = 19050239308914L;
    public static final long DXTEXTSPAN_SHADOWCOLOR = -7272671779511765872L;
    public static final long DXTEXTSPAN_SHADOWOFFSET = -946588628814454279L;
    public static final long DXTEXTSPAN_SHADOWRADIUS = -946376925464026374L;
    public static final long DXTEXTSPAN_STRIKETHROUGHCOLOR = -5920401438808043356L;
    public static final long DXTEXTSPAN_STRIKETHROUGHSTYLE = -5902081368050436426L;
    public static final int DXTEXTSPAN_STRIKETHROUGHSTYLE_DOUBLE = 3;
    public static final int DXTEXTSPAN_STRIKETHROUGHSTYLE_NONE = 0;
    public static final int DXTEXTSPAN_STRIKETHROUGHSTYLE_SINGLE = 1;
    public static final int DXTEXTSPAN_STRIKETHROUGHSTYLE_THICK = 2;
    public static final long DXTEXTSPAN_TEXT = 38178040921L;
    public static final long DXTEXTSPAN_TEXTCOLOR = 5737767606580872653L;
    public static final long DXTEXTSPAN_TEXTSIZE = 6751005219504497256L;
    public static final long DXTEXTSPAN_UNDERLINECOLOR = 2436253123551448787L;
    public static final long DXTEXTSPAN_UNDERLINESTYLE = 2437398193491227877L;
    public static final int DXTEXTSPAN_UNDERLINESTYLE_DOUBLE = 3;
    public static final int DXTEXTSPAN_UNDERLINESTYLE_NONE = 0;
    public static final int DXTEXTSPAN_UNDERLINESTYLE_SINGLE = 1;
    public static final int DXTEXTSPAN_UNDERLINESTYLE_THICK = 2;
    private boolean enableTextSizeStrategy = true;
    private String font;
    private boolean hasDeepCloneTextSpanStyle;
    private boolean isBold;
    private boolean isItalic;
    private boolean isTruncated;
    private String link;
    private g mTextNode;
    private String text;
    private Integer textColor;
    private int textSize;
    e textSpanStyle;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1050125443") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1050125443", new Object[]{this, obj}) : new AHETextSpanWidgetNode();
        }
    }

    public class a implements g6.b.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f6082a;

        public a(long j10) {
            this.f6082a = j10;
        }

        public final void a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1905555553")) {
                iSurgeon.surgeon$dispatch("-1905555553", new Object[]{this, str});
                return;
            }
            j jVar = new j(this.f6082a);
            jVar.f(str);
            AHETextSpanWidgetNode.this.postEvent(jVar);
        }
    }

    public class b implements g6.b.InterfaceC0124b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f6084a;

        public b(long j10) {
            this.f6084a = j10;
        }

        public final boolean a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "794415622")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("794415622", new Object[]{this, str})).booleanValue();
            }
            k kVar = new k(this.f6084a);
            kVar.f(str);
            AHETextSpanWidgetNode.this.postEvent(kVar);
            return true;
        }
    }

    public class c implements g6.b.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-598150531")) {
                iSurgeon.surgeon$dispatch("-598150531", new Object[]{this});
            } else {
                AHETextSpanWidgetNode.this.postEvent(new p4.c(18903999933159L));
            }
        }
    }

    public class d implements g6.b.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1680571174")) {
                iSurgeon.surgeon$dispatch("-1680571174", new Object[]{this});
            } else {
                AHETextSpanWidgetNode.this.postEvent(new p4.c(-6544685697300501093L));
            }
        }
    }

    public class e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6088a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6094g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public JSONArray f6095h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public double f6096i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f6097j;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6089b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6090c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f6091d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f6092e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f6093f = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f6098k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f6099l = "none";

        public e() {
        }

        public final e a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-340053974")) {
                return (e) iSurgeon.surgeon$dispatch("-340053974", new Object[]{this});
            }
            e eVar = AHETextSpanWidgetNode.this.new e();
            eVar.f6088a = this.f6088a;
            eVar.f6089b = this.f6089b;
            eVar.f6090c = this.f6090c;
            eVar.f6091d = this.f6091d;
            eVar.f6092e = this.f6092e;
            eVar.f6093f = this.f6093f;
            eVar.f6094g = this.f6094g;
            eVar.f6095h = this.f6095h;
            eVar.f6096i = this.f6096i;
            eVar.f6097j = this.f6097j;
            eVar.f6098k = this.f6098k;
            eVar.f6099l = this.f6099l;
            return eVar;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-928379674") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-928379674", new Object[]{this, obj}) : new AHETextSpanWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        Integer num;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-178524772")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-178524772", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (!(aHEWidgetNode instanceof AHETextSpanWidgetNode)) {
            return true;
        }
        AHETextSpanWidgetNode aHETextSpanWidgetNode = (AHETextSpanWidgetNode) aHEWidgetNode;
        if (!isSameText(aHETextSpanWidgetNode.text, this.text) || aHETextSpanWidgetNode.isBold != this.isBold || aHETextSpanWidgetNode.isItalic != this.isItalic || aHETextSpanWidgetNode.textSize != this.textSize) {
            return true;
        }
        Integer num2 = this.textColor;
        if (num2 == null && aHETextSpanWidgetNode.textColor == null) {
            return false;
        }
        return num2 == null || (num = aHETextSpanWidgetNode.textColor) == null || !num2.equals(num);
    }

    public g generateRichTextNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "994688351")) {
            return (g) iSurgeon.surgeon$dispatch("994688351", new Object[]{this});
        }
        if (TextUtils.isEmpty(this.text)) {
            return null;
        }
        int borderWidthLeft = getBorderWidthLeft();
        int borderWidthTop = getBorderWidthTop();
        int borderWidthRight = getBorderWidthRight();
        int borderWidthBottom = getBorderWidthBottom();
        String str = this.text;
        getEngine();
        g.e eVar = new g.e();
        eVar.f13513a = str;
        eVar.f13526n = 0;
        eVar.f13528p = 0;
        g.e eVarC = eVar.x(this.textSize).b(getBackGroundColor()).c(getBorderColor());
        if (borderWidthLeft != 0) {
            borderWidthLeft = getBorderWidth();
        }
        if (borderWidthTop != 0) {
            borderWidthTop = getBorderWidth();
        }
        if (borderWidthRight != 0) {
            borderWidthRight = getBorderWidth();
        }
        if (borderWidthBottom != 0) {
            borderWidthBottom = getBorderWidth();
        }
        g.e eVarL = eVarC.e(new int[]{borderWidthLeft, borderWidthTop, borderWidthRight, borderWidthBottom}).d(getBorderType()).g(getCornerRadius()).f(new int[]{getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom()}).i(this.isBold).j(this.isItalic).k(this.link).p(getPress()).t((float) getShadowRadius()).q(getShadowColor()).y(getUnderlineColor()).z(getUnderlineStyle()).u(getStrikethroughColor()).v(getStrikethroughStyle()).m(getPaddingLeft()).n(getPaddingRight()).o(getPaddingTop()).l(getPaddingBottom());
        Integer num = this.textColor;
        if (num != null) {
            eVarL.w(num.intValue());
        }
        JSONArray shadowOffset = getShadowOffset();
        if (shadowOffset != null) {
            if (shadowOffset.size() >= 1) {
                eVarL.r(shadowOffset.getFloat(0).floatValue());
            }
            if (shadowOffset.size() >= 2) {
                eVarL.s(shadowOffset.getFloat(1).floatValue());
            }
        }
        if (getAHERuntimeContext() != null && getAHERuntimeContext().q() != null) {
            eVarL.h(getAHERuntimeContext().q().getAssets(), this.font);
        }
        g gVarA = eVarL.a();
        this.mTextNode = gVarA;
        return gVarA;
    }

    public int getBorderWidthBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-428984228")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-428984228", new Object[]{this})).intValue();
        }
        e eVar = this.textSpanStyle;
        if (eVar == null) {
            return -1;
        }
        return eVar.f6090c;
    }

    public int getBorderWidthLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518323904")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1518323904", new Object[]{this})).intValue();
        }
        e eVar = this.textSpanStyle;
        if (eVar == null) {
            return -1;
        }
        return eVar.f6091d;
    }

    public int getBorderWidthRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "965184749")) {
            return ((Integer) iSurgeon.surgeon$dispatch("965184749", new Object[]{this})).intValue();
        }
        e eVar = this.textSpanStyle;
        if (eVar == null) {
            return -1;
        }
        return eVar.f6092e;
    }

    public int getBorderWidthTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1257302868")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1257302868", new Object[]{this})).intValue();
        }
        e eVar = this.textSpanStyle;
        if (eVar == null) {
            return -1;
        }
        return eVar.f6093f;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-840497214")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-840497214", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == -5902081368050436426L || j10 == 2437398193491227877L) {
            return 0;
        }
        if (j10 == 5737767606580872653L) {
            return -16777216;
        }
        if (j10 == 4822617398935994384L) {
            return 1;
        }
        if (j10 == DXTEXTSPAN_BORDERWIDTHBOTTOM || j10 == DXTEXTSPAN_BORDERWIDTHLEFT || j10 == DXTEXTSPAN_BORDERWIDTHRIGHT || j10 == DXTEXTSPAN_BORDERWIDTHTOP) {
            return -1;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public String getDefaultValueForStringAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-447211121")) {
            return (String) iSurgeon.surgeon$dispatch("-447211121", new Object[]{this, Long.valueOf(j10)});
        }
        return j10 == 19050239308914L ? "none" : super.getDefaultValueForStringAttr(j10);
    }

    public String getFont() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1421925645") ? (String) iSurgeon.surgeon$dispatch("-1421925645", new Object[]{this}) : this.font;
    }

    public String getLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1690190622") ? (String) iSurgeon.surgeon$dispatch("1690190622", new Object[]{this}) : this.link;
    }

    public String getPress() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-826605739")) {
            return (String) iSurgeon.surgeon$dispatch("-826605739", new Object[]{this});
        }
        e eVar = this.textSpanStyle;
        return eVar == null ? "none" : eVar.f6099l;
    }

    public int getShadowColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1935112190")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1935112190", new Object[]{this})).intValue();
        }
        e eVar = this.textSpanStyle;
        if (eVar == null) {
            return 0;
        }
        return eVar.f6094g;
    }

    public JSONArray getShadowOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795437355")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("-795437355", new Object[]{this});
        }
        e eVar = this.textSpanStyle;
        if (eVar == null) {
            return null;
        }
        return eVar.f6095h;
    }

    public double getShadowRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1210514904")) {
            return ((Double) iSurgeon.surgeon$dispatch("1210514904", new Object[]{this})).doubleValue();
        }
        e eVar = this.textSpanStyle;
        if (eVar == null) {
            return 0.0d;
        }
        return eVar.f6096i;
    }

    public int getStrikethroughColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1683492513")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1683492513", new Object[]{this})).intValue();
        }
        e eVar = this.textSpanStyle;
        if (eVar == null) {
            return 0;
        }
        return eVar.f6097j;
    }

    public int getStrikethroughStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "943241297")) {
            return ((Integer) iSurgeon.surgeon$dispatch("943241297", new Object[]{this})).intValue();
        }
        e eVar = this.textSpanStyle;
        if (eVar == null) {
            return 0;
        }
        return eVar.f6098k;
    }

    public String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-828489519") ? (String) iSurgeon.surgeon$dispatch("-828489519", new Object[]{this}) : this.text;
    }

    public Integer getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "862876287") ? (Integer) iSurgeon.surgeon$dispatch("862876287", new Object[]{this}) : this.textColor;
    }

    public int getTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "436905697") ? ((Integer) iSurgeon.surgeon$dispatch("436905697", new Object[]{this})).intValue() : this.textSize;
    }

    public int getUnderlineColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-683316264")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-683316264", new Object[]{this})).intValue();
        }
        e eVar = this.textSpanStyle;
        if (eVar == null) {
            return 0;
        }
        return eVar.f6088a;
    }

    public int getUnderlineStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943417546")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1943417546", new Object[]{this})).intValue();
        }
        e eVar = this.textSpanStyle;
        if (eVar == null) {
            return 0;
        }
        return eVar.f6089b;
    }

    public boolean isBold() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1051070957") ? ((Boolean) iSurgeon.surgeon$dispatch("1051070957", new Object[]{this})).booleanValue() : this.isBold;
    }

    public boolean isEnableTextSizeStrategy() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "235215822") ? ((Boolean) iSurgeon.surgeon$dispatch("235215822", new Object[]{this})).booleanValue() : this.enableTextSizeStrategy;
    }

    public boolean isItalic() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "236850210") ? ((Boolean) iSurgeon.surgeon$dispatch("236850210", new Object[]{this})).booleanValue() : this.isItalic;
    }

    public boolean isTruncated() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-273430654") ? ((Boolean) iSurgeon.surgeon$dispatch("-273430654", new Object[]{this})).booleanValue() : this.isTruncated;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940894010")) {
            iSurgeon.surgeon$dispatch("-940894010", new Object[]{this, context, view, Long.valueOf(j10)});
            return;
        }
        g gVar = this.mTextNode;
        if (gVar == null) {
            if (m4.a.w(this)) {
                return;
            }
            super.onBindEvent(context, view, j10);
            return;
        }
        if (j10 == 9859228430928305L) {
            gVar.f(new a(j10));
            return;
        }
        if (j10 == 5176476879387311985L) {
            gVar.g(new b(j10));
            return;
        }
        if (j10 == 18903999933159L) {
            gVar.i(new c());
        } else if (j10 == -6544685697300501093L) {
            gVar.h(new d());
        } else {
            if (m4.a.w(this)) {
                return;
            }
            super.onBindEvent(context, view, j10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322476814")) {
            iSurgeon.surgeon$dispatch("-322476814", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHETextSpanWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHETextSpanWidgetNode aHETextSpanWidgetNode = (AHETextSpanWidgetNode) aHEWidgetNode;
        this.textSpanStyle = aHETextSpanWidgetNode.textSpanStyle;
        this.font = aHETextSpanWidgetNode.font;
        this.isBold = aHETextSpanWidgetNode.isBold;
        this.isItalic = aHETextSpanWidgetNode.isItalic;
        this.isTruncated = aHETextSpanWidgetNode.isTruncated;
        this.link = aHETextSpanWidgetNode.link;
        this.text = aHETextSpanWidgetNode.text;
        this.textColor = aHETextSpanWidgetNode.textColor;
        this.textSize = aHETextSpanWidgetNode.textSize;
        this.mTextNode = aHETextSpanWidgetNode.mTextNode;
        this.enableTextSizeStrategy = aHETextSpanWidgetNode.enableTextSizeStrategy;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354724146")) {
            return (View) iSurgeon.surgeon$dispatch("1354724146", new Object[]{this, context});
        }
        if (m4.a.w(this)) {
            return null;
        }
        return super.onCreateView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1352080819")) {
            iSurgeon.surgeon$dispatch("1352080819", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            super.onMeasure(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetDoubleAttribute(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1167903114")) {
            iSurgeon.surgeon$dispatch("1167903114", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
        } else if (j10 == -946376925464026374L) {
            setShadowRadius(d10);
        } else {
            super.onSetDoubleAttribute(j10, d10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-584543967")) {
            iSurgeon.surgeon$dispatch("-584543967", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == 9423384817756195L) {
            this.isBold = i10 != 0;
            return;
        }
        if (j10 == 3527554185889034042L) {
            this.isItalic = i10 != 0;
            return;
        }
        if (j10 == -1735247218921453423L) {
            this.isTruncated = i10 != 0;
            return;
        }
        if (j10 == -7272671779511765872L) {
            setShadowColor(i10);
            return;
        }
        if (j10 == -5920401438808043356L) {
            setStrikethroughColor(i10);
            return;
        }
        if (j10 == -5902081368050436426L) {
            setStrikethroughStyle(i10);
            return;
        }
        if (j10 == 5737767606580872653L) {
            this.textColor = Integer.valueOf(i10);
            return;
        }
        if (j10 == 6751005219504497256L) {
            this.textSize = i10;
            return;
        }
        if (j10 == 2436253123551448787L) {
            setUnderlineColor(i10);
            return;
        }
        if (j10 == 2437398193491227877L) {
            setUnderlineStyle(i10);
            return;
        }
        if (j10 == 4822617398935994384L) {
            this.enableTextSizeStrategy = i10 != 0;
            return;
        }
        if (j10 == DXTEXTSPAN_BORDERWIDTHBOTTOM) {
            setBorderWidthBottom(i10);
            return;
        }
        if (j10 == DXTEXTSPAN_BORDERWIDTHLEFT) {
            setBorderWidthLeft(i10);
            return;
        }
        if (j10 == DXTEXTSPAN_BORDERWIDTHRIGHT) {
            setBorderWidthRight(i10);
        } else if (j10 == DXTEXTSPAN_BORDERWIDTHTOP) {
            setBorderWidthTop(i10);
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-97750737")) {
            iSurgeon.surgeon$dispatch("-97750737", new Object[]{this, Long.valueOf(j10), jSONArray});
        } else if (j10 == -946588628814454279L) {
            setShadowOffset(jSONArray);
        } else {
            super.onSetListAttribute(j10, jSONArray);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-919824962")) {
            iSurgeon.surgeon$dispatch("-919824962", new Object[]{this, Long.valueOf(j10), str});
            return;
        }
        if (j10 == 34149272427L) {
            this.font = str;
            return;
        }
        if (j10 == 35873943762L) {
            this.link = str;
            return;
        }
        if (j10 == 19050239308914L) {
            setPress(str);
        } else if (j10 == DXTEXTSPAN_TEXT) {
            this.text = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    public void setBold(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "79915881")) {
            iSurgeon.surgeon$dispatch("79915881", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isBold = z10;
        }
    }

    public void setBorderWidthBottom(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1217660370")) {
            iSurgeon.surgeon$dispatch("-1217660370", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setSpanStyleBeforeCheck();
            this.textSpanStyle.f6090c = i10;
        }
    }

    public void setBorderWidthLeft(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1136558922")) {
            iSurgeon.surgeon$dispatch("1136558922", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setSpanStyleBeforeCheck();
            this.textSpanStyle.f6091d = i10;
        }
    }

    public void setBorderWidthRight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1908257877")) {
            iSurgeon.surgeon$dispatch("1908257877", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setSpanStyleBeforeCheck();
            this.textSpanStyle.f6092e = i10;
        }
    }

    public void setBorderWidthTop(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437043250")) {
            iSurgeon.surgeon$dispatch("-1437043250", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setSpanStyleBeforeCheck();
            this.textSpanStyle.f6093f = i10;
        }
    }

    public void setEnableTextSizeStrategy(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1613513256")) {
            iSurgeon.surgeon$dispatch("1613513256", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.enableTextSizeStrategy = z10;
        }
    }

    public void setFont(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422778805")) {
            iSurgeon.surgeon$dispatch("-1422778805", new Object[]{this, str});
        } else {
            this.font = str;
        }
    }

    public void setItalic(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350017620")) {
            iSurgeon.surgeon$dispatch("350017620", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isItalic = z10;
        }
    }

    public void setLink(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "563544960")) {
            iSurgeon.surgeon$dispatch("563544960", new Object[]{this, str});
        } else {
            this.link = str;
        }
    }

    public void setPress(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1658573887")) {
            iSurgeon.surgeon$dispatch("-1658573887", new Object[]{this, str});
        } else {
            setSpanStyleBeforeCheck();
            this.textSpanStyle.f6099l = str;
        }
    }

    public void setShadowColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "778999244")) {
            iSurgeon.surgeon$dispatch("778999244", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setSpanStyleBeforeCheck();
            this.textSpanStyle.f6094g = i10;
        }
    }

    public void setShadowOffset(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1677084443")) {
            iSurgeon.surgeon$dispatch("-1677084443", new Object[]{this, jSONArray});
        } else {
            setSpanStyleBeforeCheck();
            this.textSpanStyle.f6095h = jSONArray;
        }
    }

    public void setShadowRadius(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1622520992")) {
            iSurgeon.surgeon$dispatch("1622520992", new Object[]{this, Double.valueOf(d10)});
        } else {
            setSpanStyleBeforeCheck();
            this.textSpanStyle.f6096i = d10;
        }
    }

    public void setSpanStyleBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "412510830")) {
            iSurgeon.surgeon$dispatch("412510830", new Object[]{this});
            return;
        }
        e eVar = this.textSpanStyle;
        if (eVar == null) {
            this.textSpanStyle = new e();
            this.hasDeepCloneTextSpanStyle = true;
        } else {
            if (this.hasDeepCloneTextSpanStyle) {
                return;
            }
            this.textSpanStyle = eVar.a();
            this.hasDeepCloneTextSpanStyle = true;
        }
    }

    public void setStrikethroughColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "194661155")) {
            iSurgeon.surgeon$dispatch("194661155", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setSpanStyleBeforeCheck();
            this.textSpanStyle.f6097j = i10;
        }
    }

    public void setStrikethroughStyle(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "19030641")) {
            iSurgeon.surgeon$dispatch("19030641", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setSpanStyleBeforeCheck();
            this.textSpanStyle.f6098k = i10;
        }
    }

    public void setText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206128083")) {
            iSurgeon.surgeon$dispatch("-206128083", new Object[]{this, str});
        } else {
            this.text = str;
        }
    }

    public void setTextColor(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-834247789")) {
            iSurgeon.surgeon$dispatch("-834247789", new Object[]{this, num});
        } else {
            this.textColor = num;
        }
    }

    public void setTextSize(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1569957089")) {
            iSurgeon.surgeon$dispatch("1569957089", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.textSize = i10;
        }
    }

    public void setTruncated(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "194443384")) {
            iSurgeon.surgeon$dispatch("194443384", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isTruncated = z10;
        }
    }

    public void setUnderlineColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1466694198")) {
            iSurgeon.surgeon$dispatch("-1466694198", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setSpanStyleBeforeCheck();
            this.textSpanStyle.f6088a = i10;
        }
    }

    public void setUnderlineStyle(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1642324712")) {
            iSurgeon.surgeon$dispatch("-1642324712", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setSpanStyleBeforeCheck();
            this.textSpanStyle.f6089b = i10;
        }
    }
}
