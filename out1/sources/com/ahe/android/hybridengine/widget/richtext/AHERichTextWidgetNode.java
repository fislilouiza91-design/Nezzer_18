package com.ahe.android.hybridengine.widget.richtext;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActivityChooserView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.e;
import com.ahe.android.hybridengine.view.richtext.AHENativeRichText;
import com.ahe.android.hybridengine.view.richtext.node.RichText;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import f6.f;
import g6.g;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p4.j;
import p4.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@WidgetNode(id = AHERichTextWidgetNode.AHERICHTEXT_RICHTEXT)
public class AHERichTextWidgetNode extends AHELayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHERICHTEXT_RICHTEXT = -3256835378505648333L;
    public static int DEFAULT_MAX_LINE = 1;
    public static final int DEFAULT_TEXT_COLOR = -16777216;
    public static int DEFAULT_TEXT_SIZE = 0;
    public static final long DXRICHTEXT_BASELINE = 1445754069157927243L;
    public static final int DXRICHTEXT_BASELINE_BOTTOM = 0;
    public static final int DXRICHTEXT_BASELINE_DESCENT = 3;
    public static final int DXRICHTEXT_BASELINE_MIDDLE = 1;
    public static final int DXRICHTEXT_BASELINE_TOP = 2;
    public static final long DXRICHTEXT_ENABLECUSTOMTRUNCATION = -7904255114002670305L;
    public static final long DXRICHTEXT_ENABLEELLIPSIZEENDFIX_ANDROID = -7798689015804333677L;
    public static final long DXRICHTEXT_ENABLELINEBREAKMODECHAR = -3815747705576429330L;
    public static final long DXRICHTEXT_ENABLETEXTSIZESTRATEGY = 4822617398935994384L;
    public static final long DXRICHTEXT_EXPANDED = 2355535793353806417L;
    public static final long DXRICHTEXT_EXPANDLINES = 8720999726396813958L;
    public static final long DXRICHTEXT_FIRSTLINEHEADINDENT = 4761283217210504855L;
    public static final long DXRICHTEXT_FIRSTLINEHEADINDENTAP = 2302980643468677162L;
    public static final long DXRICHTEXT_FONT = 34149272427L;
    public static final long DXRICHTEXT_FORCEORIGINAL = -6490331624039946159L;
    public static final long DXRICHTEXT_IGNOREUNTRUNCATEDTAP = 867831422994583882L;
    public static final long DXRICHTEXT_ISBOLD = 9423384817756195L;
    public static final long DXRICHTEXT_ISITALIC = 3527554185889034042L;
    public static final long DXRICHTEXT_LINEBREAKMODE = 1650157837879951391L;
    public static final int DXRICHTEXT_LINEBREAKMODE_CHAR = 4;
    public static final int DXRICHTEXT_LINEBREAKMODE_END = 3;
    public static final int DXRICHTEXT_LINEBREAKMODE_MIDDLE = 2;
    public static final int DXRICHTEXT_LINEBREAKMODE_NONE = 0;
    public static final int DXRICHTEXT_LINEBREAKMODE_START = 1;
    public static final long DXRICHTEXT_LINEHEIGHT = 6086495633913771275L;
    public static final long DXRICHTEXT_LINESPACING = -2369181291898902408L;
    public static final long DXRICHTEXT_LINK = 35873943762L;
    public static final long DXRICHTEXT_MAXHEIGHT = -2628143228636041048L;
    public static final long DXRICHTEXT_MAXLINES = 4685059187929305417L;
    public static final long DXRICHTEXT_MAXWIDTH = 4685059378591825230L;
    public static final long DXRICHTEXT_ONLINK = 9859228430928305L;
    public static final long DXRICHTEXT_ONPRESS = 5176476879387311985L;
    public static final long DXRICHTEXT_PRESS = 19050239308914L;
    public static final long DXRICHTEXT_SHADOWCOLOR = -7272671779511765872L;
    public static final long DXRICHTEXT_SHADOWOFFSET = -946588628814454279L;
    public static final long DXRICHTEXT_SHADOWRADIUS = -946376925464026374L;
    public static final long DXRICHTEXT_SHRINKLINES = 5091055928078111125L;
    public static final long DXRICHTEXT_STRIKETHROUGHCOLOR = -5920401438808043356L;
    public static final long DXRICHTEXT_STRIKETHROUGHSTYLE = -5902081368050436426L;
    public static final int DXRICHTEXT_STRIKETHROUGHSTYLE_DOUBLE = 3;
    public static final int DXRICHTEXT_STRIKETHROUGHSTYLE_NONE = 0;
    public static final int DXRICHTEXT_STRIKETHROUGHSTYLE_SINGLE = 1;
    public static final int DXRICHTEXT_STRIKETHROUGHSTYLE_THICK = 2;
    public static final long DXRICHTEXT_TEXTCOLOR = 5737767606580872653L;
    public static final long DXRICHTEXT_TEXTGRAVITY = -1564827143683948874L;
    public static final int DXRICHTEXT_TEXTGRAVITY_CENTER = 1;
    public static final int DXRICHTEXT_TEXTGRAVITY_LEFT = 0;
    public static final int DXRICHTEXT_TEXTGRAVITY_RIGHT = 2;
    public static final long DXRICHTEXT_TEXTSIZE = 6751005219504497256L;
    public static final long DXRICHTEXT_UNDERLINECOLOR = 2436253123551448787L;
    public static final long DXRICHTEXT_UNDERLINESTYLE = 2437398193491227877L;
    public static final int DXRICHTEXT_UNDERLINESTYLE_DOUBLE = 3;
    public static final int DXRICHTEXT_UNDERLINESTYLE_NONE = 0;
    public static final int DXRICHTEXT_UNDERLINESTYLE_SINGLE = 1;
    public static final int DXRICHTEXT_UNDERLINESTYLE_THICK = 2;
    public static final long DXRICHTEXT_WORDKERN = 7645877425838446932L;
    public static final CharSequence ELLIPSIS_TEXT = "…";
    private static short MASK_enableEllipsizeEndFix_Android = 64;
    private static short MASK_enableLineBreakModeChar = 32;
    private static short MASK_enableTextSizeStrategy = 4;
    private static short MASK_forceOriginal = 16;
    private static short MASK_ignoreUntruncatedTap = 8;
    private static short MASK_isBold = 1;
    private static short MASK_isItalic = 2;
    short boolFlag;
    private int expandLines;
    private boolean expanded;
    private int lineBreakMode;
    private String press;
    protected f richTextRender;
    d richTextStyle;
    private int shrinkLines;
    private int textGravity;
    private int textSize;
    private int baseline = 0;
    boolean hasDeepCloneRichTextStyle = false;
    private Integer textColor = -16777216;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1242170767") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1242170767", new Object[]{this, obj}) : new AHERichTextWidgetNode();
        }
    }

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1403299049")) {
                iSurgeon.surgeon$dispatch("1403299049", new Object[]{this, view});
            } else {
                AHERichTextWidgetNode.this.onLink();
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1678058663")) {
                iSurgeon.surgeon$dispatch("1678058663", new Object[]{this, view});
            } else {
                AHERichTextWidgetNode.this.onTap();
            }
        }
    }

    public class c implements View.OnLongClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "919390285")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("919390285", new Object[]{this, view})).booleanValue();
            }
            AHERichTextWidgetNode.this.onLongTap();
            return true;
        }
    }

    public class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f6065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f6067c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f6070f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f6073i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public JSONArray f6074j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public double f6075k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f6076l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Integer f6078n;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public double f6080p;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f6068d = -1.0d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f6069e = -1.0d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6071g = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f6072h = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f6077m = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f6079o = 0;

        public d() {
        }

        public final d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1790614102")) {
                return (d) iSurgeon.surgeon$dispatch("-1790614102", new Object[]{this});
            }
            d dVar = AHERichTextWidgetNode.this.new d();
            dVar.f6065a = this.f6065a;
            dVar.f6066b = this.f6066b;
            dVar.f6067c = this.f6067c;
            dVar.f6068d = this.f6068d;
            dVar.f6069e = this.f6069e;
            dVar.f6070f = this.f6070f;
            dVar.f6071g = this.f6071g;
            dVar.f6072h = this.f6072h;
            dVar.f6073i = this.f6073i;
            dVar.f6074j = this.f6074j;
            dVar.f6075k = this.f6075k;
            dVar.f6076l = this.f6076l;
            dVar.f6077m = this.f6077m;
            dVar.f6078n = this.f6078n;
            dVar.f6079o = this.f6079o;
            dVar.f6080p = this.f6080p;
            return dVar;
        }
    }

    public AHERichTextWidgetNode() {
        this.lineBreakMode = 0;
        this.textGravity = 0;
        if (DEFAULT_TEXT_SIZE == 0 && AHEngine.p() != null) {
            DEFAULT_TEXT_SIZE = o6.d.c(AHEngine.p(), 12.0f);
        }
        this.textSize = DEFAULT_TEXT_SIZE;
        this.lineBreakMode = -1;
        this.textGravity = 0;
        setBoolFlag(MASK_enableTextSizeStrategy);
        setBoolFlag(MASK_forceOriginal);
    }

    private void bindChildEvent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "763899499")) {
            iSurgeon.surgeon$dispatch("763899499", new Object[]{this});
            return;
        }
        try {
            List<AHEWidgetNode> flattenSpanWidgetNodes = getFlattenSpanWidgetNodes(this);
            if (flattenSpanWidgetNodes.isEmpty()) {
                return;
            }
            for (int i10 = 0; i10 < flattenSpanWidgetNodes.size(); i10++) {
                AHEWidgetNode aHEWidgetNode = flattenSpanWidgetNodes.get(i10);
                if (((aHEWidgetNode instanceof AHETextSpanWidgetNode) || (aHEWidgetNode instanceof AHEImageSpanWidgetNode)) && m4.a.w(aHEWidgetNode)) {
                    AHEWidgetNode referenceNode = !aHEWidgetNode.isFlatten() ? aHEWidgetNode.getReferenceNode() : aHEWidgetNode;
                    if (referenceNode != null) {
                        referenceNode.bindEvent(aHEWidgetNode.getAHERuntimeContext().q());
                    }
                }
            }
        } catch (Exception e10) {
            n4.a.b(e10);
        }
    }

    private RichText generateRichText() {
        AHEImageSpanWidgetNode aHEImageSpanWidgetNode;
        g6.a aVarGenerateImageNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1812177995")) {
            return (RichText) iSurgeon.surgeon$dispatch("-1812177995", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        List<AHEWidgetNode> flattenSpanWidgetNodes = getFlattenSpanWidgetNodes(this);
        for (int i10 = 0; i10 < flattenSpanWidgetNodes.size(); i10++) {
            AHEWidgetNode aHEWidgetNode = flattenSpanWidgetNodes.get(i10);
            if (aHEWidgetNode.getVisibility() != 2) {
                if (aHEWidgetNode instanceof AHETextSpanWidgetNode) {
                    AHETextSpanWidgetNode aHETextSpanWidgetNode = (AHETextSpanWidgetNode) aHEWidgetNode;
                    g gVarGenerateRichTextNode = aHETextSpanWidgetNode.generateRichTextNode();
                    if (gVarGenerateRichTextNode != null) {
                        if (getLineHeight() > 0.0d) {
                            gVarGenerateRichTextNode.e(getLineHeight());
                        }
                        if (!aHETextSpanWidgetNode.isTruncated()) {
                            arrayList.add(gVarGenerateRichTextNode);
                        } else if (!this.expanded) {
                            RichText richText = new RichText();
                            richText.add(gVarGenerateRichTextNode);
                            this.richTextRender.o(richText.renderText());
                            this.lineBreakMode = 3;
                            this.richTextRender.w(3);
                        }
                        sb2.append(gVarGenerateRichTextNode.getText());
                    }
                } else if ((aHEWidgetNode instanceof AHEImageSpanWidgetNode) && (aVarGenerateImageNode = (aHEImageSpanWidgetNode = (AHEImageSpanWidgetNode) aHEWidgetNode).generateImageNode(true, isForceOriginal())) != null) {
                    if (getLineHeight() > 0.0d) {
                        aVarGenerateImageNode.h(getLineHeight());
                    }
                    if (!aHEImageSpanWidgetNode.isTruncated()) {
                        arrayList.add(aVarGenerateImageNode);
                    } else if (!this.expanded) {
                        RichText richText2 = new RichText();
                        richText2.add(aVarGenerateImageNode);
                        this.richTextRender.o(richText2.renderText());
                        this.lineBreakMode = 3;
                        this.richTextRender.w(3);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        RichText richText3 = new RichText();
        richText3.addAll(arrayList);
        if (getAccessibilityText() == null) {
            setAccessibilityText(sb2.toString());
        }
        return richText3;
    }

    @NonNull
    private List<AHEWidgetNode> getFlattenSpanWidgetNodes(AHEWidgetNode aHEWidgetNode) {
        List<AHEWidgetNode> children;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "630783456")) {
            return (List) iSurgeon.surgeon$dispatch("630783456", new Object[]{this, aHEWidgetNode});
        }
        ArrayList arrayList = new ArrayList();
        if (aHEWidgetNode != null && (children = aHEWidgetNode.getChildren()) != null && !children.isEmpty()) {
            for (AHEWidgetNode aHEWidgetNode2 : children) {
                if (aHEWidgetNode2.getVisibility() != 2) {
                    if (aHEWidgetNode2 instanceof AHEGroupSpanWidgetNode) {
                        arrayList.addAll(getFlattenSpanWidgetNodes(aHEWidgetNode2));
                    } else {
                        arrayList.add(aHEWidgetNode2);
                    }
                }
            }
        }
        return arrayList;
    }

    private int getNativeBaseLine() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878595621")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1878595621", new Object[]{this})).intValue();
        }
        int i10 = this.baseline;
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 2) {
            return 2;
        }
        if (i10 == 1) {
            return 1;
        }
        return i10 == 3 ? 3 : 0;
    }

    private int getNativeStrikethroughStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902393036")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1902393036", new Object[]{this})).intValue();
        }
        int strikethroughStyle = getStrikethroughStyle();
        if (strikethroughStyle == 1) {
            return 1;
        }
        if (strikethroughStyle == 3) {
            return 3;
        }
        return strikethroughStyle == 2 ? 2 : 0;
    }

    private int getNativeTextGravity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148463333")) {
            return ((Integer) iSurgeon.surgeon$dispatch("148463333", new Object[]{this})).intValue();
        }
        int i10 = this.textGravity;
        if (i10 == 1) {
            return 1;
        }
        return i10 == 2 ? 2 : 0;
    }

    private int getNativeUnderlineStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2086807237")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2086807237", new Object[]{this})).intValue();
        }
        int underlineStyle = getUnderlineStyle();
        if (underlineStyle == 1) {
            return 1;
        }
        if (underlineStyle == 3) {
            return 3;
        }
        return underlineStyle == 2 ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-532692179")) {
            iSurgeon.surgeon$dispatch("-532692179", new Object[]{this});
            return;
        }
        j jVar = new j(9859228430928305L);
        jVar.f(getLink());
        postEvent(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLongPress() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "439267388")) {
            iSurgeon.surgeon$dispatch("439267388", new Object[]{this});
            return;
        }
        k kVar = new k(5176476879387311985L);
        kVar.f(this.press);
        postEvent(kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLongTap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273828700")) {
            iSurgeon.surgeon$dispatch("273828700", new Object[]{this});
        } else {
            postEvent(new p4.c(-6544685697300501093L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1458111296")) {
            iSurgeon.surgeon$dispatch("-1458111296", new Object[]{this});
        } else if (!isIgnoreUntruncatedTap() || this.richTextRender.g()) {
            postEvent(new p4.c(18903999933159L));
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-770184968") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-770184968", new Object[]{this, obj}) : new AHERichTextWidgetNode();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    public boolean changed(AHEWidgetNode aHEWidgetNode, Map<Integer, AHEWidgetNode> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2079856893")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2079856893", new Object[]{this, aHEWidgetNode, map})).booleanValue();
        }
        if (!(aHEWidgetNode instanceof AHERichTextWidgetNode) || basePropertyChanged(aHEWidgetNode)) {
            return true;
        }
        int childrenCount = aHEWidgetNode.getChildrenCount();
        int childrenCount2 = getChildrenCount();
        boolean zChanged = childrenCount != childrenCount2;
        for (int i10 = 0; i10 < childrenCount2; i10++) {
            AHEWidgetNode childAt = getChildAt(i10);
            AHEWidgetNode aHEWidgetNode2 = map.get(Integer.valueOf(childAt.getAutoId()));
            if (aHEWidgetNode2 != null) {
                if (childAt.getChildrenCount() != aHEWidgetNode2.getChildrenCount()) {
                    zChanged = true;
                }
                if (childAt instanceof AHEGroupSpanWidgetNode) {
                    zChanged = ((AHEGroupSpanWidgetNode) childAt).changed(aHEWidgetNode2, map);
                } else if (aHEWidgetNode2.changed(childAt)) {
                    zChanged = true;
                }
            } else {
                zChanged = true;
            }
        }
        return zChanged;
    }

    public int getBaseline() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1975000164") ? ((Integer) iSurgeon.surgeon$dispatch("-1975000164", new Object[]{this})).intValue() : this.baseline;
    }

    public boolean getBoolFlags(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800926152")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1800926152", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return (this.boolFlag & i10) == i10;
    }

    public int getCalculatedLineCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-524569934")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-524569934", new Object[]{this})).intValue();
        }
        f fVar = this.richTextRender;
        if (fVar == null) {
            return 0;
        }
        return fVar.b();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public double getDefaultValueForDoubleAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-27685391")) {
            return ((Double) iSurgeon.surgeon$dispatch("-27685391", new Object[]{this, Long.valueOf(j10)})).doubleValue();
        }
        if (j10 == DXRICHTEXT_LINEHEIGHT || j10 == DXRICHTEXT_LINESPACING) {
            return -1.0d;
        }
        return super.getDefaultValueForDoubleAttr(j10);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1628897776")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1628897776", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == DXRICHTEXT_BASELINE || j10 == DXRICHTEXT_ENABLECUSTOMTRUNCATION || j10 == DXRICHTEXT_LINEBREAKMODE || j10 == -5902081368050436426L || j10 == 2437398193491227877L) {
            return 0;
        }
        if (j10 == 5737767606580872653L) {
            return -16777216;
        }
        if (j10 == 4822617398935994384L) {
            return 1;
        }
        if (j10 == 6751005219504497256L) {
            return DEFAULT_TEXT_SIZE;
        }
        if (j10 == DXRICHTEXT_FORCEORIGINAL) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    public int getExpandLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "306806154") ? ((Integer) iSurgeon.surgeon$dispatch("306806154", new Object[]{this})).intValue() : this.expandLines;
    }

    public double getFirstLineHeadIndent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958265190")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1958265190", new Object[]{this})).doubleValue();
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return 0.0d;
        }
        return dVar.f6065a;
    }

    public int getFirstLineHeadIndentAP() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-672947632")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-672947632", new Object[]{this})).intValue();
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return 0;
        }
        return dVar.f6066b;
    }

    public String getFont() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "350474401")) {
            return (String) iSurgeon.surgeon$dispatch("350474401", new Object[]{this});
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return null;
        }
        return dVar.f6067c;
    }

    public int getLineBreakMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1571842561") ? ((Integer) iSurgeon.surgeon$dispatch("1571842561", new Object[]{this})).intValue() : this.lineBreakMode;
    }

    public double getLineHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1132402081")) {
            return ((Double) iSurgeon.surgeon$dispatch("1132402081", new Object[]{this})).doubleValue();
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return -1.0d;
        }
        return dVar.f6068d;
    }

    public double getLineSpacing() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-111750117")) {
            return ((Double) iSurgeon.surgeon$dispatch("-111750117", new Object[]{this})).doubleValue();
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return -1.0d;
        }
        return dVar.f6069e;
    }

    public String getLink() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-832376628")) {
            return (String) iSurgeon.surgeon$dispatch("-832376628", new Object[]{this});
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return null;
        }
        return dVar.f6070f;
    }

    public int getMaxHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708309604")) {
            return ((Integer) iSurgeon.surgeon$dispatch("708309604", new Object[]{this})).intValue();
        }
        d dVar = this.richTextStyle;
        return dVar == null ? ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED : dVar.f6071g;
    }

    public int getMaxWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2143533569")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2143533569", new Object[]{this})).intValue();
        }
        d dVar = this.richTextStyle;
        return dVar == null ? ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED : dVar.f6072h;
    }

    public String getPress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1716779161") ? (String) iSurgeon.surgeon$dispatch("-1716779161", new Object[]{this}) : this.press;
    }

    public int getResolvedLineBreakMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1792901913")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1792901913", new Object[]{this})).intValue();
        }
        if (isEnableLineBreakModeChar() || this.lineBreakMode != 4) {
            return this.lineBreakMode;
        }
        return 0;
    }

    public f getRichTextRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "368139763") ? (f) iSurgeon.surgeon$dispatch("368139763", new Object[]{this}) : this.richTextRender;
    }

    public int getShadowColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1484441388")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1484441388", new Object[]{this})).intValue();
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return 0;
        }
        return dVar.f6073i;
    }

    public JSONArray getShadowOffset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1719554557")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("-1719554557", new Object[]{this});
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return null;
        }
        return dVar.f6074j;
    }

    public double getShadowRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "124621930")) {
            return ((Double) iSurgeon.surgeon$dispatch("124621930", new Object[]{this})).doubleValue();
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return 0.0d;
        }
        return dVar.f6075k;
    }

    public int getShrinkLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1218577913") ? ((Integer) iSurgeon.surgeon$dispatch("1218577913", new Object[]{this})).intValue() : this.shrinkLines;
    }

    public int getStrikethroughColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1618203249")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1618203249", new Object[]{this})).intValue();
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return 0;
        }
        return dVar.f6076l;
    }

    public int getStrikethroughStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-50030237")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-50030237", new Object[]{this})).intValue();
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return 0;
        }
        return dVar.f6077m;
    }

    public Integer getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1553573293") ? (Integer) iSurgeon.surgeon$dispatch("1553573293", new Object[]{this}) : this.textColor;
    }

    public int getTextGravity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-149247954") ? ((Integer) iSurgeon.surgeon$dispatch("-149247954", new Object[]{this})).intValue() : this.textGravity;
    }

    public int getTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1523100045") ? ((Integer) iSurgeon.surgeon$dispatch("-1523100045", new Object[]{this})).intValue() : this.textSize;
    }

    public Integer getUnderlineColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688687966")) {
            return (Integer) iSurgeon.surgeon$dispatch("1688687966", new Object[]{this});
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return null;
        }
        return dVar.f6078n;
    }

    public int getUnderlineStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2077322460")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2077322460", new Object[]{this})).intValue();
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return 0;
        }
        return dVar.f6079o;
    }

    public double getWordKern() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1218744508")) {
            return ((Double) iSurgeon.surgeon$dispatch("1218744508", new Object[]{this})).doubleValue();
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            return 0.0d;
        }
        return dVar.f6080p;
    }

    public boolean isBold() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730834203")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1730834203", new Object[]{this})).booleanValue();
        }
        short s10 = this.boolFlag;
        short s11 = MASK_isBold;
        return (s10 & s11) == s11;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout
    public boolean isDisableFlatten() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-337136764")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-337136764", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean isEnableEllipsizeEndFix_Android() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1672521054") ? ((Boolean) iSurgeon.surgeon$dispatch("1672521054", new Object[]{this})).booleanValue() : getBoolFlags(MASK_enableEllipsizeEndFix_Android);
    }

    public boolean isEnableLineBreakModeChar() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-909329071") ? ((Boolean) iSurgeon.surgeon$dispatch("-909329071", new Object[]{this})).booleanValue() : getBoolFlags(MASK_enableLineBreakModeChar);
    }

    public boolean isEnableTextSizeStrategy() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2007615868") ? ((Boolean) iSurgeon.surgeon$dispatch("2007615868", new Object[]{this})).booleanValue() : getBoolFlags(MASK_enableTextSizeStrategy);
    }

    public boolean isExpanded() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "720626919") ? ((Boolean) iSurgeon.surgeon$dispatch("720626919", new Object[]{this})).booleanValue() : this.expanded;
    }

    public boolean isForceOriginal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1817749430") ? ((Boolean) iSurgeon.surgeon$dispatch("1817749430", new Object[]{this})).booleanValue() : getBoolFlags(MASK_forceOriginal);
    }

    public boolean isIgnoreUntruncatedTap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-439537360") ? ((Boolean) iSurgeon.surgeon$dispatch("-439537360", new Object[]{this})).booleanValue() : getBoolFlags(MASK_ignoreUntruncatedTap);
    }

    public boolean isItalic() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "654300624")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("654300624", new Object[]{this})).booleanValue();
        }
        short s10 = this.boolFlag;
        short s11 = MASK_isItalic;
        return (s10 & s11) == s11;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBindEvent(Context context, View view, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-197292428")) {
            iSurgeon.surgeon$dispatch("-197292428", new Object[]{this, context, view, Long.valueOf(j10)});
            return;
        }
        if (j10 == 9859228430928305L && !TextUtils.isEmpty(getLink())) {
            view.setOnClickListener(new a());
            return;
        }
        if (j10 != 5176476879387311985L || TextUtils.isEmpty(this.press)) {
            if (j10 == 18903999933159L) {
                view.setOnClickListener(new b());
            } else if (j10 == -6544685697300501093L) {
                view.setOnLongClickListener(new c());
            } else {
                super.onBindEvent(context, view, j10);
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1129060220")) {
            iSurgeon.surgeon$dispatch("-1129060220", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHERichTextWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHERichTextWidgetNode aHERichTextWidgetNode = (AHERichTextWidgetNode) aHEWidgetNode;
        this.richTextStyle = aHERichTextWidgetNode.richTextStyle;
        this.baseline = aHERichTextWidgetNode.baseline;
        this.lineBreakMode = aHERichTextWidgetNode.lineBreakMode;
        this.press = aHERichTextWidgetNode.press;
        this.textColor = aHERichTextWidgetNode.textColor;
        this.textGravity = aHERichTextWidgetNode.textGravity;
        this.textSize = aHERichTextWidgetNode.textSize;
        this.expanded = aHERichTextWidgetNode.expanded;
        this.expandLines = aHERichTextWidgetNode.expandLines;
        this.shrinkLines = aHERichTextWidgetNode.shrinkLines;
        this.richTextRender = aHERichTextWidgetNode.richTextRender;
        this.boolFlag = aHERichTextWidgetNode.boolFlag;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-560951356") ? (View) iSurgeon.surgeon$dispatch("-560951356", new Object[]{this, context}) : new AHENativeRichText(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onEndParser() {
        AHEEngineConfig aHEEngineConfigD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1870408105")) {
            iSurgeon.surgeon$dispatch("1870408105", new Object[]{this});
            return;
        }
        AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
        List<AHEWidgetNode> flattenSpanWidgetNodes = getFlattenSpanWidgetNodes(this);
        boolean zIsEnableTextSizeStrategy = isEnableTextSizeStrategy();
        for (int i10 = 0; i10 < flattenSpanWidgetNodes.size(); i10++) {
            AHEWidgetNode aHEWidgetNode = flattenSpanWidgetNodes.get(i10);
            if (aHEWidgetNode.getVisibility() != 2 && (aHEWidgetNode instanceof AHETextSpanWidgetNode)) {
                AHETextSpanWidgetNode aHETextSpanWidgetNode = (AHETextSpanWidgetNode) aHEWidgetNode;
                if (zIsEnableTextSizeStrategy && aHETextSpanWidgetNode.isEnableTextSizeStrategy() && aHETextSpanWidgetNode.getTextSize() > 0) {
                    aHETextSpanWidgetNode.setTextSize((int) e.a(aHERuntimeContext, aHETextSpanWidgetNode.getTextSize()));
                }
                aHETextSpanWidgetNode.setEnableTextSizeStrategy(zIsEnableTextSizeStrategy && aHETextSpanWidgetNode.isEnableTextSizeStrategy());
            }
        }
        if (!zIsEnableTextSizeStrategy || aHERuntimeContext == null || (aHEEngineConfigD = aHERuntimeContext.v().d()) == null || !aHEEngineConfigD.v()) {
            return;
        }
        this.textSize = (int) e.a(aHERuntimeContext, this.textSize);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145942985")) {
            iSurgeon.surgeon$dispatch("-2145942985", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            super.onLayout(z10, i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607924923")) {
            iSurgeon.surgeon$dispatch("-607924923", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        refreshRender();
        f.a aVarI = this.richTextRender.i(i10, i11);
        if (aVarI == null) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(aVarI.b(), aVarI.a());
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1773072054")) {
            iSurgeon.surgeon$dispatch("1773072054", new Object[]{this, context, view});
        } else if (view instanceof AHENativeRichText) {
            ((AHENativeRichText) view).setRichTextRender(this.richTextRender);
            bindChildEvent();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetDoubleAttribute(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "441256632")) {
            iSurgeon.surgeon$dispatch("441256632", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
            return;
        }
        if (j10 == DXRICHTEXT_FIRSTLINEHEADINDENT) {
            setFirstLineHeadIndent(d10);
            return;
        }
        if (j10 == DXRICHTEXT_LINEHEIGHT) {
            setLineHeight(o6.d.c(AHEngine.p(), (float) d10));
            return;
        }
        if (j10 == DXRICHTEXT_LINESPACING) {
            setLineSpacing(o6.d.c(AHEngine.p(), (float) d10));
            return;
        }
        if (j10 == -946376925464026374L) {
            setShadowRadius(o6.d.c(AHEngine.p(), (float) d10));
        } else if (j10 == DXRICHTEXT_WORDKERN) {
            setWordKern(o6.d.c(AHEngine.p(), (float) d10));
        } else {
            super.onSetDoubleAttribute(j10, d10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-750940493")) {
            iSurgeon.surgeon$dispatch("-750940493", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == DXRICHTEXT_BASELINE) {
            this.baseline = i10;
            return;
        }
        if (j10 == DXRICHTEXT_EXPANDLINES) {
            this.expandLines = i10;
            return;
        }
        if (j10 == DXRICHTEXT_EXPANDED) {
            this.expanded = i10 != 0;
            return;
        }
        if (j10 == DXRICHTEXT_SHRINKLINES) {
            this.shrinkLines = i10;
            return;
        }
        if (j10 == 9423384817756195L) {
            setBold(i10 != 0);
            return;
        }
        if (j10 == 3527554185889034042L) {
            setItalic(i10 != 0);
            return;
        }
        if (j10 == DXRICHTEXT_LINEBREAKMODE) {
            this.lineBreakMode = i10;
            return;
        }
        if (j10 == DXRICHTEXT_MAXHEIGHT) {
            setMaxHeight(i10);
            return;
        }
        if (j10 == DXRICHTEXT_MAXWIDTH) {
            setMaxWidth(i10);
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
        if (j10 == DXRICHTEXT_TEXTGRAVITY) {
            this.textGravity = i10;
            return;
        }
        if (j10 == 6751005219504497256L) {
            this.textSize = i10;
            return;
        }
        if (j10 == 2436253123551448787L) {
            setUnderlineColor(Integer.valueOf(i10));
            return;
        }
        if (j10 == 2437398193491227877L) {
            setUnderlineStyle(i10);
            return;
        }
        if (j10 == 4822617398935994384L) {
            setEnableTextSizeStrategy(i10 != 0);
            return;
        }
        if (j10 == DXRICHTEXT_IGNOREUNTRUNCATEDTAP) {
            setIgnoreUntruncatedTap(i10 != 0);
            return;
        }
        if (j10 == DXRICHTEXT_FORCEORIGINAL) {
            setForceOriginal(i10 != 0);
            return;
        }
        if (j10 == DXRICHTEXT_FIRSTLINEHEADINDENTAP) {
            setFirstLineHeadIndentAP(i10);
            return;
        }
        if (j10 == DXRICHTEXT_ENABLELINEBREAKMODECHAR) {
            setEnableLineBreakModeChar(i10 != 0);
        } else if (j10 == DXRICHTEXT_ENABLEELLIPSIZEENDFIX_ANDROID) {
            setEnableEllipsizeEndFix_Android(i10 != 0);
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1709791551")) {
            iSurgeon.surgeon$dispatch("-1709791551", new Object[]{this, Long.valueOf(j10), jSONArray});
        } else if (j10 == -946588628814454279L) {
            setShadowOffset(jSONArray);
        } else {
            super.onSetListAttribute(j10, jSONArray);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1193088592")) {
            iSurgeon.surgeon$dispatch("1193088592", new Object[]{this, Long.valueOf(j10), str});
            return;
        }
        if (j10 == 34149272427L) {
            setFont(str);
            return;
        }
        if (j10 == 35873943762L) {
            setLink(str);
        } else if (j10 == 19050239308914L) {
            this.press = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    public void refreshRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988398995")) {
            iSurgeon.surgeon$dispatch("1988398995", new Object[]{this});
            return;
        }
        f fVar = new f();
        this.richTextRender = fVar;
        int i10 = this.expanded ? this.expandLines : this.shrinkLines;
        if (i10 <= 0) {
            i10 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
        fVar.k(getBorderColor());
        this.richTextRender.l(Math.max(getBorderWidth(), 0));
        this.richTextRender.m(getAHERuntimeContext().q());
        this.richTextRender.n(getCornerRadius());
        this.richTextRender.q(getFirstLineHeadIndentAP() > 0 ? getFirstLineHeadIndentAP() : (int) getFirstLineHeadIndent());
        this.richTextRender.r(getFont());
        this.richTextRender.s(isBold());
        this.richTextRender.t(isItalic());
        this.richTextRender.u(getDirection());
        this.richTextRender.v((float) getWordKern());
        this.richTextRender.w(getResolvedLineBreakMode());
        this.richTextRender.A(i10);
        this.richTextRender.B(getMaxWidth());
        this.richTextRender.z(getMaxHeight());
        this.richTextRender.Q(getUnderlineColor());
        this.richTextRender.R(getNativeUnderlineStyle());
        this.richTextRender.K(getStrikethroughColor());
        this.richTextRender.L(getNativeStrikethroughStyle());
        this.richTextRender.D(getPaddingLeft());
        this.richTextRender.E(getPaddingRight());
        this.richTextRender.C(getPaddingBottom());
        this.richTextRender.F(getPaddingTop());
        this.richTextRender.O(getNativeTextGravity());
        this.richTextRender.j(getNativeBaseLine());
        this.richTextRender.x((float) getLineHeight());
        this.richTextRender.y((float) getLineSpacing());
        this.richTextRender.p(isEnableEllipsizeEndFix_Android());
        int i11 = this.textSize;
        if (i11 > 0) {
            this.richTextRender.P(i11);
        }
        Integer num = this.textColor;
        if (num != null) {
            this.richTextRender.N(tryFetchDarkModeColor("textColor", 0, num.intValue()));
        }
        JSONArray shadowOffset = getShadowOffset();
        if (shadowOffset != null) {
            if (shadowOffset.size() >= 1) {
                this.richTextRender.H(shadowOffset.getFloat(0).floatValue());
            }
            if (shadowOffset.size() >= 2) {
                this.richTextRender.I(shadowOffset.getFloat(1).floatValue());
            }
        }
        this.richTextRender.J((float) getShadowRadius());
        this.richTextRender.G(getShadowColor());
        this.richTextRender.M(generateRichText());
    }

    public void setBaseline(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-184680570")) {
            iSurgeon.surgeon$dispatch("-184680570", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.baseline = i10;
        }
    }

    public void setBold(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "497366295")) {
            iSurgeon.surgeon$dispatch("497366295", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            this.boolFlag = (short) (this.boolFlag | MASK_isBold);
        } else {
            this.boolFlag = (short) (this.boolFlag & (~MASK_isBold));
        }
    }

    public void setBoolFlag(short s10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1936484289")) {
            iSurgeon.surgeon$dispatch("1936484289", new Object[]{this, Short.valueOf(s10)});
        } else {
            this.boolFlag = (short) (s10 | this.boolFlag);
        }
    }

    public void setEnableEllipsizeEndFix_Android(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-98498688")) {
            iSurgeon.surgeon$dispatch("-98498688", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            setBoolFlag(MASK_enableEllipsizeEndFix_Android);
        } else {
            unsetBoolFlag(MASK_enableEllipsizeEndFix_Android);
        }
    }

    public void setEnableLineBreakModeChar(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283196307")) {
            iSurgeon.surgeon$dispatch("-1283196307", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            setBoolFlag(MASK_enableLineBreakModeChar);
        } else {
            unsetBoolFlag(MASK_enableLineBreakModeChar);
        }
    }

    public void setEnableTextSizeStrategy(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212059050")) {
            iSurgeon.surgeon$dispatch("-212059050", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            setBoolFlag(MASK_enableTextSizeStrategy);
        } else {
            unsetBoolFlag(MASK_enableTextSizeStrategy);
        }
    }

    public void setExpandLines(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1841119680")) {
            iSurgeon.surgeon$dispatch("1841119680", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.expandLines = i10;
        }
    }

    public boolean setExpanded(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158684209")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-158684209", new Object[]{this, Boolean.valueOf(z10)})).booleanValue();
        }
        int i10 = this.shrinkLines;
        boolean z11 = (z10 || i10 != getCalculatedLineCount()) ? i10 != this.expandLines : false;
        if (z11) {
            this.expanded = z10;
        }
        return z11;
    }

    public void setFirstLineHeadIndent(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-204415866")) {
            iSurgeon.surgeon$dispatch("-204415866", new Object[]{this, Double.valueOf(d10)});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6065a = d10;
        }
    }

    public void setFirstLineHeadIndentAP(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851618490")) {
            iSurgeon.surgeon$dispatch("1851618490", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6066b = i10;
        }
    }

    public void setFont(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1982015069")) {
            iSurgeon.surgeon$dispatch("1982015069", new Object[]{this, str});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6067c = str;
        }
    }

    public void setForceOriginal(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-812934104")) {
            iSurgeon.surgeon$dispatch("-812934104", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            setBoolFlag(MASK_forceOriginal);
        } else {
            unsetBoolFlag(MASK_forceOriginal);
        }
    }

    public void setIgnoreUntruncatedTap(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208830882")) {
            iSurgeon.surgeon$dispatch("208830882", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            setBoolFlag(MASK_ignoreUntruncatedTap);
        } else {
            unsetBoolFlag(MASK_ignoreUntruncatedTap);
        }
    }

    public void setItalic(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2087906946")) {
            iSurgeon.surgeon$dispatch("2087906946", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            this.boolFlag = (short) (this.boolFlag | MASK_isItalic);
        } else {
            this.boolFlag = (short) (this.boolFlag & (~MASK_isItalic));
        }
    }

    public void setLineBreakMode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "871585577")) {
            iSurgeon.surgeon$dispatch("871585577", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.lineBreakMode = i10;
        }
    }

    public void setLineHeight(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-195401481")) {
            iSurgeon.surgeon$dispatch("-195401481", new Object[]{this, Double.valueOf(d10)});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6068d = d10;
        }
    }

    public void setLineSpacing(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1750772517")) {
            iSurgeon.surgeon$dispatch("1750772517", new Object[]{this, Double.valueOf(d10)});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6069e = d10;
        }
    }

    public void setLink(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-326628462")) {
            iSurgeon.surgeon$dispatch("-326628462", new Object[]{this, str});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6070f = str;
        }
    }

    public void setMaxHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1348651738")) {
            iSurgeon.surgeon$dispatch("-1348651738", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6071g = i10;
        }
    }

    public void setMaxWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1114248829")) {
            iSurgeon.surgeon$dispatch("-1114248829", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6072h = i10;
        }
    }

    public void setPress(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810821103")) {
            iSurgeon.surgeon$dispatch("810821103", new Object[]{this, str});
        } else {
            this.press = str;
        }
    }

    public void setRichStyleBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921286098")) {
            iSurgeon.surgeon$dispatch("-1921286098", new Object[]{this});
            return;
        }
        d dVar = this.richTextStyle;
        if (dVar == null) {
            this.richTextStyle = new d();
            this.hasDeepCloneRichTextStyle = true;
        } else {
            if (this.hasDeepCloneRichTextStyle) {
                return;
            }
            this.richTextStyle = dVar.a();
            this.hasDeepCloneRichTextStyle = true;
        }
    }

    public void setRichTextRender(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1603755567")) {
            iSurgeon.surgeon$dispatch("-1603755567", new Object[]{this, fVar});
        } else {
            this.richTextRender = fVar;
        }
    }

    public void setShadowColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-306893730")) {
            iSurgeon.surgeon$dispatch("-306893730", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6073i = i10;
        }
    }

    public void setShadowOffset(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-259946633")) {
            iSurgeon.surgeon$dispatch("-259946633", new Object[]{this, jSONArray});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6074j = jSONArray;
        }
    }

    public void setShadowRadius(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1975390130")) {
            iSurgeon.surgeon$dispatch("-1975390130", new Object[]{this, Double.valueOf(d10)});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6075k = d10;
        }
    }

    public void setShrinkLines(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "41273137")) {
            iSurgeon.surgeon$dispatch("41273137", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.shrinkLines = i10;
        }
    }

    public void setStrikethroughColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-531985327")) {
            iSurgeon.surgeon$dispatch("-531985327", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6076l = i10;
        }
    }

    public void setStrikethroughStyle(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707615841")) {
            iSurgeon.surgeon$dispatch("-707615841", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6077m = i10;
        }
    }

    public void setTextColor(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-897477083")) {
            iSurgeon.surgeon$dispatch("-897477083", new Object[]{this, num});
        } else {
            this.textColor = num;
        }
    }

    public void setTextGravity(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588344220")) {
            iSurgeon.surgeon$dispatch("588344220", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.textGravity = i10;
        }
    }

    public void setTextSize(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939321231")) {
            iSurgeon.surgeon$dispatch("939321231", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.textSize = i10;
        }
    }

    public void setUnderlineColor(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387807276")) {
            iSurgeon.surgeon$dispatch("1387807276", new Object[]{this, num});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6078n = num;
        }
    }

    public void setUnderlineStyle(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786239674")) {
            iSurgeon.surgeon$dispatch("-1786239674", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6079o = i10;
        }
    }

    public void setWordKern(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "37151804")) {
            iSurgeon.surgeon$dispatch("37151804", new Object[]{this, Double.valueOf(d10)});
        } else {
            setRichStyleBeforeCheck();
            this.richTextStyle.f6080p = d10;
        }
    }

    public void unsetBoolFlag(short s10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "62944200")) {
            iSurgeon.surgeon$dispatch("62944200", new Object[]{this, Short.valueOf(s10)});
        } else {
            this.boolFlag = (short) ((~s10) & this.boolFlag);
        }
    }
}
