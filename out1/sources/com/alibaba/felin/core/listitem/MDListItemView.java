package com.alibaba.felin.core.listitem;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.ActivityChooserView;
import com.alibaba.fastjson.parser.JSONToken;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MDListItemView extends FrameLayout {
    public static final int MODE_AVATAR = 3;
    public static final int MODE_CIRCULAR_ICON = 2;
    public static final int MODE_ICON = 1;
    public static final int MODE_STANDARD = 0;
    public static final int NULL = -1;

    @ColorInt
    public int A;

    @ColorInt
    public int B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayout f9707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayout f9708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f9709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f9710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f9711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MDListItemCircularIconView f9712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f9713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MDListItemMenuView f9714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @MenuRes
    public int f9715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @ColorInt
    public int f9717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @ColorInt
    public int f9718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f9719m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f9720n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9721o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9722p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9723q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f9724r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9725s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f9726t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f9727u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f9728v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f9729w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @DrawableRes
    public int f9730x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f9731y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @ColorInt
    public int f9732z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9734b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9736d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f9737e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f9738f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f9739g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f9740h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f9741i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f9742j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f9743k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f9744l;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f9733a = parcel.readInt();
                savedState.f9734b = parcel.readInt();
                savedState.f9735c = parcel.readInt();
                savedState.f9736d = parcel.readInt();
                savedState.f9737e = parcel.readString();
                savedState.f9738f = parcel.readString();
                savedState.f9739g = parcel.readInt() == 1;
                savedState.f9740h = parcel.readInt() == 1;
                savedState.f9741i = parcel.readInt();
                savedState.f9742j = parcel.readInt();
                savedState.f9743k = parcel.readInt();
                savedState.f9744l = parcel.readInt();
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f9733a);
            parcel.writeInt(this.f9734b);
            parcel.writeInt(this.f9735c);
            parcel.writeInt(this.f9736d);
            parcel.writeString(this.f9737e);
            parcel.writeString(this.f9738f);
            parcel.writeInt(this.f9739g ? 1 : 0);
            parcel.writeInt(this.f9740h ? 1 : 0);
            parcel.writeInt(this.f9741i);
            parcel.writeInt(this.f9742j);
            parcel.writeInt(this.f9743k);
            parcel.writeInt(this.f9744l);
        }
    }

    public class a implements androidx.appcompat.view.menu.b.a {
        public a() {
        }

        @Override // androidx.appcompat.view.menu.b.a
        public final boolean onMenuItemSelected(androidx.appcompat.view.menu.b bVar, MenuItem menuItem) {
            MDListItemView.access$1200(MDListItemView.this);
            return true;
        }

        @Override // androidx.appcompat.view.menu.b.a
        public final void onMenuModeChange(androidx.appcompat.view.menu.b bVar) {
        }
    }

    public class b implements androidx.appcompat.view.menu.b.a {
        public b() {
        }

        @Override // androidx.appcompat.view.menu.b.a
        public final boolean onMenuItemSelected(androidx.appcompat.view.menu.b bVar, MenuItem menuItem) {
            MDListItemView.access$1200(MDListItemView.this);
            return true;
        }

        @Override // androidx.appcompat.view.menu.b.a
        public final void onMenuModeChange(androidx.appcompat.view.menu.b bVar) {
        }
    }

    public interface c {
    }

    public MDListItemView(@NonNull Context context) {
        super(context);
        this.f9715i = -1;
        b(null);
    }

    public static /* synthetic */ c access$1200(MDListItemView mDListItemView) {
        mDListItemView.getClass();
        return null;
    }

    public static void c(TextView textView, int i10) {
        textView.setIncludeFontPadding(false);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        textView.setLineSpacing((i10 - fontMetricsInt.descent) + fontMetricsInt.ascent, 1.0f);
        textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop() + (((fontMetricsInt.ascent % 1) + 1) % 1), textView.getPaddingRight(), textView.getPaddingBottom() + ((1 - (fontMetricsInt.descent % 1)) % 1));
    }

    private void setIconDrawable(Drawable drawable) {
        this.f9731y = drawable;
        int i10 = this.f9729w;
        if (i10 == 1) {
            this.f9711e.setImageDrawable(drawable);
        } else if (i10 == 2) {
            this.f9712f.setIconDrawable(drawable);
        }
        setIconColor(this.f9732z);
        a();
    }

    @TargetApi(JSONToken.COLON)
    public final void a() {
        int iA = this.f9722p - (isActionMenu() ? (int) com.alibaba.felin.core.listitem.a.a(12.0f) : 0);
        LinearLayout linearLayout = this.f9707a;
        int i10 = (this.f9726t || this.f9729w != 0) ? this.f9725s : this.f9723q;
        int i11 = this.f9724r;
        linearLayout.setPaddingRelative(i10, i11, iA, i11);
        ((ViewGroup.MarginLayoutParams) this.f9711e.getLayoutParams()).setMarginStart(this.f9723q);
        ((ViewGroup.MarginLayoutParams) this.f9712f.getLayoutParams()).setMarginStart(this.f9723q);
        ((ViewGroup.MarginLayoutParams) this.f9713g.getLayoutParams()).setMarginStart(this.f9723q);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f9708b.getLayoutParams();
        marginLayoutParams.setMarginEnd(isActionMenu() ? (int) com.alibaba.felin.core.listitem.a.a(4.0f) : 0);
        marginLayoutParams.resolveLayoutDirection(marginLayoutParams.getLayoutDirection());
    }

    public final void b(AttributeSet attributeSet) {
        View.inflate(getContext(), 2131559952, this);
        this.f9707a = (LinearLayout) findViewById(2131364021);
        this.f9714h = (MDListItemMenuView) findViewById(2131365040);
        this.f9709c = (TextView) findViewById(2131366849);
        this.f9710d = (TextView) findViewById(2131366584);
        this.f9711e = (ImageView) findViewById(2131363882);
        this.f9708b = (LinearLayout) findViewById(2131366783);
        this.f9712f = (MDListItemCircularIconView) findViewById(2131362775);
        this.f9713g = (ImageView) findViewById(2131362283);
        this.B = com.alibaba.felin.core.listitem.a.b(getContext());
        this.f9722p = getResources().getDimensionPixelSize(2131166022);
        this.f9723q = getResources().getDimensionPixelSize(2131166023);
        this.f9725s = getResources().getDimensionPixelSize(2131166021);
        this.f9727u = (int) com.alibaba.felin.core.listitem.a.a(40.0f);
        this.f9728v = (int) com.alibaba.felin.core.listitem.a.a(24.0f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.Z1);
            try {
                this.f9715i = typedArrayObtainStyledAttributes.getResourceId(6, -1);
                this.f9716j = typedArrayObtainStyledAttributes.getInteger(8, 2);
                this.f9717k = typedArrayObtainStyledAttributes.getColor(7, 0);
                this.f9718l = typedArrayObtainStyledAttributes.getColor(9, 0);
                this.f9719m = typedArrayObtainStyledAttributes.getString(14);
                this.f9720n = typedArrayObtainStyledAttributes.getString(13);
                this.f9721o = typedArrayObtainStyledAttributes.getBoolean(10, false);
                this.f9729w = typedArrayObtainStyledAttributes.getInt(1, this.f9729w);
                this.f9722p = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, this.f9722p);
                this.f9723q = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, this.f9723q);
                this.f9725s = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, this.f9725s);
                this.f9726t = typedArrayObtainStyledAttributes.getBoolean(2, false);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, -1);
                if (resourceId != -1) {
                    this.f9731y = AppCompatResources.getDrawable(getContext(), resourceId);
                }
                this.f9732z = typedArrayObtainStyledAttributes.getColor(4, 0);
                this.A = typedArrayObtainStyledAttributes.getColor(0, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        d();
    }

    public final void d() {
        int i10 = this.f9729w;
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                if (this.f9725s - this.f9727u < this.f9723q) {
                    throw new IllegalArgumentException("keyline value is to small");
                }
            } else if (this.f9725s < this.f9723q) {
                throw new IllegalArgumentException("keyline value is to small");
            }
        } else if (this.f9725s - this.f9728v < this.f9723q) {
            throw new IllegalArgumentException("keyline value is to small");
        }
        c(this.f9709c, (int) TypedValue.applyDimension(2, 24.0f, Resources.getSystem().getDisplayMetrics()));
        c(this.f9710d, (int) TypedValue.applyDimension(2, 20.0f, Resources.getSystem().getDisplayMetrics()));
        setDisplayMode(this.f9729w);
        setCircularIconColor(this.A);
        setIconDrawable(this.f9731y);
        setMultiline(this.f9721o);
        setTitle(this.f9719m);
        setSubtitle(this.f9720n);
        setMenuActionColor(this.f9717k);
        setMenuOverflowColor(this.f9718l);
        inflateMenu(this.f9715i);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{2130970213});
        setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public void forceKeyline(boolean z10) {
        this.f9726t = z10;
        a();
    }

    public ImageView getAvatarView() {
        return this.f9713g;
    }

    @ColorInt
    public int getCircularIconColor() {
        return this.A;
    }

    public int getDisplayMode() {
        return this.f9729w;
    }

    @ColorInt
    public int getIconColor() {
        return this.f9732z;
    }

    @ColorInt
    public int getMenuActionColor() {
        return this.f9717k;
    }

    public int getMenuItemsRoom() {
        return this.f9716j;
    }

    @ColorInt
    public int getMenuOverflowColor() {
        return this.f9718l;
    }

    public String getSubtitle() {
        return this.f9720n;
    }

    public String getTitle() {
        return this.f9719m;
    }

    public void inflateMenu(@MenuRes int i10) {
        this.f9715i = i10;
        this.f9714h.setMenuCallback(new b());
        this.f9714h.reset(i10, this.f9716j);
        a();
    }

    public boolean isActionMenu() {
        return this.f9715i != -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        float fA;
        if (this.f9721o) {
            super.onMeasure(i10, i11);
            return;
        }
        if (this.f9709c.getVisibility() == 8 || this.f9710d.getVisibility() == 8) {
            ImageView imageView = this.f9713g;
            fA = ((imageView == null || imageView.getVisibility() == 8) && this.f9712f.getVisibility() == 8) ? com.alibaba.felin.core.listitem.a.a(48.0f) : com.alibaba.felin.core.listitem.a.a(56.0f);
        } else {
            fA = com.alibaba.felin.core.listitem.a.a(72.0f);
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec((int) fA, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f9715i = savedState.f9733a;
        this.f9716j = savedState.f9734b;
        this.f9717k = savedState.f9735c;
        this.f9718l = savedState.f9736d;
        this.f9719m = savedState.f9737e;
        this.f9720n = savedState.f9738f;
        this.f9721o = savedState.f9739g;
        this.f9726t = savedState.f9740h;
        this.f9732z = savedState.f9741i;
        this.A = savedState.f9742j;
        int i10 = savedState.f9743k;
        this.f9730x = i10;
        if (i10 != 0) {
            setIconResId(i10);
        }
        this.f9729w = savedState.f9744l;
        d();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f9733a = this.f9715i;
        savedState.f9734b = this.f9716j;
        savedState.f9735c = this.f9717k;
        savedState.f9736d = this.f9718l;
        savedState.f9737e = this.f9719m;
        savedState.f9738f = this.f9720n;
        savedState.f9739g = this.f9721o;
        savedState.f9740h = this.f9726t;
        savedState.f9741i = this.f9732z;
        savedState.f9742j = this.A;
        savedState.f9743k = this.f9730x;
        savedState.f9744l = this.f9729w;
        return savedState;
    }

    public void setCircularIconColor(@ColorInt int i10) {
        if (Color.alpha(i10) == 0) {
            i10 = this.B;
        }
        this.A = i10;
        this.f9712f.setCircleColor(i10);
    }

    public void setDisplayMode(int i10) {
        this.f9729w = i10;
        if (i10 == 1) {
            this.f9711e.setVisibility(0);
            this.f9712f.setVisibility(8);
            this.f9713g.setVisibility(8);
        } else if (i10 == 2) {
            this.f9711e.setVisibility(8);
            this.f9712f.setVisibility(0);
            this.f9713g.setVisibility(8);
        } else if (i10 != 3) {
            this.f9711e.setVisibility(8);
            this.f9712f.setVisibility(8);
            this.f9713g.setVisibility(8);
        } else {
            this.f9711e.setVisibility(8);
            this.f9712f.setVisibility(8);
            this.f9713g.setVisibility(0);
        }
        a();
    }

    public void setIconColor(@ColorInt int i10) {
        this.f9732z = i10;
        if (this.f9729w == 1 && this.f9711e.getDrawable() != null) {
            com.alibaba.felin.core.listitem.a.c(this.f9711e, Color.alpha(this.f9732z) == 0 ? this.B : this.f9732z);
            return;
        }
        if (this.f9729w != 2 || this.f9712f.getIconDrawable() == null) {
            return;
        }
        this.f9712f.setMask(Color.alpha(this.f9732z) == 0);
        Drawable drawableD = p1.a.d(this.f9712f.getIconDrawable());
        p1.a.b.g(drawableD, Color.alpha(this.f9732z) == 0 ? -1 : this.f9732z);
        this.f9712f.setIconDrawable(drawableD);
    }

    public void setIconResId(@DrawableRes int i10) {
        this.f9730x = i10;
        setIconDrawable(i10 != -1 ? AppCompatResources.getDrawable(getContext(), this.f9730x) : null);
    }

    public void setMenu(androidx.appcompat.view.menu.b bVar) {
        this.f9715i = -1;
        this.f9714h.setMenuCallback(new a());
        this.f9714h.reset(bVar, this.f9716j);
        a();
    }

    public void setMenuActionColor(@ColorInt int i10) {
        if (Color.alpha(i10) == 0) {
            i10 = this.B;
        }
        this.f9717k = i10;
        this.f9714h.setActionIconColor(i10);
    }

    public void setMenuItemsRoom(int i10) {
        this.f9716j = i10;
        this.f9714h.reset(this.f9715i, i10);
        a();
    }

    public void setMenuOverflowColor(@ColorInt int i10) {
        if (Color.alpha(i10) == 0) {
            i10 = this.B;
        }
        this.f9718l = i10;
        this.f9714h.setOverflowColor(i10);
    }

    public void setMultiline(boolean z10) {
        this.f9721o = z10;
        if (z10) {
            this.f9724r = (int) com.alibaba.felin.core.listitem.a.a(4.0f);
            this.f9707a.setGravity(48);
            ((FrameLayout.LayoutParams) this.f9711e.getLayoutParams()).gravity = 48;
            ((FrameLayout.LayoutParams) this.f9712f.getLayoutParams()).gravity = 48;
            ((FrameLayout.LayoutParams) this.f9713g.getLayoutParams()).gravity = 48;
            this.f9709c.setMaxLines(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
            this.f9710d.setMaxLines(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        } else {
            this.f9724r = 0;
            this.f9707a.setGravity(16);
            ((FrameLayout.LayoutParams) this.f9711e.getLayoutParams()).gravity = 8388627;
            ((FrameLayout.LayoutParams) this.f9712f.getLayoutParams()).gravity = 8388627;
            ((FrameLayout.LayoutParams) this.f9713g.getLayoutParams()).gravity = 8388627;
            this.f9709c.setMaxLines(1);
            this.f9710d.setMaxLines(1);
        }
        a();
    }

    public void setOnMenuItemClickListener(c cVar) {
    }

    public void setSubtitle(String str) {
        this.f9720n = str;
        this.f9710d.setText(str);
        this.f9710d.setVisibility(TextUtils.isEmpty(this.f9720n) ? 8 : 0);
    }

    public void setTitle(String str) {
        this.f9719m = str;
        this.f9709c.setText(str);
        this.f9709c.setVisibility(TextUtils.isEmpty(this.f9719m) ? 8 : 0);
    }

    public MDListItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9715i = -1;
        b(attributeSet);
    }

    public void setSubtitle(@StringRes int i10) {
        String string = getContext().getString(i10);
        this.f9720n = string;
        this.f9710d.setText(string);
        this.f9710d.setVisibility(TextUtils.isEmpty(this.f9720n) ? 8 : 0);
    }

    public void setTitle(@StringRes int i10) {
        String string = getContext().getString(i10);
        this.f9719m = string;
        this.f9709c.setText(string);
        this.f9709c.setVisibility(TextUtils.isEmpty(this.f9719m) ? 8 : 0);
    }
}
