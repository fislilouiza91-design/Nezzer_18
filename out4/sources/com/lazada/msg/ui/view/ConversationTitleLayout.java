package com.lazada.msg.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.ViewCompat;
import androidx.core.view.q;
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.textview.MaterialTextView;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.lazada.msg.ui.view.viewwraper.UrlImageView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ConversationTitleLayout extends ViewGroup {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Drawable A;
    public ColorStateList B;
    public ColorStateList C;
    public final ArrayList<View> D;
    public final int[] E;

    @NonNull
    public final MaterialTextView a;
    public ShapeableLinearLayout b;
    public MessageUrlImageView c;
    public MaterialTextView d;
    public MaterialTextView e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public f v;
    public int w;
    public final int x;
    public CharSequence y;
    public CharSequence z;

    public ConversationTitleLayout(Context context) {
        this(context, null);
    }

    public final void a(int i, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810850685")) {
            iSurgeon.surgeon$dispatch("810850685", new Object[]{this, arrayList, Integer.valueOf(i)});
            return;
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        boolean z = ViewCompat.e.d(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, ViewCompat.e.d(this));
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.a == 0 && q(childAt) && g(layoutParams.b) == absoluteGravity) {
                    arrayList.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.a == 0 && q(childAt2) && g(layoutParams2.b) == absoluteGravity) {
                arrayList.add(childAt2);
            }
        }
    }

    public final void b(int i, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1032484013")) {
            iSurgeon.surgeon$dispatch("-1032484013", new Object[]{this, view, Integer.valueOf(i)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1919702696")) {
            iSurgeon2.surgeon$dispatch("1919702696", new Object[]{this});
        } else if (this.b == null) {
            ShapeableLinearLayout shapeableLinearLayout = new ShapeableLinearLayout(getContext());
            this.b = shapeableLinearLayout;
            shapeableLinearLayout.setOrientation(0);
            LayoutParams layoutParams = new LayoutParams(this.q);
            layoutParams.b = 8388627;
            this.b.setLayoutParams(layoutParams);
            this.b.setGravity(8388627);
            this.b.setPaddingRelative(this.m, this.o, this.n, this.p);
            int i2 = this.l;
            if (i2 > 0) {
                ShapeableLinearLayout shapeableLinearLayout2 = this.b;
                com.google.android.material.shape.a.C0032a c0032aF = shapeableLinearLayout2.getShapeAppearanceModel().f();
                c0032aF.c(i2);
                shapeableLinearLayout2.setShapeAppearanceModel(c0032aF.a());
            }
            Drawable drawable = this.A;
            if (drawable != null) {
                this.b.setBackground(drawable);
            }
        }
        if (!k(this.b)) {
            c(this.b);
        }
        if (l(view)) {
            return;
        }
        this.b.addView(view, i);
    }

    public final void c(View view) {
        LayoutParams layoutParamsGenerateLayoutParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434132314")) {
            iSurgeon.surgeon$dispatch("-434132314", new Object[]{this, view});
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParamsGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            layoutParamsGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (LayoutParams) layoutParams;
        }
        layoutParamsGenerateLayoutParams.a = 1;
        addView(view, layoutParamsGenerateLayoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "748930040")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("748930040", new Object[]{this, layoutParams})).booleanValue();
        }
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    public final void d() {
        AppCompatTextView appCompatTextView;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1429892285")) {
            iSurgeon.surgeon$dispatch("-1429892285", new Object[]{this});
            return;
        }
        MessageUrlImageView messageUrlImageView = this.c;
        if (messageUrlImageView == null || !l(messageUrlImageView)) {
            return;
        }
        int i2 = this.s;
        if (i2 > 0 && (appCompatTextView = this.d) != null && l(appCompatTextView)) {
            i = i2;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.c.getLayoutParams();
        if (layoutParams == null || layoutParams.getMarginEnd() == i) {
            return;
        }
        layoutParams.setMarginEnd(i);
        this.c.setLayoutParams(layoutParams);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1040979952")) {
            iSurgeon.surgeon$dispatch("1040979952", new Object[]{this});
            return;
        }
        if (this.v == null) {
            f fVar = new f();
            fVar.a = 0;
            fVar.b = 0;
            fVar.c = Integer.MIN_VALUE;
            fVar.d = Integer.MIN_VALUE;
            fVar.e = 0;
            fVar.f = 0;
            fVar.g = false;
            fVar.h = false;
            this.v = fVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-681521487")) {
            iSurgeon.surgeon$dispatch("-681521487", new Object[]{this});
            return;
        }
        if (this.c == null) {
            MessageUrlImageView messageUrlImageView = new MessageUrlImageView(getContext());
            this.c = messageUrlImageView;
            ImageView imageView = messageUrlImageView.getImageView();
            if (imageView instanceof UrlImageView) {
                UrlImageView urlImageView = (UrlImageView) imageView;
                urlImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                urlImageView.setPainterImageShapeType(PainterShapeType.CIRCLE);
            }
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            int i = this.r;
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(i, i);
            } else {
                layoutParams.width = i;
                layoutParams.height = i;
            }
            imageView.setLayoutParams(layoutParams);
            this.c.setLayoutParams(new LinearLayout.LayoutParams(i, i));
        }
    }

    public final int g(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1022460391")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1022460391", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        int iD = ViewCompat.e.d(this);
        int absoluteGravity = Gravity.getAbsoluteGravity(i, iD) & 7;
        if (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) {
            return absoluteGravity;
        }
        return iD == 1 ? 5 : 3;
    }

    public int getContentInsetEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1082022117")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1082022117", new Object[]{this})).intValue();
        }
        f fVar = this.v;
        if (fVar != null) {
            return fVar.a();
        }
        return 0;
    }

    public int getContentInsetEndWithTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1906629016")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1906629016", new Object[]{this})).intValue();
        }
        int i = this.w;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1813909165")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1813909165", new Object[]{this})).intValue();
        }
        f fVar = this.v;
        if (fVar != null) {
            return fVar.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745174714")) {
            return ((Integer) iSurgeon.surgeon$dispatch("745174714", new Object[]{this})).intValue();
        }
        f fVar = this.v;
        if (fVar != null) {
            return fVar.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-796916044")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-796916044", new Object[]{this})).intValue();
        }
        f fVar = this.v;
        if (fVar != null) {
            return fVar.d();
        }
        return 0;
    }

    public int getCurrentContentInsetEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1430030048")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1430030048", new Object[]{this})).intValue();
        }
        AppCompatTextView appCompatTextView = this.e;
        return (appCompatTextView == null || !k(appCompatTextView)) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.w, 0));
    }

    public int getCurrentContentInsetLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1249703378")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1249703378", new Object[]{this})).intValue();
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        return ViewCompat.e.d(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055684927")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1055684927", new Object[]{this})).intValue();
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        return ViewCompat.e.d(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-486405831") ? ((Integer) iSurgeon.surgeon$dispatch("-486405831", new Object[]{this})).intValue() : getContentInsetStart();
    }

    public CharSequence getStoreTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2012550264") ? (CharSequence) iSurgeon.surgeon$dispatch("-2012550264", new Object[]{this}) : this.y;
    }

    @Nullable
    public Drawable getStoreTagBackground() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1588523114") ? (Drawable) iSurgeon.surgeon$dispatch("-1588523114", new Object[]{this}) : this.A;
    }

    @Nullable
    public CharSequence getTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1392569180") ? (CharSequence) iSurgeon.surgeon$dispatch("1392569180", new Object[]{this}) : this.z;
    }

    @Nullable
    public CharSequence getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1731171309") ? (CharSequence) iSurgeon.surgeon$dispatch("-1731171309", new Object[]{this}) : this.a.getText();
    }

    public int getTitleMarginBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1743194241") ? ((Integer) iSurgeon.surgeon$dispatch("1743194241", new Object[]{this})).intValue() : this.k;
    }

    public int getTitleMarginEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1986963447") ? ((Integer) iSurgeon.surgeon$dispatch("-1986963447", new Object[]{this})).intValue() : this.i;
    }

    public int getTitleMarginStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1432826914") ? ((Integer) iSurgeon.surgeon$dispatch("1432826914", new Object[]{this})).intValue() : this.h;
    }

    public int getTitleMarginTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1556245169") ? ((Integer) iSurgeon.surgeon$dispatch("-1556245169", new Object[]{this})).intValue() : this.j;
    }

    public final int h(View view, int i) {
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1013749834")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1013749834", new Object[]{this, view, Integer.valueOf(i)})).intValue();
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = layoutParams.b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "504151815")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("504151815", new Object[]{this, Integer.valueOf(i3)})).intValue();
        } else {
            iIntValue = i3 & 112;
            if (iIntValue != 16 && iIntValue != 48 && iIntValue != 80) {
                iIntValue = this.x & 112;
            }
        }
        if (iIntValue == 48) {
            return getPaddingTop() - i2;
        }
        if (iIntValue == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public boolean hasStoreTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "749663794")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("749663794", new Object[]{this})).booleanValue();
        }
        ShapeableLinearLayout shapeableLinearLayout = this.b;
        return shapeableLinearLayout != null && k(shapeableLinearLayout);
    }

    public final int i(MaterialTextView materialTextView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2024711495")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2024711495", new Object[]{this, materialTextView})).intValue();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) materialTextView.getLayoutParams();
        return q.b(marginLayoutParams) + q.c(marginLayoutParams);
    }

    public final int j(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099428021")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1099428021", new Object[]{this, view})).intValue();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final boolean k(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1165946631")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1165946631", new Object[]{this, view})).booleanValue();
        }
        return view.getParent() == this;
    }

    public final boolean l(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "491283022")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("491283022", new Object[]{this, view})).booleanValue();
        }
        return view.getParent() == this.b;
    }

    public final int m(View view, int i, int[] iArr, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1283713967")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1283713967", new Object[]{this, view, Integer.valueOf(i), iArr, Integer.valueOf(i2)})).intValue();
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iH = h(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iH, iMax + measuredWidth, view.getMeasuredHeight() + iH);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + iMax;
    }

    public final int n(View view, int i, int[] iArr, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-946454920")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-946454920", new Object[]{this, view, Integer.valueOf(i), iArr, Integer.valueOf(i2)})).intValue();
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iH = h(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iH, iMax, view.getMeasuredHeight() + iH);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    public final int o(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239329081")) {
            return ((Integer) iSurgeon.surgeon$dispatch("239329081", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), iArr})).intValue();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:25:0x00df  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:33:0x0100  */
    /* JADX WARN: Code duplicated, block: B:34:0x0102  */
    /* JADX WARN: Code duplicated, block: B:36:0x010e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0117  */
    /* JADX WARN: Code duplicated, block: B:39:0x0123  */
    /* JADX WARN: Code duplicated, block: B:41:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0134  */
    /* JADX WARN: Code duplicated, block: B:43:0x0137  */
    /* JADX WARN: Code duplicated, block: B:46:0x015c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0162  */
    /* JADX WARN: Code duplicated, block: B:49:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0168  */
    /* JADX WARN: Code duplicated, block: B:52:0x016e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0194  */
    /* JADX WARN: Code duplicated, block: B:56:0x019b  */
    /* JADX WARN: Code duplicated, block: B:57:0x019f  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c7 A[LOOP:0: B:64:0x01c5->B:65:0x01c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x01df A[LOOP:1: B:67:0x01dd->B:68:0x01df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:73:0x0211  */
    /* JADX WARN: Code duplicated, block: B:75:0x0221 A[LOOP:3: B:74:0x021f->B:75:0x0221, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0266 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0268  */
    /* JADX WARN: Code duplicated, block: B:82:0x026c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0273 A[LOOP:2: B:84:0x0271->B:85:0x0273, LOOP_END] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iM;
        char c;
        int iN;
        int iMax;
        int iMin;
        AppCompatTextView appCompatTextView;
        ArrayList<View> arrayList;
        int size;
        int i5;
        int size2;
        int i6;
        ISurgeon iSurgeon;
        int size3;
        int i7;
        int i8;
        int i9;
        int measuredWidth;
        int iIntValue;
        int i10;
        int i11;
        int i12;
        int size4;
        int measuredHeight;
        LayoutParams layoutParams;
        boolean z2;
        int i13;
        int paddingTop;
        int i14;
        int iMax2;
        int i15;
        int i16;
        int iMax3;
        int i17;
        int iMax4;
        int i18;
        int i19;
        int i20;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1330773108")) {
            iSurgeon2.surgeon$dispatch("1330773108", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        boolean z3 = ViewCompat.e.d(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i21 = width - paddingRight;
        int[] iArr = this.E;
        iArr[1] = 0;
        iArr[0] = 0;
        int iD = ViewCompat.d.d(this);
        int iMin2 = iD >= 0 ? Math.min(iD, i4 - i2) : 0;
        if (q(this.e)) {
            if (z3) {
                iM = m(this.e, paddingLeft, iArr, iMin2);
            } else {
                iN = n(this.e, i21, iArr, iMin2);
                c = 1;
                iM = paddingLeft;
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iM);
            iArr[c] = Math.max(0, currentContentInsetRight - (i21 - iN));
            iMax = Math.max(iM, currentContentInsetLeft);
            iMin = Math.min(iN, i21 - currentContentInsetRight);
            appCompatTextView = this.a;
            if (q(appCompatTextView)) {
                LayoutParams layoutParams2 = (LayoutParams) appCompatTextView.getLayoutParams();
                measuredHeight = appCompatTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                layoutParams = (LayoutParams) appCompatTextView.getLayoutParams();
                if (appCompatTextView.getMeasuredWidth() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i13 = this.x & 112;
                if (i13 != 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + this.j;
                } else if (i13 != 80) {
                    iMax4 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i18 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + this.j;
                    if (iMax4 < i18) {
                        iMax4 = i18;
                    } else {
                        i19 = (((height - paddingBottom) - measuredHeight) - iMax4) - paddingTop2;
                        i20 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + this.k;
                        if (i19 < i20) {
                            iMax4 = Math.max(0, iMax4 - (i20 - i19));
                        }
                    }
                    paddingTop = paddingTop2 + iMax4;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - this.k) - measuredHeight;
                }
                if (z3) {
                    if (z2) {
                        i16 = this.h;
                    } else {
                        i16 = 0;
                    }
                    int i22 = i16 - iArr[c];
                    iMax3 = iMin - Math.max(0, i22);
                    iArr[c] = Math.max(0, -i22);
                    int measuredWidth2 = iMax3 - appCompatTextView.getMeasuredWidth();
                    appCompatTextView.layout(measuredWidth2, paddingTop, iMax3, appCompatTextView.getMeasuredHeight() + paddingTop);
                    i17 = measuredWidth2 - this.i;
                    if (z2) {
                        iMin = Math.min(i17, iMax3);
                    } else {
                        iMin = iMax3;
                    }
                    iMax = iMax;
                } else {
                    if (z2) {
                        i14 = this.h;
                    } else {
                        i14 = 0;
                    }
                    int i23 = i14 - iArr[0];
                    iMax2 = Math.max(0, i23) + iMax;
                    iArr[0] = Math.max(0, -i23);
                    int measuredWidth3 = appCompatTextView.getMeasuredWidth() + iMax2;
                    appCompatTextView.layout(iMax2, paddingTop, measuredWidth3, appCompatTextView.getMeasuredHeight() + paddingTop);
                    i15 = measuredWidth3 + this.i;
                    if (z2) {
                        iMax = Math.max(i15, iMax2);
                        iMin = iMin;
                    } else {
                        iMin = iMin;
                        iMax = iMax2;
                    }
                }
            }
            if (q(this.b)) {
                if (z3) {
                    iMin = n(this.b, iMin, iArr, iMin2);
                } else {
                    iMax = m(this.b, iMax, iArr, iMin2);
                }
            }
            arrayList = this.D;
            a(3, arrayList);
            size = arrayList.size();
            for (i5 = 0; i5 < size; i5++) {
                iMax = m(arrayList.get(i5), iMax, iArr, iMin2);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i6 = 0; i6 < size2; i6++) {
                iMin = n(arrayList.get(i6), iMin, iArr, iMin2);
            }
            a(1, arrayList);
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "157473972")) {
                iIntValue = ((Integer) iSurgeon.surgeon$dispatch("157473972", new Object[]{this, arrayList, iArr})).intValue();
            } else {
                int i24 = iArr[0];
                int i25 = iArr[1];
                size3 = arrayList.size();
                i7 = i24;
                i8 = i25;
                i9 = 0;
                measuredWidth = 0;
                while (i9 < size3) {
                    View view = arrayList.get(i9);
                    LayoutParams layoutParams3 = (LayoutParams) view.getLayoutParams();
                    int i26 = i9;
                    int i27 = ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin - i7;
                    int i28 = ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin - i8;
                    int iMax5 = Math.max(0, i27);
                    int iMax6 = Math.max(0, i28);
                    int iMax7 = Math.max(0, -i27);
                    int iMax8 = Math.max(0, -i28);
                    measuredWidth += view.getMeasuredWidth() + iMax5 + iMax6;
                    i8 = iMax8;
                    i7 = iMax7;
                    i9 = i26 + 1;
                }
                iIntValue = measuredWidth;
            }
            i11 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (iIntValue / 2);
            i12 = iIntValue + i11;
            if (i11 >= iMax) {
                if (i12 > iMin) {
                    iMax = i11 - (i12 - iMin);
                } else {
                    iMax = i11;
                }
            }
            size4 = arrayList.size();
            for (i10 = 0; i10 < size4; i10++) {
                iMax = m(arrayList.get(i10), iMax, iArr, iMin2);
            }
            arrayList.clear();
        }
        iM = paddingLeft;
        iN = i21;
        c = 1;
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM);
        iArr[c] = Math.max(0, currentContentInsetRight2 - (i21 - iN));
        iMax = Math.max(iM, currentContentInsetLeft2);
        iMin = Math.min(iN, i21 - currentContentInsetRight2);
        appCompatTextView = this.a;
        if (q(appCompatTextView)) {
            LayoutParams layoutParams4 = (LayoutParams) appCompatTextView.getLayoutParams();
            measuredHeight = appCompatTextView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
            layoutParams = (LayoutParams) appCompatTextView.getLayoutParams();
            if (appCompatTextView.getMeasuredWidth() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            i13 = this.x & 112;
            if (i13 != 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + this.j;
            } else if (i13 != 80) {
                iMax4 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i18 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + this.j;
                if (iMax4 < i18) {
                    iMax4 = i18;
                } else {
                    i19 = (((height - paddingBottom) - measuredHeight) - iMax4) - paddingTop2;
                    i20 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + this.k;
                    if (i19 < i20) {
                        iMax4 = Math.max(0, iMax4 - (i20 - i19));
                    }
                }
                paddingTop = paddingTop2 + iMax4;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - this.k) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i16 = this.h;
                } else {
                    i16 = 0;
                }
                int i29 = i16 - iArr[c];
                iMax3 = iMin - Math.max(0, i29);
                iArr[c] = Math.max(0, -i29);
                int measuredWidth4 = iMax3 - appCompatTextView.getMeasuredWidth();
                appCompatTextView.layout(measuredWidth4, paddingTop, iMax3, appCompatTextView.getMeasuredHeight() + paddingTop);
                i17 = measuredWidth4 - this.i;
                if (z2) {
                    iMin = Math.min(i17, iMax3);
                } else {
                    iMin = iMax3;
                }
                iMax = iMax;
            } else {
                if (z2) {
                    i14 = this.h;
                } else {
                    i14 = 0;
                }
                int i210 = i14 - iArr[0];
                iMax2 = Math.max(0, i210) + iMax;
                iArr[0] = Math.max(0, -i210);
                int measuredWidth5 = appCompatTextView.getMeasuredWidth() + iMax2;
                appCompatTextView.layout(iMax2, paddingTop, measuredWidth5, appCompatTextView.getMeasuredHeight() + paddingTop);
                i15 = measuredWidth5 + this.i;
                if (z2) {
                    iMax = Math.max(i15, iMax2);
                    iMin = iMin;
                } else {
                    iMin = iMin;
                    iMax = iMax2;
                }
            }
        }
        if (q(this.b)) {
            if (z3) {
                iMin = n(this.b, iMin, iArr, iMin2);
            } else {
                iMax = m(this.b, iMax, iArr, iMin2);
            }
        }
        arrayList = this.D;
        a(3, arrayList);
        size = arrayList.size();
        while (i5 < size) {
            iMax = m(arrayList.get(i5), iMax, iArr, iMin2);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i6 < size2) {
            iMin = n(arrayList.get(i6), iMin, iArr, iMin2);
        }
        a(1, arrayList);
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157473972")) {
            iIntValue = ((Integer) iSurgeon.surgeon$dispatch("157473972", new Object[]{this, arrayList, iArr})).intValue();
        } else {
            int i211 = iArr[0];
            int i212 = iArr[1];
            size3 = arrayList.size();
            i7 = i211;
            i8 = i212;
            i9 = 0;
            measuredWidth = 0;
            while (i9 < size3) {
                View view2 = arrayList.get(i9);
                LayoutParams layoutParams5 = (LayoutParams) view2.getLayoutParams();
                int i213 = i9;
                int i214 = ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin - i7;
                int i215 = ((ViewGroup.MarginLayoutParams) layoutParams5).rightMargin - i8;
                int iMax9 = Math.max(0, i214);
                int iMax10 = Math.max(0, i215);
                int iMax11 = Math.max(0, -i214);
                int iMax12 = Math.max(0, -i215);
                measuredWidth += view2.getMeasuredWidth() + iMax9 + iMax10;
                i8 = iMax12;
                i7 = iMax11;
                i9 = i213 + 1;
            }
            iIntValue = measuredWidth;
        }
        i11 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (iIntValue / 2);
        i12 = iIntValue + i11;
        if (i11 >= iMax) {
            if (i12 > iMin) {
                iMax = i11 - (i12 - iMin);
            } else {
                iMax = i11;
            }
        }
        size4 = arrayList.size();
        while (i10 < size4) {
            iMax = m(arrayList.get(i10), iMax, iArr, iMin2);
        }
        arrayList.clear();
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [android.view.View, com.google.android.material.textview.MaterialTextView] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iMax;
        int i3;
        int iCombineMeasuredStates;
        int i4;
        int i5;
        int measuredHeight;
        int i6 = i;
        int i7 = i2;
        int i8 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85871934")) {
            iSurgeon.surgeon$dispatch("-85871934", new Object[]{this, Integer.valueOf(i6), Integer.valueOf(i7)});
            return;
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        char c = ViewCompat.e.d(this) == 1 ? (char) 1 : (char) 0;
        int i9 = c ^ 1;
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax2 = Math.max(currentContentInsetStart, 0);
        int iMax3 = Math.max(0, currentContentInsetStart);
        int[] iArr = this.E;
        iArr[c] = iMax3;
        if (q(this.e)) {
            AppCompatTextView appCompatTextView = this.e;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1191234137")) {
                iSurgeon2.surgeon$dispatch("-1191234137", new Object[]{this, appCompatTextView, Integer.valueOf(i6), Integer.valueOf(iMax2), Integer.valueOf(i7), 0});
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) appCompatTextView.getLayoutParams();
                appCompatTextView.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + iMax2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i7, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
            }
            i3 = i(this.e) + this.e.getMeasuredWidth();
            iMax = Math.max(0, j(this.e) + this.e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.e.getMeasuredState());
        } else {
            iMax = 0;
            i3 = 0;
            iCombineMeasuredStates = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = Math.max(currentContentInsetEnd, i3) + iMax2;
        iArr[i9] = Math.max(0, currentContentInsetEnd - i3);
        int childCount = getChildCount();
        int iMax5 = iMax;
        int iCombineMeasuredStates2 = iCombineMeasuredStates;
        int iO = iMax4;
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (((LayoutParams) childAt.getLayoutParams()).a == 0 && q(childAt)) {
                iO += o(childAt, i6, iO, i7, 0, iArr);
                int iMax6 = Math.max(iMax5, j(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt.getMeasuredState());
                iMax5 = iMax6;
            }
            i10++;
            i6 = i;
            i7 = i2;
        }
        if (q(this.b)) {
            iO += o(this.b, i, iO, i2, 0, iArr);
            iMax5 = Math.max(iMax5, j(this.b) + this.b.getMeasuredHeight());
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.b.getMeasuredState());
        }
        int i11 = iO;
        int i12 = this.j + this.k;
        int i13 = this.h + this.i;
        ?? r1 = this.a;
        if (q(r1)) {
            i4 = i;
            i5 = i2;
            o(r1, i4, i11 + i13, i5, i12, iArr);
            i8 = i(r1) + r1.getMeasuredWidth();
            measuredHeight = r1.getMeasuredHeight() + j(r1);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, r1.getMeasuredState());
        } else {
            i4 = i;
            i5 = i2;
            measuredHeight = 0;
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + i11 + i8, getSuggestedMinimumWidth()), i4, (-16777216) & iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + Math.max(iMax5, measuredHeight), getSuggestedMinimumHeight()), i5, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1998251600")) {
            iSurgeon.surgeon$dispatch("-1998251600", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        super.onRtlPropertiesChanged(i);
        e();
        this.v.f(i == 1);
    }

    public final void p(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515018261")) {
            iSurgeon.surgeon$dispatch("-515018261", new Object[]{this, view});
            return;
        }
        if (this.b != null && l(view)) {
            this.b.removeView(view);
            if (this.b.getChildCount() == 0 && k(this.b)) {
                removeView(this.b);
            }
        }
    }

    public final boolean q(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621668470")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-621668470", new Object[]{this, view})).booleanValue();
        }
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setContentInsetEndWithTime(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1159866018")) {
            iSurgeon.surgeon$dispatch("1159866018", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.w) {
            this.w = i;
            AppCompatTextView appCompatTextView = this.e;
            if (appCompatTextView == null || !k(appCompatTextView)) {
                return;
            }
            requestLayout();
        }
    }

    public void setContentInsetsAbsolute(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1353456677")) {
            iSurgeon.surgeon$dispatch("1353456677", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            e();
            this.v.e(i, i2);
        }
    }

    public void setContentInsetsRelative(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-40813584")) {
            iSurgeon.surgeon$dispatch("-40813584", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            e();
            this.v.g(i, i2);
        }
    }

    public void setStoreTag(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147666339")) {
            iSurgeon.surgeon$dispatch("-1147666339", new Object[]{this, Integer.valueOf(i)});
        } else {
            setStoreTag(getContext().getText(i));
        }
    }

    public void setStoreTagBackground(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-44662468")) {
            iSurgeon.surgeon$dispatch("-44662468", new Object[]{this, drawable});
            return;
        }
        this.A = drawable;
        ShapeableLinearLayout shapeableLinearLayout = this.b;
        if (shapeableLinearLayout != null) {
            shapeableLinearLayout.setBackground(drawable);
        }
    }

    public void setStoreTagIcon(@DrawableRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1895304438")) {
            iSurgeon.surgeon$dispatch("1895304438", new Object[]{this, Integer.valueOf(i)});
        } else {
            setStoreTagIcon(AppCompatResources.getDrawable(getContext(), i));
        }
    }

    public void setStoreTagIconUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1579069144")) {
            iSurgeon.surgeon$dispatch("1579069144", new Object[]{this, str});
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            f();
            b(0, this.c);
            d();
            this.c.setImageUrl(str);
            return;
        }
        MessageUrlImageView messageUrlImageView = this.c;
        if (messageUrlImageView != null) {
            p(messageUrlImageView);
            Object imageView = this.c.getImageView();
            if (imageView instanceof UrlImageView) {
                ((UrlImageView) imageView).release();
            }
        }
    }

    public void setStoreTagTextAppearance(Context context, @StyleRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1283695216")) {
            iSurgeon.surgeon$dispatch("1283695216", new Object[]{this, context, Integer.valueOf(i)});
            return;
        }
        this.f = i;
        MaterialTextView materialTextView = this.d;
        if (materialTextView != null) {
            materialTextView.setTextAppearance(context, i);
        }
    }

    public void setStoreTagTextColor(@ColorInt int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-458759179")) {
            iSurgeon.surgeon$dispatch("-458759179", new Object[]{this, Integer.valueOf(i)});
        } else {
            setStoreTagTextColor(ColorStateList.valueOf(i));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.widget.TextView, com.google.android.material.textview.MaterialTextView] */
    public void setTime(@Nullable CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312147126")) {
            iSurgeon.surgeon$dispatch("1312147126", new Object[]{this, charSequence});
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.e;
            if (appCompatTextView != null && k(appCompatTextView)) {
                removeView(this.e);
            }
        } else {
            if (this.e == null) {
                Context context = getContext();
                ?? materialTextView = new MaterialTextView(context);
                this.e = materialTextView;
                materialTextView.setSingleLine();
                int i = this.g;
                if (i != 0) {
                    this.e.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.C;
                if (colorStateList != null) {
                    this.e.setTextColor(colorStateList);
                }
                LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
                layoutParamsGenerateDefaultLayoutParams.b = (this.u & 112) | 8388613;
                layoutParamsGenerateDefaultLayoutParams.setMarginStart(this.t);
                this.e.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            }
            if (!k(this.e)) {
                c(this.e);
            }
        }
        AppCompatTextView appCompatTextView2 = this.e;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(charSequence);
        }
        this.z = charSequence;
    }

    public void setTimeTextAppearance(Context context, @StyleRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1575264028")) {
            iSurgeon.surgeon$dispatch("1575264028", new Object[]{this, context, Integer.valueOf(i)});
            return;
        }
        this.g = i;
        MaterialTextView materialTextView = this.e;
        if (materialTextView != null) {
            materialTextView.setTextAppearance(context, i);
        }
    }

    public void setTimeTextColor(@ColorInt int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1640895905")) {
            iSurgeon.surgeon$dispatch("1640895905", new Object[]{this, Integer.valueOf(i)});
        } else {
            setTimeTextColor(ColorStateList.valueOf(i));
        }
    }

    public void setTitle(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207222128")) {
            iSurgeon.surgeon$dispatch("-1207222128", new Object[]{this, Integer.valueOf(i)});
        } else {
            setTitle(getContext().getText(i));
        }
    }

    public void setTitleMargin(int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18882565")) {
            iSurgeon.surgeon$dispatch("18882565", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        this.h = i;
        this.j = i2;
        this.i = i3;
        this.k = i4;
        requestLayout();
    }

    public void setTitleMarginBottom(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1695362729")) {
            iSurgeon.surgeon$dispatch("1695362729", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.k = i;
            requestLayout();
        }
    }

    public void setTitleMarginEnd(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1069916089")) {
            iSurgeon.surgeon$dispatch("1069916089", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.i = i;
            requestLayout();
        }
    }

    public void setTitleMarginStart(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-774704192")) {
            iSurgeon.surgeon$dispatch("-774704192", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.h = i;
            requestLayout();
        }
    }

    public void setTitleMarginTop(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1537280819")) {
            iSurgeon.surgeon$dispatch("1537280819", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.j = i;
            requestLayout();
        }
    }

    public void setTitleTextAppearance(Context context, @StyleRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606118179")) {
            iSurgeon.surgeon$dispatch("-606118179", new Object[]{this, context, Integer.valueOf(i)});
        } else {
            this.a.setTextAppearance(context, i);
        }
    }

    public void setTitleTextColor(@ColorInt int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082010914")) {
            iSurgeon.surgeon$dispatch("1082010914", new Object[]{this, Integer.valueOf(i)});
        } else {
            setTitleTextColor(ColorStateList.valueOf(i));
        }
    }

    public ConversationTitleLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969012);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1533675932") ? (LayoutParams) iSurgeon.surgeon$dispatch("1533675932", new Object[]{this}) : new LayoutParams(-2);
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [android.widget.TextView, com.google.android.material.textview.MaterialTextView] */
    public void setStoreTag(@Nullable CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1825436170")) {
            iSurgeon.surgeon$dispatch("1825436170", new Object[]{this, charSequence});
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.d;
            if (appCompatTextView != null) {
                p(appCompatTextView);
            }
        } else {
            if (this.d == null) {
                Context context = getContext();
                ?? materialTextView = new MaterialTextView(context);
                this.d = materialTextView;
                materialTextView.setGravity(17);
                int i = this.f;
                if (i != 0) {
                    this.d.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.B;
                if (colorStateList != null) {
                    this.d.setTextColor(colorStateList);
                }
            }
            this.d.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
            AppCompatTextView appCompatTextView2 = this.d;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1767808432")) {
                iSurgeon2.surgeon$dispatch("1767808432", new Object[]{this, appCompatTextView2});
            } else {
                b(-1, appCompatTextView2);
            }
            d();
        }
        AppCompatTextView appCompatTextView3 = this.d;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.y = charSequence;
    }

    public void setStoreTagIcon(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1753967697")) {
            iSurgeon.surgeon$dispatch("1753967697", new Object[]{this, drawable});
            return;
        }
        if (drawable != null) {
            f();
            b(0, this.c);
            d();
        } else {
            MessageUrlImageView messageUrlImageView = this.c;
            if (messageUrlImageView != null) {
                p(messageUrlImageView);
            }
        }
        MessageUrlImageView messageUrlImageView2 = this.c;
        if (messageUrlImageView2 != null) {
            messageUrlImageView2.setImageDrawable(drawable);
        }
    }

    public void setStoreTagTextColor(@NonNull ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366820940")) {
            iSurgeon.surgeon$dispatch("1366820940", new Object[]{this, colorStateList});
            return;
        }
        this.B = colorStateList;
        AppCompatTextView appCompatTextView = this.d;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setTimeTextColor(@NonNull ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188435744")) {
            iSurgeon.surgeon$dispatch("1188435744", new Object[]{this, colorStateList});
            return;
        }
        this.C = colorStateList;
        AppCompatTextView appCompatTextView = this.e;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224595337")) {
            iSurgeon.surgeon$dispatch("-1224595337", new Object[]{this, charSequence});
        } else {
            this.a.setText(charSequence);
        }
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408104449")) {
            iSurgeon.surgeon$dispatch("-1408104449", new Object[]{this, colorStateList});
        } else {
            this.a.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.widget.TextView, com.google.android.material.textview.MaterialTextView] */
    @SuppressLint({"RestrictedApi"})
    public ConversationTitleLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.x = 8388611;
        this.D = new ArrayList<>();
        this.E = new int[2];
        ?? materialTextView = new MaterialTextView(context);
        this.a = materialTextView;
        materialTextView.setSingleLine();
        materialTextView.setEllipsize(TextUtils.TruncateAt.END);
        c(materialTextView);
        Context context2 = getContext();
        int[] iArr = com.aliexpress.app.d.k0;
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context2, attributeSet, iArr, i, 2131952763);
        ViewCompat.o(this, context, iArr, attributeSet, tintTypedArrayObtainStyledAttributes.getWrappedTypeArray(), i, 0);
        this.f = tintTypedArrayObtainStyledAttributes.getResourceId(19, 0);
        this.g = tintTypedArrayObtainStyledAttributes.getResourceId(24, 0);
        this.x = tintTypedArrayObtainStyledAttributes.getInteger(0, 8388611);
        this.t = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(23, 0);
        this.u = tintTypedArrayObtainStyledAttributes.getInteger(22, 16);
        int dimensionPixelOffset = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(27, 0);
        this.k = dimensionPixelOffset;
        this.j = dimensionPixelOffset;
        this.i = dimensionPixelOffset;
        this.h = dimensionPixelOffset;
        int dimensionPixelOffset2 = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(30, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.h = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(29, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.i = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(31, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.j = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(28, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.k = dimensionPixelOffset5;
        }
        this.l = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(18, 0);
        int dimensionPixelSize = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        this.m = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(16, dimensionPixelSize);
        this.n = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(15, dimensionPixelSize);
        this.o = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(17, dimensionPixelSize);
        this.p = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(14, dimensionPixelSize);
        this.q = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        this.r = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        this.s = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        int dimensionPixelOffset6 = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(2, Integer.MIN_VALUE);
        int dimensionPixelSize2 = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        int dimensionPixelSize3 = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        e();
        this.v.e(dimensionPixelSize2, dimensionPixelSize3);
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            this.v.g(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.w = tintTypedArrayObtainStyledAttributes.getDimensionPixelOffset(3, Integer.MIN_VALUE);
        CharSequence text = tintTypedArrayObtainStyledAttributes.getText(26);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        Drawable drawable = tintTypedArrayObtainStyledAttributes.getDrawable(10);
        if (drawable != null) {
            setStoreTagIcon(drawable);
        }
        CharSequence text2 = tintTypedArrayObtainStyledAttributes.getText(7);
        if (!TextUtils.isEmpty(text2)) {
            setStoreTag(text2);
        }
        Drawable drawable2 = tintTypedArrayObtainStyledAttributes.getDrawable(8);
        if (drawable2 != null) {
            setStoreTagBackground(drawable2);
        }
        CharSequence text3 = tintTypedArrayObtainStyledAttributes.getText(21);
        if (!TextUtils.isEmpty(text3)) {
            setTime(text3);
        }
        int resourceId = tintTypedArrayObtainStyledAttributes.getResourceId(32, 0);
        if (resourceId != 0) {
            setTitleTextAppearance(context, resourceId);
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(33)) {
            setTitleTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(33));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(20)) {
            setStoreTagTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(20));
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(25)) {
            setTimeTextColor(tintTypedArrayObtainStyledAttributes.getColorStateList(25));
        }
        tintTypedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2100491583") ? (LayoutParams) iSurgeon.surgeon$dispatch("-2100491583", new Object[]{this, attributeSet}) : new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549772848")) {
            return (LayoutParams) iSurgeon.surgeon$dispatch("-549772848", new Object[]{this, layoutParams});
        }
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            LayoutParams layoutParams3 = new LayoutParams(layoutParams2);
            layoutParams3.a = 0;
            layoutParams3.b = 0;
            layoutParams3.b = layoutParams2.b;
            layoutParams3.a = layoutParams2.a;
            return layoutParams3;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            LayoutParams layoutParams4 = new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            layoutParams4.a = 0;
            layoutParams4.b = 0;
            return layoutParams4;
        }
        LayoutParams layoutParams5 = new LayoutParams(layoutParams);
        layoutParams5.a = 0;
        layoutParams5.b = 0;
        return layoutParams5;
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int a;
        public int b;

        public LayoutParams(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            this.b = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.l0);
            this.b = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i) {
            super(-2, i);
            this.a = 0;
            this.b = 8388627;
        }
    }
}
