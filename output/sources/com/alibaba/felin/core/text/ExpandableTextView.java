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

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ExpandableTextView extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f12342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f12343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12346k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SparseBooleanArray f12347l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12348m;
    protected ImageButton mButton;
    protected TextView mTv;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.clearAnimation();
            expandableTextView.f12346k = false;
            ExpandableTextView.access$300(expandableTextView);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.mTv.setAlpha(expandableTextView.f12345j);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.f12341f = expandableTextView.getHeight() - expandableTextView.mTv.getHeight();
        }
    }

    public class c extends Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ExpandableTextView f12351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f12353c;

        public c(ExpandableTextView expandableTextView, int i12, int i13) {
            this.f12351a = expandableTextView;
            this.f12352b = i12;
            this.f12353c = i13;
            setDuration(ExpandableTextView.this.f12344i);
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f12, Transformation transformation) {
            int i12 = this.f12353c;
            int i13 = this.f12352b;
            int i14 = (int) (((i12 - i13) * f12) + i13);
            ExpandableTextView expandableTextView = ExpandableTextView.this;
            expandableTextView.mTv.setMaxHeight(i14 - expandableTextView.f12341f);
            if (Float.compare(expandableTextView.f12345j, 1.0f) != 0) {
                expandableTextView.mTv.setAlpha(((1.0f - expandableTextView.f12345j) * f12) + expandableTextView.f12345j);
            }
            ExpandableTextView expandableTextView2 = this.f12351a;
            expandableTextView2.getLayoutParams().height = i14;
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
        this.f12340e = typedArrayObtainStyledAttributes.getInt(4, 8);
        this.f12344i = typedArrayObtainStyledAttributes.getInt(1, 300);
        this.f12345j = typedArrayObtainStyledAttributes.getFloat(0, 0.7f);
        this.f12342g = typedArrayObtainStyledAttributes.getDrawable(3);
        this.f12343h = typedArrayObtainStyledAttributes.getDrawable(2);
        if (this.f12342g == null) {
            Context context = getContext();
            this.f12342g = context.getResources().getDrawable(2131231902, context.getTheme());
        }
        if (this.f12343h == null) {
            Context context2 = getContext();
            this.f12343h = context2.getResources().getDrawable(2131231901, context2.getTheme());
        }
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(1);
        setVisibility(8);
    }

    @Nullable
    public CharSequence getText() {
        TextView textView = this.mTv;
        return textView == null ? "" : textView.getText();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.mButton.getVisibility() != 0) {
            return;
        }
        boolean z12 = this.f12337b;
        this.f12337b = !z12;
        this.mButton.setImageDrawable(!z12 ? this.f12342g : this.f12343h);
        SparseBooleanArray sparseBooleanArray = this.f12347l;
        if (sparseBooleanArray != null) {
            sparseBooleanArray.put(this.f12348m, this.f12337b);
        }
        this.f12346k = true;
        c cVar = this.f12337b ? new c(this, getHeight(), this.f12338c) : new c(this, getHeight(), (getHeight() + this.f12339d) - this.mTv.getHeight());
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
        imageButton.setImageDrawable(this.f12337b ? this.f12342g : this.f12343h);
        this.mButton.setOnClickListener(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f12346k;
    }

    @Override // android.widget.LinearLayout, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onMeasure(int i12, int i13) {
        if (!this.f12336a || getVisibility() == 8) {
            super.onMeasure(i12, i13);
            return;
        }
        this.f12336a = false;
        this.mButton.setVisibility(8);
        this.mTv.setMaxLines(Integer.MAX_VALUE);
        super.onMeasure(i12, i13);
        if (this.mTv.getLineCount() <= this.f12340e) {
            return;
        }
        TextView textView = this.mTv;
        this.f12339d = textView.getCompoundPaddingBottom() + textView.getCompoundPaddingTop() + textView.getLayout().getLineTop(textView.getLineCount());
        if (this.f12337b) {
            this.mTv.setMaxLines(this.f12340e);
        }
        this.mButton.setVisibility(0);
        super.onMeasure(i12, i13);
        if (this.f12337b) {
            this.mTv.post(new b());
            this.f12338c = getMeasuredHeight();
        }
    }

    public void setOnExpandStateChangeListener(@Nullable d dVar) {
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("ExpandableTextView only supports Vertical Orientation.");
        }
        super.setOrientation(i12);
    }

    public void setText(@Nullable CharSequence charSequence) {
        this.f12336a = true;
        this.mTv.setText(charSequence);
        setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public ExpandableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12337b = true;
        a(attributeSet);
    }

    public void setText(@Nullable CharSequence charSequence, @NonNull SparseBooleanArray sparseBooleanArray, int i12) {
        this.f12347l = sparseBooleanArray;
        this.f12348m = i12;
        boolean z12 = sparseBooleanArray.get(i12, true);
        clearAnimation();
        this.f12337b = z12;
        this.mButton.setImageDrawable(z12 ? this.f12342g : this.f12343h);
        setText(charSequence);
        getLayoutParams().height = -2;
        requestLayout();
    }

    @TargetApi(11)
    public ExpandableTextView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12337b = true;
        a(attributeSet);
    }
}
