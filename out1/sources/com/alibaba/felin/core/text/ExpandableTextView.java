package com.alibaba.felin.core.text;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserView;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ExpandableTextView extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f10233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f10234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SparseBooleanArray f10238l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10239m;
    protected ImageButton mButton;
    protected TextView mTv;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.clearAnimation();
            expandableTextView.f10237k = false;
            ExpandableTextView.access$300(expandableTextView);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.mTv.setAlpha(expandableTextView.f10236j);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.f10232f = expandableTextView.getHeight() - expandableTextView.mTv.getHeight();
        }
    }

    public class c extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ExpandableTextView f10242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10244c;

        public c(ExpandableTextView expandableTextView, int i10, int i11) {
            this.f10242a = expandableTextView;
            this.f10243b = i10;
            this.f10244c = i11;
            setDuration(ExpandableTextView.this.f10235i);
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            int i10 = this.f10244c;
            int i11 = this.f10243b;
            int i12 = (int) (((i10 - i11) * f10) + i11);
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.mTv.setMaxHeight(i12 - expandableTextView.f10232f);
            if (Float.compare(expandableTextView.f10236j, 1.0f) != 0) {
                expandableTextView.mTv.setAlpha(((1.0f - expandableTextView.f10236j) * f10) + expandableTextView.f10236j);
            }
            ExpandableTextView expandableTextView2 = this.f10242a;
            expandableTextView2.getLayoutParams().height = i12;
            expandableTextView2.requestLayout();
        }

        @Override // android.view.animation.Animation
        public final boolean willChangeBounds() {
            return true;
        }
    }

    public interface d {
    }

    public ExpandableTextView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ d access$300(ExpandableTextView expandableTextView) {
        expandableTextView.getClass();
        return null;
    }

    public final void a(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.O0);
        this.f10231e = typedArrayObtainStyledAttributes.getInt(4, 8);
        this.f10235i = typedArrayObtainStyledAttributes.getInt(1, 300);
        this.f10236j = typedArrayObtainStyledAttributes.getFloat(0, 0.7f);
        this.f10233g = typedArrayObtainStyledAttributes.getDrawable(3);
        this.f10234h = typedArrayObtainStyledAttributes.getDrawable(2);
        if (this.f10233g == null) {
            Context context = getContext();
            this.f10233g = context.getResources().getDrawable(2131231902, context.getTheme());
        }
        if (this.f10234h == null) {
            Context context2 = getContext();
            this.f10234h = context2.getResources().getDrawable(2131231901, context2.getTheme());
        }
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        setVisibility(8);
    }

    @Nullable
    public CharSequence getText() {
        TextView textView = this.mTv;
        return textView == null ? CodeInputView.EMPTY_TEXT : textView.getText();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.mButton.getVisibility() != 0) {
            return;
        }
        boolean z10 = this.f10228b;
        this.f10228b = !z10;
        this.mButton.setImageDrawable(!z10 ? this.f10233g : this.f10234h);
        SparseBooleanArray sparseBooleanArray = this.f10238l;
        if (sparseBooleanArray != null) {
            sparseBooleanArray.put(this.f10239m, this.f10228b);
        }
        this.f10237k = true;
        c cVar = this.f10228b ? new c(this, getHeight(), this.f10229c) : new c(this, getHeight(), (getHeight() + this.f10230d) - this.mTv.getHeight());
        cVar.setFillAfter(true);
        cVar.setAnimationListener(new a());
        clearAnimation();
        startAnimation(cVar);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        TextView textView = (TextView) findViewById(2131363315);
        this.mTv = textView;
        textView.setOnClickListener(this);
        ImageButton imageButton = (ImageButton) findViewById(2131363313);
        this.mButton = imageButton;
        imageButton.setImageDrawable(this.f10228b ? this.f10233g : this.f10234h);
        this.mButton.setOnClickListener(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f10237k;
    }

    @Override // android.widget.LinearLayout, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onMeasure(int i10, int i11) {
        if (!this.f10227a || getVisibility() == 8) {
            super.onMeasure(i10, i11);
            return;
        }
        this.f10227a = false;
        this.mButton.setVisibility(8);
        this.mTv.setMaxLines(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        super.onMeasure(i10, i11);
        if (this.mTv.getLineCount() <= this.f10231e) {
            return;
        }
        TextView textView = this.mTv;
        this.f10230d = textView.getCompoundPaddingBottom() + textView.getCompoundPaddingTop() + textView.getLayout().getLineTop(textView.getLineCount());
        if (this.f10228b) {
            this.mTv.setMaxLines(this.f10231e);
        }
        this.mButton.setVisibility(0);
        super.onMeasure(i10, i11);
        if (this.f10228b) {
            this.mTv.post(new b());
            this.f10229c = getMeasuredHeight();
        }
    }

    public void setOnExpandStateChangeListener(@Nullable d dVar) {
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("ExpandableTextView only supports Vertical Orientation.");
        }
        super.setOrientation(i10);
    }

    public void setText(@Nullable CharSequence charSequence) {
        this.f10227a = true;
        this.mTv.setText(charSequence);
        setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public ExpandableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10228b = true;
        a(attributeSet);
    }

    public void setText(@Nullable CharSequence charSequence, @NonNull SparseBooleanArray sparseBooleanArray, int i10) {
        this.f10238l = sparseBooleanArray;
        this.f10239m = i10;
        boolean z10 = sparseBooleanArray.get(i10, true);
        clearAnimation();
        this.f10228b = z10;
        this.mButton.setImageDrawable(z10 ? this.f10233g : this.f10234h);
        setText(charSequence);
        getLayoutParams().height = -2;
        requestLayout();
    }

    @TargetApi(11)
    public ExpandableTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10228b = true;
        a(attributeSet);
    }
}
