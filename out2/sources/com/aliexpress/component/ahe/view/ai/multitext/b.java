package com.aliexpress.component.ahe.view.ai.multitext;

import android.graphics.Canvas;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import f6.l;
import h6.k;
import java.util.ArrayList;
import java.util.Iterator;
import u1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final MultiTextNode a;
    public final ArrayList b;
    public TextPaint c;
    public TextUtils.TruncateAt d;
    public Layout.Alignment e;
    public CharSequence f;
    public CharSequence g;
    public CharSequence h;
    public StaticLayout i;

    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063 A[SYNTHETIC] */
    public b(@NonNull MultiTextNode multiTextNode) {
        this.a = multiTextNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-799632126")) {
            iSurgeon.surgeon$dispatch("-799632126", new Object[]{this});
            return;
        }
        if (multiTextNode.getChildrenCount() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < multiTextNode.getChildrenCount(); i++) {
            AHEWidgetNode childAt = multiTextNode.getChildAt(i);
            if (childAt.getVisibility() != 2) {
                if (childAt instanceof MultiTextFragmentNode) {
                    MultiTextFragmentNode multiTextFragmentNode = (MultiTextFragmentNode) childAt;
                    int childrenCount = multiTextFragmentNode.getChildrenCount();
                    if (childrenCount != 0) {
                        for (int i2 = 0; i2 < childrenCount; i2++) {
                            g childAt2 = multiTextFragmentNode.getChildAt(i2);
                            if (childAt2.getVisibility() != 2) {
                                arrayList.add(childAt2);
                            }
                        }
                        if (childAt instanceof g) {
                            arrayList.add((g) childAt);
                        }
                    }
                } else if (childAt instanceof g) {
                    arrayList.add((g) childAt);
                }
            }
        }
        this.b = arrayList;
    }

    public final void a() {
        ArrayList arrayList = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632248592")) {
            iSurgeon.surgeon$dispatch("1632248592", new Object[]{this});
            return;
        }
        if (arrayList == null) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                AHEWidgetNode aHEWidgetNode = (g) arrayList.get(i);
                if (aHEWidgetNode instanceof AHEWidgetNode) {
                    AHEWidgetNode aHEWidgetNode2 = aHEWidgetNode;
                    if (m4.a.w(aHEWidgetNode2)) {
                        AHEWidgetNode referenceNode = !aHEWidgetNode2.isFlatten() ? aHEWidgetNode2.getReferenceNode() : aHEWidgetNode2;
                        if (referenceNode != null) {
                            referenceNode.bindEvent(aHEWidgetNode2.getAHERuntimeContext().q());
                        }
                    }
                }
            } catch (Exception e) {
                n4.a.b(e);
                return;
            }
        }
    }

    public final int b(int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1130155135")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1130155135", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)})).intValue();
        }
        int lineBottom = this.i.getLineBottom(i) - this.i.getLineTop(i);
        if (i3 != 1) {
            return i3 == 0 ? lineBottom - i2 : (int) this.i.getSpacingAdd();
        }
        int spacingAdd = ((lineBottom - i2) >> 1) + ((int) (this.i.getSpacingAdd() / 2.0f));
        return i == this.i.getLineCount() - 1 ? (int) (spacingAdd - (this.i.getSpacingAdd() / 2.0f)) : spacingAdd;
    }

    public final void c(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "467180524")) {
            iSurgeon.surgeon$dispatch("467180524", new Object[]{this, canvas});
            return;
        }
        MultiTextNode multiTextNode = this.a;
        int paddingLeftWithDirection = multiTextNode.getPaddingLeftWithDirection();
        canvas.save();
        canvas.translate(d() + paddingLeftWithDirection, d() + multiTextNode.getPaddingTop());
        StaticLayout staticLayout = this.i;
        if (staticLayout != null) {
            staticLayout.draw(canvas);
        }
        canvas.restore();
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206750964")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-206750964", new Object[]{this})).intValue();
        }
        int borderWidth = this.a.getBorderWidth();
        if (borderWidth < 0) {
            return 0;
        }
        return borderWidth;
    }

    @Nullable
    public final <T> T[] e(int i, int i2, Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567193716")) {
            return (T[]) ((Object[]) iSurgeon.surgeon$dispatch("567193716", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), cls}));
        }
        CharSequence charSequence = this.g;
        if (charSequence instanceof Spannable) {
            return (T[]) ((Spannable) charSequence).getSpans(i, i2, cls);
        }
        return null;
    }

    public final int f(float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2009374591")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2009374591", new Object[]{this, Float.valueOf(f), Float.valueOf(f2)})).intValue();
        }
        int i = (int) f;
        int i2 = (int) f2;
        if (this.i == null) {
            return -1;
        }
        MultiTextNode multiTextNode = this.a;
        int paddingLeft = i - multiTextNode.getPaddingLeft();
        int lineForVertical = this.i.getLineForVertical(i2 - multiTextNode.getPaddingTop());
        int offsetForHorizontal = this.i.getOffsetForHorizontal(lineForVertical, paddingLeft);
        int i3 = this.i.getPrimaryHorizontal(offsetForHorizontal) < f ? offsetForHorizontal + 1 : offsetForHorizontal - 1;
        int lineStart = this.i.getLineStart(lineForVertical);
        int lineEnd = this.i.getLineEnd(lineForVertical);
        if (i3 < lineStart) {
            return lineStart;
        }
        return i3 > lineEnd ? lineEnd : i3;
    }

    public final StaticLayout g(int i, CharSequence charSequence) {
        float f;
        u1.i iVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-713342355")) {
            return (StaticLayout) iSurgeon.surgeon$dispatch("-713342355", new Object[]{this, Integer.valueOf(i), charSequence});
        }
        MultiTextNode multiTextNode = this.a;
        int lineHeight = multiTextNode.getLineHeight();
        if (lineHeight > 0) {
            float fDescent = this.c.descent() - this.c.ascent();
            float textSize = fDescent - this.c.getTextSize();
            float f2 = lineHeight - fDescent;
            f = ((int) ((f2 - textSize) / 2.0f)) + ((int) ((f2 + textSize) / 2.0f));
        } else {
            f = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-792294085")) {
            iVar = (u1.i) iSurgeon2.surgeon$dispatch("-792294085", new Object[]{this});
        } else {
            iVar = multiTextNode.getDirection() == 1 ? j.b : j.a;
        }
        return l.b(charSequence, charSequence.length(), this.c, i, this.e, f, false, this.d, i, multiTextNode.getNumberOfLine(), iVar);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:44:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0105  */
    /* JADX WARN: Code duplicated, block: B:48:0x010f  */
    /* JADX WARN: Code duplicated, block: B:51:0x011a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v36, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v30, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v31, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v33, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v34, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v35, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v36, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r6v37, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v39, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v40, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r8v12, types: [com.alibaba.surgeon.bridge.ISurgeon] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Pair<Integer, Integer> h(int i, int i2) {
        int textAlign;
        ISurgeon iSurgeon;
        Layout.Alignment alignment;
        int textOverflow;
        ISurgeon iSurgeon2;
        ?? spannableStringBuilder;
        int size;
        int i3;
        ArrayList arrayList = this.b;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2117706137")) {
            return (Pair) iSurgeon3.surgeon$dispatch("2117706137", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon4, "-1981887520");
        MultiTextNode multiTextNode = this.a;
        if (zSupport) {
            iSurgeon4.surgeon$dispatch("-1981887520", new Object[]{this});
        } else {
            TextUtils.TruncateAt truncateAt = null;
            if (TextUtils.isEmpty(this.f)) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-2127806767")) {
                    spannableStringBuilder = (CharSequence) iSurgeon5.surgeon$dispatch("-2127806767", new Object[]{this});
                } else if (arrayList == null || arrayList.isEmpty()) {
                    spannableStringBuilder = 0;
                } else {
                    spannableStringBuilder = new SpannableStringBuilder();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        spannableStringBuilder.append(((g) it.next()).toSpanned());
                    }
                }
                if (!TextUtils.isEmpty(spannableStringBuilder)) {
                    this.f = spannableStringBuilder;
                    if (this.c == null) {
                        this.c = new TextPaint();
                    }
                    this.c.setAntiAlias(true);
                    if (multiTextNode.getFontSize() >= 0) {
                        this.c.setTextSize(multiTextNode.getFontSize());
                    }
                    this.c.setColor(multiTextNode.getColor());
                    textAlign = multiTextNode.getTextAlign();
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-2054494759")) {
                        alignment = (Layout.Alignment) iSurgeon.surgeon$dispatch("-2054494759", new Object[]{this, Integer.valueOf(textAlign)});
                    } else if (textAlign != 1) {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    } else if (textAlign != 2) {
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                    } else {
                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    }
                    this.e = alignment;
                    textOverflow = multiTextNode.getTextOverflow();
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "930617555")) {
                        truncateAt = (TextUtils.TruncateAt) iSurgeon2.surgeon$dispatch("930617555", new Object[]{this, Integer.valueOf(textOverflow)});
                    } else if (textOverflow == 1) {
                        truncateAt = TextUtils.TruncateAt.END;
                    }
                    this.d = truncateAt;
                    if (multiTextNode.getDecorationLine() == 1) {
                        this.c.setUnderlineText(true);
                    }
                    if (multiTextNode.getDecorationLine() == 2) {
                        this.c.setStrikeThruText(true);
                    }
                    this.c.setTypeface(bc0.j.a.a(AHEngine.p(), multiTextNode.getTextStyle(), multiTextNode.getFontFamily()));
                }
            } else {
                if (this.c == null) {
                    this.c = new TextPaint();
                }
                this.c.setAntiAlias(true);
                if (multiTextNode.getFontSize() >= 0) {
                    this.c.setTextSize(multiTextNode.getFontSize());
                }
                this.c.setColor(multiTextNode.getColor());
                textAlign = multiTextNode.getTextAlign();
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2054494759")) {
                    alignment = (Layout.Alignment) iSurgeon.surgeon$dispatch("-2054494759", new Object[]{this, Integer.valueOf(textAlign)});
                } else if (textAlign != 1) {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                } else if (textAlign != 2) {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                } else {
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                }
                this.e = alignment;
                textOverflow = multiTextNode.getTextOverflow();
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "930617555")) {
                    truncateAt = (TextUtils.TruncateAt) iSurgeon2.surgeon$dispatch("930617555", new Object[]{this, Integer.valueOf(textOverflow)});
                } else if (textOverflow == 1) {
                    truncateAt = TextUtils.TruncateAt.END;
                }
                this.d = truncateAt;
                if (multiTextNode.getDecorationLine() == 1) {
                    this.c.setUnderlineText(true);
                }
                if (multiTextNode.getDecorationLine() == 2) {
                    this.c.setStrikeThruText(true);
                }
                this.c.setTypeface(bc0.j.a.a(AHEngine.p(), multiTextNode.getTextStyle(), multiTextNode.getFontFamily()));
            }
        }
        ?? ValueOf = this.f;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            size = View.MeasureSpec.getSize(i);
        } else {
            size = View.MeasureSpec.getSize(i);
            if (ValueOf != 0) {
                size = Math.min(Math.min((d() * 2) + multiTextNode.getPaddingRight() + multiTextNode.getPaddingLeft() + ((int) Math.ceil(Layout.getDesiredWidth(ValueOf, 0, ValueOf.length(), this.c))), size), multiTextNode.getMaxWidth());
            }
        }
        if (size != 0 && !TextUtils.isEmpty(ValueOf)) {
            int paddingLeft = ((size - multiTextNode.getPaddingLeft()) - multiTextNode.getPaddingRight()) - (d() * 2);
            boolean zEquals = ValueOf.equals(this.h);
            StaticLayout staticLayout = this.i;
            if (staticLayout == null || staticLayout.getWidth() > paddingLeft || !zEquals) {
                this.i = g(paddingLeft, ValueOf);
            } else if (this.i.getWidth() < paddingLeft) {
                this.i.increaseWidthTo(size);
            }
            ValueOf = ValueOf;
            if (this.i.getLineCount() > multiTextNode.getNumberOfLine() && multiTextNode.getNumberOfLine() > 0) {
                ValueOf = ValueOf;
                SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(ValueOf.subSequence(0, this.i.getLineEnd(multiTextNode.getNumberOfLine() - 1)));
                this.i = g(paddingLeft, spannableStringBuilderValueOf);
                ValueOf = spannableStringBuilderValueOf;
            }
            ValueOf = ValueOf;
            this.h = ValueOf;
        }
        if (this.i == null || ValueOf == 0) {
            return new Pair<>(Integer.valueOf(size), 0);
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            size2 = !TextUtils.isEmpty(ValueOf) ? Math.min((d() * 2) + multiTextNode.getPaddingBottom() + multiTextNode.getPaddingTop() + this.i.getHeight(), size2) : 0;
        }
        ?? r8 = $surgeonFlag;
        if (InstrumentAPI.support(r8, "-1208751489")) {
            ValueOf = (CharSequence) r8.surgeon$dispatch("-1208751489", new Object[]{this, ValueOf, Integer.valueOf(size)});
        } else if (arrayList != null && !arrayList.isEmpty()) {
            ValueOf = SpannableStringBuilder.valueOf(ValueOf);
            int length = ValueOf.length();
            int i4 = 0;
            int length2 = 0;
            while (i4 < arrayList.size() && length2 < length) {
                int lineForOffset = this.i.getLineForOffset(length2);
                g gVar = (g) arrayList.get(i4);
                if (gVar instanceof VirtualTextNode) {
                    VirtualTextNode virtualTextNode = (VirtualTextNode) gVar;
                    String text = gVar.getText();
                    int iMin = Math.min((text != null ? text.length() : 0) + length2, length);
                    int lineForOffset2 = this.i.getLineForOffset(iMin - 1);
                    int verticalAlign = virtualTextNode.getVerticalAlign();
                    int i5 = lineForOffset;
                    while (i5 <= lineForOffset2) {
                        int i6 = length;
                        int lineTop = this.i.getLineTop(i5) - this.i.getLineBaseline(i5);
                        int lineBottom = this.i.getLineBottom(i5) - this.i.getLineBaseline(i5);
                        ArrayList arrayList2 = arrayList;
                        if (verticalAlign == 1) {
                            i3 = i4;
                            ValueOf.setSpan(new h6.i(lineTop, lineBottom, (int) (((this.i.getSpacingAdd() / 2.0f) - virtualTextNode.getMarginTop()) + virtualTextNode.getMarginBottom())), Math.max(length2, this.i.getLineStart(i5)), Math.min(iMin, this.i.getLineEnd(i5)), 33);
                        } else {
                            i3 = i4;
                            if (verticalAlign == 0) {
                                ValueOf.setSpan(new k((virtualTextNode.getMarginTop() + lineTop) - virtualTextNode.getMarginBottom(), lineBottom), Math.max(length2, this.i.getLineStart(i5)), Math.min(iMin, this.i.getLineEnd(i5)), 33);
                            } else {
                                ValueOf.setSpan(new h6.h(lineTop, (virtualTextNode.getMarginTop() + lineBottom) - virtualTextNode.getMarginBottom()), Math.max(length2, this.i.getLineStart(i5)), Math.min(iMin, this.i.getLineEnd(i5)), 33);
                            }
                        }
                        i5++;
                        length = i6;
                        arrayList = arrayList2;
                        i4 = i3;
                    }
                }
                int i7 = length;
                ArrayList arrayList3 = arrayList;
                int i8 = i4;
                if (gVar instanceof VirtualImageNode) {
                    VirtualImageNode virtualImageNode = (VirtualImageNode) gVar;
                    virtualImageNode.setAppendTransY(-(virtualImageNode.getMarginBottom() + (b(lineForOffset, virtualImageNode.getImageHeight(), virtualImageNode.getVerticalAlign()) - virtualImageNode.getMarginTop())));
                }
                if (gVar instanceof VirtualIconNode) {
                    VirtualIconNode virtualIconNode = (VirtualIconNode) gVar;
                    virtualIconNode.setAppendTransY(-(virtualIconNode.getMarginBottom() + (b(lineForOffset, virtualIconNode.getIconHeight(), virtualIconNode.getVerticalAlign()) - virtualIconNode.getMarginTop())));
                }
                String text2 = gVar.getText();
                length2 += text2 != null ? text2.length() : 0;
                i4 = i8 + 1;
                length = i7;
                arrayList = arrayList3;
            }
        }
        if (!TextUtils.isEmpty(ValueOf)) {
            this.g = ValueOf;
        }
        return new Pair<>(Integer.valueOf(size), Integer.valueOf(size2));
    }
}
