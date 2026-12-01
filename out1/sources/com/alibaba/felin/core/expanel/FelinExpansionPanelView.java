package com.alibaba.felin.core.expanel;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.core.widget.NestedScrollView;
import ui.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinExpansionPanelView extends CardView implements View.OnClickListener {
    public static final int ROTATE_ANIM_DURATION = 200;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final FrameLayout.LayoutParams f9579p = new FrameLayout.LayoutParams(-1, -2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearInterpolator f9580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f9581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f9582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public NestedScrollView f9583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f9584j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f9585k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f9586l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Button f9587m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Button f9588n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9589o;

    public FelinExpansionPanelView(Context context) {
        super(context);
        this.f9580f = new LinearInterpolator();
        init(context);
    }

    public final void a(boolean z10) {
        d1 d1VarA = ViewCompat.a(this.f9585k);
        float f10 = z10 ? 180.0f : 0.0f;
        View view = d1VarA.f1952a.get();
        if (view != null) {
            view.animate().rotationX(f10);
        }
        d1VarA.i();
        d1VarA.c(200L);
        d1VarA.d(this.f9580f);
        d1VarA.g();
    }

    public void collapse() {
        if (isEnabled()) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = 0;
                layoutParams2.bottomMargin = 0;
            } else if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams3.topMargin = 0;
                layoutParams3.bottomMargin = 0;
            } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams4.topMargin = 0;
                layoutParams4.bottomMargin = 0;
            }
            a(false);
            this.f9584j.setVisibility(8);
        }
    }

    public void displayProgress(boolean z10) {
        if (z10) {
            this.f9586l.setVisibility(0);
            setEnabled(false);
        } else {
            setEnabled(true);
            this.f9586l.setVisibility(4);
        }
    }

    public void enableExpansion(boolean z10) {
        this.f9589o = z10;
    }

    public void expand() {
        if (isEnabled()) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = 20;
                layoutParams2.bottomMargin = 20;
            } else if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams3.topMargin = 20;
                layoutParams3.bottomMargin = 20;
            } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams4.topMargin = 20;
                layoutParams4.bottomMargin = 20;
            }
            a(true);
            this.f9584j.setVisibility(0);
        }
    }

    public void hideSubTitle() {
        this.f9582h.setVisibility(8);
    }

    public void init(Context context) {
        addView(View.inflate(context, 2131559251, null));
        setRadius(0.0f);
        setUseCompatPadding(false);
        setPreventCornerOverlap(false);
        setLayoutTransition(new LayoutTransition());
        getLayoutTransition().enableTransitionType(4);
        this.f9581g = (TextView) findViewById(2131363428);
        this.f9582h = (TextView) findViewById(2131363427);
        this.f9583i = (NestedScrollView) findViewById(2131363422);
        View viewFindViewById = findViewById(2131363424);
        this.f9584j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f9585k = findViewById(2131363423);
        this.f9586l = findViewById(2131363426);
        this.f9587m = (Button) findViewById(2131365276);
        this.f9588n = (Button) findViewById(2131365277);
        this.f9587m.setOnClickListener(this);
        this.f9588n.setOnClickListener(this);
        findViewById(2131363425).setOnClickListener(this);
        displayProgress(false);
        enableExpansion(true);
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (isEnabled()) {
            int id = view.getId();
            if (id == 2131365276) {
                collapse();
                return;
            }
            if (id == 2131365277) {
                collapse();
            } else if (this.f9589o) {
                if (this.f9584j.isShown()) {
                    collapse();
                } else {
                    expand();
                }
            }
        }
    }

    public void setButtonsClickListener(a aVar) {
        this.f9588n.setVisibility(0);
        this.f9587m.setVisibility(0);
    }

    public void setContentView(View view) {
        setContentView(view, null);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f9587m.setEnabled(z10);
        this.f9588n.setEnabled(z10);
        findViewById(2131363425).setEnabled(z10);
        findViewById(2131363425).setClickable(z10);
    }

    public void setNegativeButton(CharSequence charSequence) {
        this.f9587m.setText(charSequence);
        this.f9587m.setVisibility(0);
    }

    public void setPositiveButton(CharSequence charSequence) {
        this.f9588n.setText(charSequence);
        this.f9588n.setVisibility(0);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f9582h.setText(charSequence);
        this.f9582h.setVisibility(0);
    }

    public void setTitle(CharSequence charSequence) {
        this.f9581g.setText(charSequence);
        this.f9581g.setVisibility(0);
    }

    public void setContentView(View view, FrameLayout.LayoutParams layoutParams) {
        this.f9583i.removeAllViews();
        NestedScrollView nestedScrollView = this.f9583i;
        if (layoutParams == null) {
            layoutParams = f9579p;
        }
        nestedScrollView.addView(view, layoutParams);
    }

    public void setNegativeButton(int i10) {
        this.f9587m.setText(i10);
        this.f9587m.setVisibility(0);
    }

    public void setPositiveButton(int i10) {
        this.f9588n.setText(i10);
        this.f9588n.setVisibility(0);
    }

    public void setSubtitle(int i10) {
        this.f9582h.setText(i10);
        this.f9582h.setVisibility(0);
    }

    public void setTitle(int i10) {
        this.f9581g.setText(i10);
        this.f9581g.setVisibility(0);
    }

    public FelinExpansionPanelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9580f = new LinearInterpolator();
        init(context);
    }

    public FelinExpansionPanelView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9580f = new LinearInterpolator();
        init(context);
    }
}
