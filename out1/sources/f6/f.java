package f6;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.view.richtext.node.RichText;
import com.ahe.android.hybridengine.widget.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int A;
    public float B;
    public float C;
    public float E;
    public int I;
    public int J;
    public int K;
    public int L;
    public float N;
    public boolean O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f13293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RichText f13294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Layout f13295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f13296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f13297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f13298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextPaint f13299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Paint f13300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextUtils.TruncateAt f13301i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Layout.Alignment f13302j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13303k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13304l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13305m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13306n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13307o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13308p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13310r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f13311s;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f13316x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f13318z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f13309q = -1.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f13312t = 32;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f13313u = -16777216;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f13314v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f13315w = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f13317y = 0;
    public int D = 0;
    public int F = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
    public int G = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
    public int H = 1;
    public float M = -1.0f;
    public CharSequence P = "…";
    public float Q = 0.0f;
    public boolean R = true;
    public boolean S = false;
    public int T = 0;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13320b;

        public a(int i10, int i11) {
            this.f13319a = i10;
            this.f13320b = i11;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "615539938") ? ((Integer) iSurgeon.surgeon$dispatch("615539938", new Object[]{this})).intValue() : this.f13320b;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2009893825") ? ((Integer) iSurgeon.surgeon$dispatch("2009893825", new Object[]{this})).intValue() : this.f13319a;
        }
    }

    public final void A(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954884533")) {
            iSurgeon.surgeon$dispatch("-954884533", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.H = i10;
            this.S = true;
        }
    }

    public final void B(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "772129170")) {
            iSurgeon.surgeon$dispatch("772129170", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.F = i10;
            this.S = true;
        }
    }

    public final void C(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1058318696")) {
            iSurgeon.surgeon$dispatch("1058318696", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13306n = i10;
        }
    }

    public final void D(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-161629948")) {
            iSurgeon.surgeon$dispatch("-161629948", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13303k = i10;
            this.S = true;
        }
    }

    public final void E(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "319108571")) {
            iSurgeon.surgeon$dispatch("319108571", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13304l = i10;
            this.S = true;
        }
    }

    public final void F(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1014931668")) {
            iSurgeon.surgeon$dispatch("1014931668", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13305m = i10;
        }
    }

    public final void G(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1427973615")) {
            iSurgeon.surgeon$dispatch("1427973615", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.D = i10;
        }
    }

    public final void H(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548738834")) {
            iSurgeon.surgeon$dispatch("-548738834", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.B = f10;
        }
    }

    public final void I(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-547815313")) {
            iSurgeon.surgeon$dispatch("-547815313", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.C = f10;
        }
    }

    public final void J(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265891935")) {
            iSurgeon.surgeon$dispatch("265891935", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.E = f10;
        }
    }

    public final void K(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1341596096")) {
            iSurgeon.surgeon$dispatch("1341596096", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    public final void L(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1165965582")) {
            iSurgeon.surgeon$dispatch("1165965582", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.A = i10;
        }
    }

    public final void M(RichText richText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790548461")) {
            iSurgeon.surgeon$dispatch("1790548461", new Object[]{this, richText});
        } else {
            this.f13311s = null;
            this.f13294b = richText;
        }
    }

    public final void N(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1062680574")) {
            iSurgeon.surgeon$dispatch("-1062680574", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13313u = i10;
        }
    }

    public final void O(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1971755731")) {
            iSurgeon.surgeon$dispatch("-1971755731", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.K = i10;
        }
    }

    public final void P(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1469268066")) {
            iSurgeon.surgeon$dispatch("-1469268066", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13312t = i10;
        }
    }

    public final void Q(Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1510695621")) {
            iSurgeon.surgeon$dispatch("-1510695621", new Object[]{this, num});
        }
    }

    public final void R(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "305362453")) {
            iSurgeon.surgeon$dispatch("305362453", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13318z = i10;
        }
    }

    public final void a(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1595692724")) {
            iSurgeon.surgeon$dispatch("1595692724", new Object[]{this, canvas});
            return;
        }
        this.f13296d = c();
        canvas.save();
        float f10 = this.f13296d;
        float f11 = this.f13317y;
        canvas.translate(f10 + f11, this.f13297e + this.f13307o + f11);
        Layout layout = this.f13295c;
        if (layout != null) {
            layout.draw(canvas);
        }
        canvas.restore();
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2103180287") ? ((Integer) iSurgeon.surgeon$dispatch("-2103180287", new Object[]{this})).intValue() : this.T;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1143271994") ? ((Integer) iSurgeon.surgeon$dispatch("-1143271994", new Object[]{this})).intValue() : this.f13303k;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "60090535") ? ((Integer) iSurgeon.surgeon$dispatch("60090535", new Object[]{this})).intValue() : this.f13304l;
    }

    @Nullable
    public final <T> T[] e(int i10, int i11, Class<T> cls) {
        CharSequence charSequence;
        Layout layout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-283911364")) {
            return (T[]) ((Object[]) iSurgeon.surgeon$dispatch("-283911364", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), cls}));
        }
        if (this.f13294b == null) {
            return null;
        }
        if ((this.P instanceof Spannable) && (charSequence = this.f13298f) != null && this.I == 3) {
            int length = charSequence.length() - this.P.length();
            int length2 = this.f13298f.length();
            if (i10 >= length && i11 <= length2 && (layout = this.f13295c) != null && this.T > layout.getLineCount()) {
                CharSequence charSequence2 = this.P;
                return (T[]) ((Spannable) charSequence2).getSpans(0, charSequence2.length(), cls);
            }
        }
        CharSequence charSequenceRenderText = this.f13294b.renderText();
        if (charSequenceRenderText instanceof Spannable) {
            return (T[]) ((Spannable) charSequenceRenderText).getSpans(i10, i11, cls);
        }
        return null;
    }

    public final int f(float f10, float f11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1814195897")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1814195897", new Object[]{this, Float.valueOf(f10), Float.valueOf(f11)})).intValue();
        }
        int i10 = (int) f10;
        int i11 = (int) f11;
        Layout layout = this.f13295c;
        if (layout == null) {
            return -1;
        }
        int i12 = i10 - this.f13303k;
        int lineForVertical = layout.getLineForVertical(i11 - this.f13307o);
        int offsetForHorizontal = this.f13295c.getOffsetForHorizontal(lineForVertical, i12);
        int i13 = this.f13295c.getPrimaryHorizontal(offsetForHorizontal) < f10 ? offsetForHorizontal + 1 : offsetForHorizontal - 1;
        int lineStart = this.f13295c.getLineStart(lineForVertical);
        int lineEnd = this.f13295c.getLineEnd(lineForVertical);
        if (i13 < lineStart) {
            return lineStart;
        }
        return i13 > lineEnd ? lineEnd : i13;
    }

    public final boolean g() {
        Layout layout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2087139507")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2087139507", new Object[]{this})).booleanValue();
        }
        return (this.P.equals("…") || (layout = this.f13295c) == null || this.T <= layout.getLineCount()) ? false : true;
    }

    public final Layout h(int i10, CharSequence charSequence, boolean z10) {
        u1.i iVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1999134699")) {
            return (Layout) iSurgeon.surgeon$dispatch("1999134699", new Object[]{this, Integer.valueOf(i10), charSequence, Boolean.valueOf(z10)});
        }
        int i11 = i10 < 0 ? 0 : i10;
        boolean z11 = this.f13309q >= 0.0f;
        float f10 = this.f13312t;
        float fDescent = this.f13299g.descent() - this.f13299g.ascent();
        boolean z12 = this.M >= fDescent;
        ISurgeon iSurgeon2 = $surgeonFlag;
        this.f13307o = InstrumentAPI.support(iSurgeon2, "-768217714") ? ((Integer) iSurgeon2.surgeon$dispatch("-768217714", new Object[]{this})).intValue() : this.f13305m;
        ISurgeon iSurgeon3 = $surgeonFlag;
        this.f13308p = InstrumentAPI.support(iSurgeon3, "1577866210") ? ((Integer) iSurgeon3.surgeon$dispatch("1577866210", new Object[]{this})).intValue() : this.f13306n;
        if (z10) {
            if (z11 && !z12) {
                float f11 = this.f13309q - (fDescent - f10);
                this.Q = f11;
                this.Q = Math.max(f11, 0.0f);
                this.R = false;
            }
            if (z12) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                this.f13307o = InstrumentAPI.support(iSurgeon4, "-768217714") ? ((Integer) iSurgeon4.surgeon$dispatch("-768217714", new Object[]{this})).intValue() : this.f13305m;
                ISurgeon iSurgeon5 = $surgeonFlag;
                this.f13308p = InstrumentAPI.support(iSurgeon5, "1577866210") ? ((Integer) iSurgeon5.surgeon$dispatch("1577866210", new Object[]{this})).intValue() : this.f13306n;
                this.Q = 0.0f;
                this.R = false;
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "613258099")) {
            iVar = (u1.i) iSurgeon6.surgeon$dispatch("613258099", new Object[]{this});
        } else {
            ISurgeon iSurgeon7 = $surgeonFlag;
            iVar = (InstrumentAPI.support(iSurgeon7, "1929535977") ? ((Integer) iSurgeon7.surgeon$dispatch("1929535977", new Object[]{this})).intValue() : this.f13310r) == 1 ? u1.j.f16302b : u1.j.f16301a;
        }
        return l.b(charSequence, charSequence.length(), this.f13299g, i11, this.f13302j, this.Q, this.R, this.f13301i, i11, this.H, iVar);
    }

    public final a i(int i10, int i11) {
        int iIntValue;
        Typeface typefaceDefaultFromStyle;
        TextUtils.TruncateAt truncateAt;
        Layout.Alignment alignment;
        Context contextP;
        int i12;
        int size;
        boolean z10;
        CharSequence charSequenceSubSequence;
        int i13;
        float f10;
        Iterator<g6.b> it;
        int i14;
        boolean z11;
        boolean zBooleanValue;
        int i15;
        float fFloatValue;
        CharSequence charSequence;
        int spacingAdd;
        boolean z12;
        int i16;
        int i17;
        Class<Object> cls = Object.class;
        int i18 = 0;
        int i19 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2099589244")) {
            return (a) iSurgeon.surgeon$dispatch("-2099589244", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-220535784")) {
            iSurgeon2.surgeon$dispatch("-220535784", new Object[]{this});
        } else {
            RichText richText = this.f13294b;
            if (richText != null) {
                CharSequence charSequenceRenderText = richText.renderText();
                if (!charSequenceRenderText.equals(this.f13311s)) {
                    this.f13311s = charSequenceRenderText;
                }
            }
            if (this.f13311s != null) {
                if (this.f13299g == null) {
                    this.f13299g = new TextPaint();
                }
                if (this.f13300h == null) {
                    this.f13300h = new Paint();
                }
                this.f13299g.setAntiAlias(true);
                int i20 = this.f13312t;
                if (i20 >= 0) {
                    this.f13299g.setTextSize(i20);
                }
                this.f13299g.setColor(this.f13313u);
                TextPaint textPaint = this.f13299g;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1681170402")) {
                    typefaceDefaultFromStyle = (Typeface) iSurgeon3.surgeon$dispatch("-1681170402", new Object[]{this});
                } else {
                    x xVarE = com.ahe.android.hybridengine.j.e();
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-690308342")) {
                        iIntValue = ((Integer) iSurgeon4.surgeon$dispatch("-690308342", new Object[]{this})).intValue();
                    } else {
                        boolean z13 = this.f13314v;
                        if (z13 && this.f13315w) {
                            iIntValue = 3;
                        } else if (z13) {
                            iIntValue = 1;
                        } else {
                            iIntValue = this.f13315w ? 2 : 0;
                        }
                    }
                    if (xVarE == null || (typefaceDefaultFromStyle = xVarE.a(iIntValue)) == null) {
                        if (this.f13316x != null) {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            typefaceDefaultFromStyle = Typeface.createFromAsset((InstrumentAPI.support(iSurgeon5, "855410292") ? (Context) iSurgeon5.surgeon$dispatch("855410292", new Object[]{this}) : this.f13293a).getAssets(), this.f13316x);
                        } else {
                            typefaceDefaultFromStyle = Typeface.defaultFromStyle(iIntValue);
                        }
                    }
                }
                textPaint.setTypeface(typefaceDefaultFromStyle);
                int i21 = this.I;
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-937578085")) {
                    truncateAt = (TextUtils.TruncateAt) iSurgeon6.surgeon$dispatch("-937578085", new Object[]{this, Integer.valueOf(i21)});
                } else if (i21 == 1) {
                    truncateAt = TextUtils.TruncateAt.START;
                } else if (i21 != 2) {
                    truncateAt = i21 != 3 ? null : TextUtils.TruncateAt.END;
                } else {
                    truncateAt = TextUtils.TruncateAt.MIDDLE;
                }
                this.f13301i = truncateAt;
                int i22 = this.K;
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-164879711")) {
                    alignment = (Layout.Alignment) iSurgeon7.surgeon$dispatch("-164879711", new Object[]{this, Integer.valueOf(i22)});
                } else if (i22 != 1) {
                    alignment = i22 != 2 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                } else {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                }
                this.f13302j = alignment;
                TextPaint textPaint2 = this.f13299g;
                textPaint2.bgColor = 0;
                float f11 = this.E;
                if (f11 != 0.0f && (i12 = this.D) != 0) {
                    textPaint2.setShadowLayer(f11, this.B, this.C, i12);
                }
                if (this.N >= 0.0f && (contextP = AHEngine.p()) != null) {
                    TextPaint textPaint3 = this.f13299g;
                    textPaint3.setLetterSpacing(this.N / o6.d.n(textPaint3.getTextSize(), contextP));
                }
                if (this.J > 0) {
                    SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(this.f13311s);
                    spannableStringBuilderValueOf.setSpan(new LeadingMarginSpan.Standard(this.J, 0), 0, spannableStringBuilderValueOf.length(), 33);
                    this.f13311s = spannableStringBuilderValueOf;
                }
                if (this.f13318z == 1) {
                    this.f13299g.setUnderlineText(true);
                }
                if (this.A == 1) {
                    this.f13299g.setStrikeThruText(true);
                }
            }
        }
        CharSequence charSequenceValueOf = this.f13311s;
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            size = View.MeasureSpec.getSize(i10);
        } else {
            size = View.MeasureSpec.getSize(i10);
            if (charSequenceValueOf != null) {
                size = Math.min(Math.min((this.f13317y * 2) + d() + c() + ((int) Math.ceil(Layout.getDesiredWidth(charSequenceValueOf, 0, charSequenceValueOf.length(), this.f13299g))), size), this.F);
            }
        }
        if (size != 0 && this.I == 4 && !TextUtils.isEmpty(charSequenceValueOf)) {
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "-1313337979")) {
                iSurgeon8.surgeon$dispatch("-1313337979", new Object[]{this, Integer.valueOf(size), charSequenceValueOf});
            } else {
                float fMeasureText = this.f13299g.measureText("…");
                int iC = ((size - c()) - d()) - (this.f13317y * 2);
                float f12 = iC;
                float f13 = f12 + fMeasureText;
                int[] iArr = new int[1];
                iArr[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int length = 0;
                int i23 = 0;
                int length2 = 0;
                while (i23 < this.H) {
                    i23 += i19;
                    iArr[i18] = i18;
                    CharSequence charSequenceSubSequence2 = charSequenceValueOf.subSequence(length, charSequenceValueOf.length());
                    Spanned spanned = (Spanned) TextUtils.ellipsize(charSequenceSubSequence2, this.f13299g, f13, TextUtils.TruncateAt.END, false, new e(iArr, charSequenceSubSequence2)).subSequence(i18, iArr[i18]);
                    length2 = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) spanned.toString());
                    int length3 = spanned.length();
                    ISurgeon iSurgeon9 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon9, "1118567192")) {
                        Integer numValueOf = Integer.valueOf(i18);
                        Integer numValueOf2 = Integer.valueOf(length3);
                        Integer numValueOf3 = Integer.valueOf(length2);
                        Object[] objArr = new Object[6];
                        objArr[i18] = spanned;
                        objArr[1] = numValueOf;
                        objArr[2] = numValueOf2;
                        objArr[3] = cls;
                        objArr[4] = spannableStringBuilder;
                        objArr[5] = numValueOf3;
                        iSurgeon9.surgeon$dispatch("1118567192", objArr);
                    } else {
                        Object[] spans = spanned.getSpans(i18, length3, cls);
                        int i24 = 0;
                        while (i24 < spans.length) {
                            int spanStart = spanned.getSpanStart(spans[i24]);
                            int spanEnd = spanned.getSpanEnd(spans[i24]);
                            Class<Object> cls2 = cls;
                            int spanFlags = spanned.getSpanFlags(spans[i24]);
                            if (spanStart < 0) {
                                spanStart = 0;
                            }
                            if (spanEnd > length3) {
                                spanEnd = length3;
                            }
                            int i25 = length;
                            int spanStart2 = spannableStringBuilder.getSpanStart(spans[i24]);
                            Object[] objArr2 = spans;
                            int spanEnd2 = spannableStringBuilder.getSpanEnd(objArr2[i24]);
                            int iMin = spanStart + length2;
                            int iMax = spanEnd + length2;
                            if (spanStart2 >= 0) {
                                iMin = Math.min(spanStart2, iMin);
                            }
                            if (spanEnd2 >= 0) {
                                iMax = Math.max(spanEnd2, iMax);
                            }
                            spannableStringBuilder.setSpan(objArr2[i24], iMin, iMax, spanFlags);
                            i24++;
                            length = i25;
                            cls = cls2;
                            spans = objArr2;
                        }
                    }
                    Class<Object> cls3 = cls;
                    int i26 = length;
                    spannableStringBuilder.append((CharSequence) "\n");
                    length = spanned.length() + i26;
                    if (length == charSequenceValueOf.length()) {
                        break;
                    }
                    cls = cls3;
                    i18 = 0;
                    i19 = 1;
                }
                int i27 = length2;
                SpannableStringBuilder spannableStringBuilderDelete = spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                float desiredWidth = Layout.getDesiredWidth(spannableStringBuilderDelete, i27, spannableStringBuilderDelete.length(), this.f13299g);
                int i28 = 0;
                while (desiredWidth > f12) {
                    i28++;
                    desiredWidth = Layout.getDesiredWidth(spannableStringBuilderDelete, i27, spannableStringBuilderDelete.length() - i28, this.f13299g);
                }
                if (i28 > 0) {
                    spannableStringBuilderDelete = spannableStringBuilderDelete.delete(spannableStringBuilderDelete.length() - i28, spannableStringBuilderDelete.length());
                }
                this.f13295c = h(iC, spannableStringBuilderDelete, true);
            }
        } else if (size != 0 && !TextUtils.isEmpty(charSequenceValueOf)) {
            int iC2 = ((size - c()) - d()) - (this.f13317y * 2);
            boolean z14 = (this.f13298f == null || this.f13294b.renderText().equals(charSequenceValueOf)) ? false : true;
            Layout layout = this.f13295c;
            if (layout == null) {
                this.f13295c = h(iC2, charSequenceValueOf, true);
            } else if (layout.getWidth() > iC2 || z14 || this.S) {
                this.f13295c = h(iC2, charSequenceValueOf, true);
                this.S = false;
            } else if (this.f13295c.getWidth() < iC2) {
                this.f13295c.increaseWidthTo(size);
            }
            this.T = this.f13295c.getLineCount();
            if (this.f13295c.getLineCount() > this.H) {
                ISurgeon iSurgeon10 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon10, "-131895217")) {
                    charSequenceSubSequence = (CharSequence) iSurgeon10.surgeon$dispatch("-131895217", new Object[]{this, charSequenceValueOf});
                } else {
                    int lineEnd = this.f13295c.getLineEnd(this.H - 1);
                    try {
                        TextUtils.TruncateAt truncateAt2 = this.f13301i;
                        if (truncateAt2 == null || truncateAt2 != TextUtils.TruncateAt.END || charSequenceValueOf.length() == 1) {
                            z10 = false;
                            z10 = false;
                            try {
                                charSequenceSubSequence = charSequenceValueOf.subSequence(0, lineEnd);
                            } catch (Exception e10) {
                                e = e10;
                                CharSequence charSequenceSubSequence3 = charSequenceValueOf.subSequence(z10 ? 1 : 0, lineEnd);
                                e.printStackTrace();
                                charSequenceSubSequence = charSequenceSubSequence3;
                            }
                        } else {
                            CharSequence charSequence2 = this.P;
                            float width = this.f13295c.getWidth() - (charSequence2 instanceof Spannable ? Layout.getDesiredWidth(charSequence2, 0, charSequence2.length(), this.f13299g) : this.f13299g.measureText(charSequence2, 0, charSequence2.length()));
                            int lineStart = this.f13295c.getLineStart(this.H - 1);
                            Iterator<g6.b> itDescendingIterator = this.f13294b.descendingIterator();
                            int length4 = this.f13294b.originText().length();
                            TextPaint textPaint4 = new TextPaint();
                            textPaint4.setLetterSpacing(this.f13299g.getLetterSpacing());
                            float fMin = Math.min(Math.max(0.0f, this.f13295c.getLineWidth(this.H - 1)), this.f13295c.getWidth());
                            int length5 = 0;
                            g6.g gVar = null;
                            while (true) {
                                if (itDescendingIterator.hasNext()) {
                                    g6.b next = itDescendingIterator.next();
                                    int iMax2 = Math.max(length4 - next.getText().length(), lineStart);
                                    if (length4 > lineEnd) {
                                        int lineForOffset = this.f13295c.getLineForOffset(length4);
                                        f10 = width;
                                        it = itDescendingIterator;
                                        int lineForOffset2 = this.f13295c.getLineForOffset(length4 - next.getText().length());
                                        if (lineForOffset > this.H - 1 && it.hasNext() && lineForOffset2 > this.H - 1) {
                                            length4 -= next.getText().length();
                                        } else if (!(next instanceof g6.a)) {
                                            i14 = lineEnd;
                                        }
                                        width = f10;
                                        itDescendingIterator = it;
                                    } else {
                                        f10 = width;
                                        it = itDescendingIterator;
                                        i14 = length4;
                                    }
                                    if (iMax2 >= lineStart) {
                                        if (next instanceof g6.g) {
                                            gVar = (g6.g) next;
                                            textPaint4.setTextSize(gVar.d() == 0 ? this.f13312t : gVar.d());
                                            int i29 = i14 - 1;
                                            boolean z15 = charSequenceValueOf.charAt(i29) == ' ';
                                            while (true) {
                                                if (i29 < iMax2) {
                                                    i13 = lineStart;
                                                    break;
                                                }
                                                i13 = lineStart;
                                                if (charSequenceValueOf.charAt(i29) != ' ' || !z15) {
                                                    break;
                                                }
                                                i29--;
                                                lineStart = i13;
                                            }
                                            int i30 = i29 + 1;
                                            ISurgeon iSurgeon11 = $surgeonFlag;
                                            int i31 = InstrumentAPI.support(iSurgeon11, "-839216641") ? ((Boolean) iSurgeon11.surgeon$dispatch("-839216641", new Object[]{this})).booleanValue() : this.O ? i30 : i29;
                                            while (true) {
                                                if (i31 < iMax2) {
                                                    z11 = false;
                                                    break;
                                                }
                                                fMin -= textPaint4.measureText(charSequenceValueOf, i31, i30);
                                                if (fMin < f10) {
                                                    char cCharAt = charSequenceValueOf.charAt(i31);
                                                    ISurgeon iSurgeon12 = $surgeonFlag;
                                                    if (InstrumentAPI.support(iSurgeon12, "-310272606")) {
                                                        zBooleanValue = ((Boolean) iSurgeon12.surgeon$dispatch("-310272606", new Object[]{this, Character.valueOf(cCharAt)})).booleanValue();
                                                    } else {
                                                        zBooleanValue = cCharAt >= 9728 && cCharAt <= 10239;
                                                    }
                                                    if (!zBooleanValue && (i15 = i31 - 1) >= iMax2) {
                                                        String string = charSequenceValueOf.subSequence(i15, i31 + 1).toString();
                                                        ISurgeon iSurgeon13 = $surgeonFlag;
                                                        if (InstrumentAPI.support(iSurgeon13, "-2003030323") ? ((Boolean) iSurgeon13.surgeon$dispatch("-2003030323", new Object[]{this, string})).booleanValue() : Pattern.compile("[🀀-🏿]|[🐀-\u1f7ff]").matcher(string).find()) {
                                                            i31--;
                                                        }
                                                    }
                                                    length5 = i31;
                                                    z11 = true;
                                                    break;
                                                }
                                                i31--;
                                            }
                                            if (z11) {
                                                break;
                                            }
                                            fMin = fMin;
                                            length4 -= next.getText().length();
                                            width = f10;
                                            lineStart = i13;
                                            itDescendingIterator = it;
                                        } else {
                                            i13 = lineStart;
                                            length4 = length4;
                                            if (next instanceof g6.a) {
                                                g6.a aVar = (g6.a) next;
                                                fMin -= aVar.d();
                                                if (fMin < f10) {
                                                    length5 = i14 - aVar.getText().length();
                                                    break;
                                                }
                                            }
                                            length4 -= next.getText().length();
                                            width = f10;
                                            lineStart = i13;
                                            itDescendingIterator = it;
                                        }
                                    }
                                }
                                i13 = lineStart;
                                break;
                            }
                            int i32 = length5 == 0 ? i13 : length5;
                            CharSequence charSequence3 = this.P;
                            if (!(charSequence3 instanceof Spannable) && gVar != null && gVar.c() != null) {
                                SpannableString spannableString = new SpannableString(charSequence3);
                                spannableString.setSpan(new ForegroundColorSpan(gVar.c().intValue()), 0, charSequence3.length(), 33);
                                charSequence3 = spannableString;
                            }
                            charSequenceSubSequence = TextUtils.concat(charSequenceValueOf.subSequence(0, i32), charSequence3);
                        }
                    } catch (Exception e11) {
                        e = e11;
                        z10 = false;
                    }
                    charSequenceValueOf = SpannableStringBuilder.valueOf(charSequenceSubSequence);
                    this.f13295c = h(iC2, charSequenceValueOf, z10);
                }
                z10 = false;
                charSequenceValueOf = SpannableStringBuilder.valueOf(charSequenceSubSequence);
                this.f13295c = h(iC2, charSequenceValueOf, z10);
            } else {
                CharSequence charSequence4 = this.f13298f;
                if (charSequence4 != null) {
                    charSequenceValueOf = charSequence4;
                }
            }
        }
        if (this.f13295c == null || charSequenceValueOf == null) {
            return new a(size, 0);
        }
        int mode = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824) {
            size2 = !TextUtils.isEmpty(charSequenceValueOf) ? Math.min(Math.min((this.f13317y * 2) + this.f13295c.getHeight() + this.f13308p + this.f13307o, size2), this.G) : 0;
        }
        ISurgeon iSurgeon14 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon14, "2073663540")) {
            fFloatValue = ((Float) iSurgeon14.surgeon$dispatch("2073663540", new Object[]{this, Integer.valueOf(size2), Integer.valueOf(mode)})).floatValue();
        } else {
            Layout layout2 = this.f13295c;
            int height = layout2 != null ? layout2.getHeight() : 0;
            int i33 = ((size2 - this.f13307o) - this.f13308p) - (this.f13317y * 2);
            fFloatValue = (height <= 0 || i33 <= 0 || height >= i33 || mode != 1073741824) ? 0.0f : (i33 - height) >> 1;
        }
        this.f13297e = fFloatValue;
        ISurgeon iSurgeon15 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon15, "2023177543")) {
            charSequence = (CharSequence) iSurgeon15.surgeon$dispatch("2023177543", new Object[]{this, charSequenceValueOf, Integer.valueOf(size)});
        } else {
            SpannableStringBuilder spannableStringBuilderValueOf2 = SpannableStringBuilder.valueOf(charSequenceValueOf);
            boolean z16 = spannableStringBuilderValueOf2.length() < this.f13311s.length() && this.f13301i == TextUtils.TruncateAt.END;
            int length6 = spannableStringBuilderValueOf2.length() - (z16 ? this.P.length() : 0);
            int i34 = 0;
            int length7 = 0;
            while (i34 < this.f13294b.size()) {
                int lineForOffset3 = this.f13295c.getLineForOffset(length7);
                g6.b bVar = this.f13294b.get(i34);
                if (bVar instanceof g6.g) {
                    if (length7 >= length6) {
                        break;
                    }
                    int iMin2 = Math.min(((g6.g) bVar).getText().length() + length7, length6);
                    int lineForOffset4 = this.f13295c.getLineForOffset(iMin2 - 1);
                    int i35 = lineForOffset3;
                    while (i35 <= lineForOffset4) {
                        if (this.L == 3) {
                            z12 = z16;
                            i16 = length6;
                            spannableStringBuilderValueOf2.setSpan(new h6.j(), Math.max(length7, this.f13295c.getLineStart(i35)), Math.min(iMin2, this.f13295c.getLineEnd(i35)), 33);
                            i17 = i34;
                        } else {
                            z12 = z16;
                            i16 = length6;
                            int lineTop = this.f13295c.getLineTop(i35) - this.f13295c.getLineBaseline(i35);
                            int lineBottom = this.f13295c.getLineBottom(i35) - this.f13295c.getLineBaseline(i35);
                            if (i35 == this.f13295c.getLineCount() - 1) {
                                lineBottom = (int) (this.f13295c.getSpacingAdd() + lineBottom);
                            }
                            int i36 = this.L;
                            if (i36 == 1) {
                                i17 = i34;
                                spannableStringBuilderValueOf2.setSpan(new h6.i(lineTop, lineBottom, ((int) this.f13295c.getSpacingAdd()) / 2), Math.max(length7, this.f13295c.getLineStart(i35)), Math.min(iMin2, this.f13295c.getLineEnd(i35)), 33);
                            } else {
                                i17 = i34;
                                if (i36 == 2) {
                                    spannableStringBuilderValueOf2.setSpan(new h6.k(lineTop, lineBottom), Math.max(length7, this.f13295c.getLineStart(i35)), Math.min(iMin2, this.f13295c.getLineEnd(i35)), 33);
                                } else {
                                    spannableStringBuilderValueOf2.setSpan(new h6.h(lineTop, lineBottom), Math.max(length7, this.f13295c.getLineStart(i35)), Math.min(iMin2, this.f13295c.getLineEnd(i35)), 33);
                                }
                            }
                        }
                        i35++;
                        z16 = z12;
                        length6 = i16;
                        i34 = i17;
                    }
                }
                boolean z17 = z16;
                int i37 = length6;
                int i38 = i34;
                if (bVar instanceof g6.a) {
                    g6.a aVar2 = (g6.a) bVar;
                    int lineBottom2 = this.f13295c.getLineBottom(lineForOffset3) - this.f13295c.getLineTop(lineForOffset3);
                    if (this.L == 1) {
                        spacingAdd = ((lineBottom2 - aVar2.c()) >> 1) + ((int) (this.f13295c.getSpacingAdd() / 2.0f));
                        if (lineForOffset3 == this.f13295c.getLineCount() - 1) {
                            spacingAdd = (int) (spacingAdd - (this.f13295c.getSpacingAdd() / 2.0f));
                        }
                    } else {
                        spacingAdd = 0;
                    }
                    if (this.L == 2) {
                        spacingAdd = lineBottom2 - aVar2.c();
                    }
                    int i39 = this.L;
                    if (i39 == 0 || i39 == 3) {
                        spacingAdd = (int) this.f13295c.getSpacingAdd();
                    }
                    aVar2.f(-spacingAdd);
                }
                length7 += bVar.getText().length();
                i34 = i38 + 1;
                z16 = z17;
                length6 = i37;
            }
            if (z16) {
                if (this.L == 3) {
                    spannableStringBuilderValueOf2.setSpan(new h6.j(), Math.max(spannableStringBuilderValueOf2.length() - this.P.length(), 0), spannableStringBuilderValueOf2.length(), 33);
                } else {
                    int lineCount = this.f13295c.getLineCount() - 1;
                    int lineTop2 = this.f13295c.getLineTop(lineCount) - this.f13295c.getLineBaseline(lineCount);
                    int lineBottom3 = (this.f13295c.getLineBottom(lineCount) - this.f13295c.getLineBaseline(lineCount)) + ((int) this.f13295c.getSpacingAdd());
                    int i40 = this.L;
                    if (i40 == 1 || i40 == 2) {
                        spannableStringBuilderValueOf2.setSpan(new h6.k(lineTop2, lineBottom3), Math.max(spannableStringBuilderValueOf2.length() - this.P.length(), 0), spannableStringBuilderValueOf2.length(), 33);
                    } else {
                        spannableStringBuilderValueOf2.setSpan(new h6.h(lineTop2, lineBottom3), Math.max(spannableStringBuilderValueOf2.length() - this.P.length(), 0), spannableStringBuilderValueOf2.length(), 33);
                    }
                }
            }
            if (charSequenceValueOf instanceof SpannableStringBuilder) {
                charSequence = null;
            } else {
                this.f13295c = h(((size - c()) - d()) - (this.f13317y * 2), spannableStringBuilderValueOf2, false);
                charSequence = spannableStringBuilderValueOf2;
            }
        }
        if (charSequence != null) {
            charSequenceValueOf = charSequence;
        }
        this.f13298f = charSequenceValueOf;
        return new a(size, size2);
    }

    public final void j(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1766341557")) {
            iSurgeon.surgeon$dispatch("1766341557", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.L = i10;
        }
    }

    public final void k(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-890185629")) {
            iSurgeon.surgeon$dispatch("-890185629", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    public final void l(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372319046")) {
            iSurgeon.surgeon$dispatch("1372319046", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13317y = Math.max(i10, 0);
        }
    }

    public final void m(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "497199936")) {
            iSurgeon.surgeon$dispatch("497199936", new Object[]{this, context});
        } else {
            this.f13293a = context;
        }
    }

    public final void n(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2027161961")) {
            iSurgeon.surgeon$dispatch("-2027161961", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    public final void o(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008110041")) {
            iSurgeon.surgeon$dispatch("1008110041", new Object[]{this, charSequence});
        } else {
            this.P = charSequence;
            this.S = true;
        }
    }

    public final void p(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557107649")) {
            iSurgeon.surgeon$dispatch("1557107649", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.O = z10;
        }
    }

    public final void q(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1896691748")) {
            iSurgeon.surgeon$dispatch("-1896691748", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.J = i10;
        }
    }

    public final void r(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-802087250")) {
            iSurgeon.surgeon$dispatch("-802087250", new Object[]{this, str});
        } else {
            this.f13316x = str;
        }
    }

    public final void s(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-350358672")) {
            iSurgeon.surgeon$dispatch("-350358672", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f13314v = z10;
        }
    }

    public final void t(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-826967397")) {
            iSurgeon.surgeon$dispatch("-826967397", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f13315w = z10;
        }
    }

    public final void u(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "999231297")) {
            iSurgeon.surgeon$dispatch("999231297", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13310r = i10;
        }
    }

    public final void v(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1665747642")) {
            iSurgeon.surgeon$dispatch("-1665747642", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.N = f10;
            this.S = true;
        }
    }

    public final void w(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1631793274")) {
            iSurgeon.surgeon$dispatch("1631793274", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.I = i10;
        }
    }

    public final void x(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "137658568")) {
            iSurgeon.surgeon$dispatch("137658568", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.M = f10;
        }
    }

    public final void y(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809325512")) {
            iSurgeon.surgeon$dispatch("-809325512", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f13309q = f10;
        }
    }

    public final void z(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294491383")) {
            iSurgeon.surgeon$dispatch("1294491383", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.G = i10;
            this.S = true;
        }
    }
}
