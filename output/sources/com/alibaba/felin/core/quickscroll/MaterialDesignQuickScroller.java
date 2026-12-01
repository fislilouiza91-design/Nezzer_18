package com.alibaba.felin.core.quickscroll;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.AbsListView;
import android.widget.ExpandableListView;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MaterialDesignQuickScroller extends View {
    public static final int TYPE_INDICATOR = 1;
    public static final int TYPE_MATERIAL = 2;
    public static final int TYPE_POPUP = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12053f;
    protected AlphaAnimation fadeInAnimation;
    protected AlphaAnimation fadeOutAnimation;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12054g;
    protected int groupPosition;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f12056i;
    protected boolean isInitialized;
    protected boolean isScrolling;
    protected int itemCount;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f12057j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f12058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12059l;
    protected ListView listView;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f12060m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f12061n;
    protected ScrollBar scrollBar;
    protected View scrollIndicator;
    protected TextView scrollIndicatorTextView;
    protected ScrollLine scrollLine;
    protected com.alibaba.felin.core.quickscroll.c scrollable;
    protected int type;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            MaterialDesignQuickScroller.this.isScrolling = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (MaterialDesignQuickScroller.this.isScrolling) {
                return motionEvent.getAction() == 2 || motionEvent.getAction() == 0;
            }
            return false;
        }
    }

    public class c implements AbsListView.OnScrollListener {
        public c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i12, int i13, int i14) {
            int i15;
            MaterialDesignQuickScroller materialDesignQuickScroller = MaterialDesignQuickScroller.this;
            if (materialDesignQuickScroller.isScrolling || materialDesignQuickScroller.scrollBar.getVisibility() != 0 || (i15 = i14 - i13) <= 0) {
                return;
            }
            materialDesignQuickScroller.moveHandlebar((materialDesignQuickScroller.getHeight() * i12) / i15);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i12) {
        }
    }

    public MaterialDesignQuickScroller(Context context) {
        super(context);
        this.isInitialized = false;
    }

    public void init(ListView listView, com.alibaba.felin.core.quickscroll.c cVar) {
        if (this.isInitialized) {
            return;
        }
        this.listView = listView;
        this.scrollable = cVar;
        this.groupPosition = -1;
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.fadeInAnimation = alphaAnimation;
        alphaAnimation.setFillAfter(true);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.fadeOutAnimation = alphaAnimation2;
        alphaAnimation2.setFillAfter(true);
        this.fadeOutAnimation.setAnimationListener(new a());
        this.isScrolling = false;
        this.listView.setOnTouchListener(new b());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setBackgroundColor(0);
        layoutParams.addRule(6, getId());
        layoutParams.addRule(8, getId());
        layoutParams.addRule(11);
        relativeLayout.setLayoutParams(layoutParams);
        int i12 = this.type;
        if (i12 == 0) {
            this.scrollIndicator = new PopupPin(getContext());
        } else if (i12 == 2) {
            this.scrollIndicator = new MaterialPin(getContext(), this.f12058k, this.f12059l, this.f12060m, this.f12061n);
            setFadeDuration(150L);
        } else {
            this.scrollIndicator = new HoloPin(getContext());
        }
        this.scrollIndicatorTextView = ((com.alibaba.felin.core.quickscroll.b) this.scrollIndicator).getTextView();
        relativeLayout.addView(this.scrollIndicator);
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        int i13 = this.f12052e;
        layoutParams2.width = i13;
        ScrollLine scrollLine = new ScrollLine(getContext());
        this.scrollLine = scrollLine;
        scrollLine.init(this.f12056i, i13);
        this.scrollLine.setVisibility(this.f12049b);
        this.scrollLine.setColor(this.f12057j);
        relativeLayout.addView(this.scrollLine);
        ScrollBar scrollBar = new ScrollBar(getContext());
        this.scrollBar = scrollBar;
        scrollBar.init(this.f12050c, this.f12051d, i13);
        this.scrollBar.setVisibility(this.f12048a);
        this.scrollBar.setHandlebarColor(this.f12053f, this.f12054g, this.f12055h);
        relativeLayout.addView(this.scrollBar);
        this.listView.setOnScrollListener(new c());
        this.isInitialized = true;
        ((ViewGroup) ViewGroup.class.cast(this.listView.getParent())).addView(relativeLayout);
    }

    public void moveHandlebar(float f12) {
        if (f12 < 10.0f) {
            f12 = 10.0f;
        } else if (f12 > (getHeight() - this.scrollBar.getHeight()) - 10) {
            f12 = (getHeight() - this.scrollBar.getHeight()) - 10;
        }
        d.b(this.scrollBar, f12);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ListAdapter adapter = this.listView.getAdapter();
        if (adapter == null) {
            return false;
        }
        if (adapter instanceof HeaderViewListAdapter) {
            adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
        }
        int count = adapter.getCount();
        this.itemCount = count;
        if (count == 0) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            int i12 = this.type;
            if (i12 == 1 || i12 == 2) {
                this.scrollIndicator.startAnimation(this.fadeInAnimation);
                this.scrollIndicator.setPadding(0, 0, getWidth(), 0);
            } else {
                this.scrollIndicator.startAnimation(this.fadeInAnimation);
            }
            scroll(motionEvent.getY());
            this.isScrolling = true;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                scroll(motionEvent.getY());
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        if (this.scrollBar.getVisibility() == 0) {
            this.scrollBar.setSelected(false);
        }
        this.scrollIndicator.startAnimation(this.fadeOutAnimation);
        return true;
    }

    public void scroll(float f12) {
        int packedPositionGroup;
        int i12 = this.type;
        float height = 0.0f;
        if (i12 == 2) {
            float height2 = (f12 - this.scrollIndicator.getHeight()) - (this.scrollBar.getHeight() / 2);
            if (height2 >= 0.0f) {
                height = f12 > ((float) (getHeight() - (this.scrollBar.getHeight() / 2))) ? (getHeight() - this.scrollBar.getHeight()) - this.scrollIndicator.getHeight() : height2;
            }
            d.b(this.scrollIndicator, height);
        } else if (i12 == 1) {
            float height3 = f12 - (this.scrollIndicator.getHeight() / 2);
            if (height3 >= 0.0f) {
                height = height3 > ((float) (getHeight() - this.scrollIndicator.getHeight())) ? getHeight() - this.scrollIndicator.getHeight() : height3;
            }
            d.b(this.scrollIndicator, height);
        }
        if (this.scrollBar.getVisibility() == 0) {
            this.scrollBar.setSelected(true);
            moveHandlebar(f12 - (this.scrollBar.getHeight() / 2));
        }
        int height4 = (int) ((f12 / getHeight()) * this.itemCount);
        ListView listView = this.listView;
        if ((listView instanceof ExpandableListView) && (packedPositionGroup = ExpandableListView.getPackedPositionGroup(((ExpandableListView) listView).getExpandableListPosition(height4))) != -1) {
            this.groupPosition = packedPositionGroup;
        }
        if (height4 < 0) {
            height4 = 0;
        } else {
            int i13 = this.itemCount;
            if (height4 >= i13) {
                height4 = i13 - 1;
            }
        }
        this.scrollIndicatorTextView.setText(this.scrollable.b(height4, this.groupPosition));
        this.listView.setSelection(this.scrollable.a(height4, this.groupPosition));
    }

    public void setFadeDuration(long j12) {
        this.fadeInAnimation.setDuration(j12);
        this.fadeOutAnimation.setDuration(j12);
    }

    public void setFixedSize(int i12) {
        this.scrollIndicatorTextView.setEms(i12);
    }

    public void setScrollBarVisible(int i12) {
        this.scrollBar.setVisibility(i12);
    }

    public void setScrollLineVisible(int i12) {
        this.scrollLine.setVisibility(i12);
    }

    public void setSize(int i12, int i13) {
        float f12 = getResources().getDisplayMetrics().density;
        this.scrollIndicatorTextView.getLayoutParams().width = (int) (i12 * f12);
        this.scrollIndicatorTextView.getLayoutParams().height = (int) (i13 * f12);
    }

    public void setTextPadding(int i12, int i13, int i14, int i15) {
        float f12 = getResources().getDisplayMetrics().density;
        this.scrollIndicatorTextView.setPadding((int) (i12 * f12), (int) (i13 * f12), (int) (i15 * f12), (int) (i14 * f12));
    }

    public void setTextSize(int i12, float f12) {
        this.scrollIndicatorTextView.setTextSize(i12, f12);
    }

    public MaterialDesignQuickScroller(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isInitialized = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25024g4);
        this.type = typedArrayObtainStyledAttributes.getInt(13, 2);
        this.f12048a = typedArrayObtainStyledAttributes.getInt(11, 0);
        this.f12049b = typedArrayObtainStyledAttributes.getInt(12, 0);
        this.f12050c = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, d.a(context, 8.0f));
        this.f12051d = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, d.a(context, 36.0f));
        this.f12052e = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, d.a(context, 30.0f));
        if (this.type != 2) {
            this.f12053f = typedArrayObtainStyledAttributes.getColor(4, Color.rgb(51, 181, 229));
            this.f12054g = typedArrayObtainStyledAttributes.getColor(5, Color.rgb(51, 181, 229));
            this.f12055h = typedArrayObtainStyledAttributes.getColor(6, Color.argb(128, 51, 181, 229));
        } else {
            this.f12053f = typedArrayObtainStyledAttributes.getColor(4, Color.rgb(58, 62, 74));
            this.f12054g = typedArrayObtainStyledAttributes.getColor(5, Color.rgb(58, 62, 74));
            this.f12055h = typedArrayObtainStyledAttributes.getColor(6, Color.argb(128, 58, 62, 74));
        }
        this.f12056i = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 2);
        this.f12057j = typedArrayObtainStyledAttributes.getColor(9, Color.argb(100, 64, 64, 64));
        this.f12058k = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, d.a(context, 88.0f));
        this.f12059l = typedArrayObtainStyledAttributes.getColor(0, Color.rgb(244, 67, 54));
        this.f12060m = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, d.a(context, 45.0f));
        this.f12061n = typedArrayObtainStyledAttributes.getColor(1, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    public MaterialDesignQuickScroller(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.isInitialized = false;
    }
}
