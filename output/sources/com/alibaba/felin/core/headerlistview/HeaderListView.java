package com.alibaba.felin.core.headerlistview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import xi.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class HeaderListView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ListView f11734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RelativeLayout f11735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f11736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbsListView.OnScrollListener f11737d;

    public class a implements AbsListView.OnScrollListener {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11741d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11742e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f11743f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11738a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f11739b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f11740c = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f11744g = false;

        public a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i12, int i13, int i14) {
            int iMax;
            int i15;
            HeaderListView headerListView = HeaderListView.this;
            if (headerListView.f11737d != null) {
                headerListView.f11737d.onScroll(absListView, i12, i13, i14);
            }
            if (this.f11744g) {
                int headerViewsCount = i12 - headerListView.f11734a.getHeaderViewsCount();
                if (headerViewsCount < 0) {
                    headerListView.f11735b.removeAllViews();
                    return;
                }
                if (i13 > 0 && headerListView.f11735b.getChildAt(0) == null) {
                    HeaderListView headerListView2 = HeaderListView.this;
                    if (headerListView2.f11735b.getChildAt(0) != null) {
                        headerListView2.f11735b.removeViewAt(0);
                    }
                    HeaderListView.access$100(headerListView2);
                    throw null;
                }
                if (i13 == 0) {
                    iMax = -1;
                } else {
                    int top = headerListView.f11734a.getChildAt(0).getTop();
                    int i16 = 0;
                    while (i16 < i13 && top < headerListView.f11735b.getHeight()) {
                        top += headerListView.f11734a.getChildAt(i16).getHeight();
                        i16++;
                    }
                    iMax = Math.max(headerViewsCount, (i16 + headerViewsCount) - 1);
                }
                if (i14 > 0 && -1 != iMax) {
                    this.f11738a = iMax - (-1);
                    HeaderListView.access$100(headerListView);
                    throw null;
                }
                if (this.f11739b) {
                    int top2 = iMax >= headerViewsCount ? headerListView.f11734a.getChildAt(iMax - headerViewsCount).getTop() : 0;
                    if (!this.f11740c) {
                        if (this.f11738a > 0) {
                            this.f11741d = iMax >= headerViewsCount ? headerListView.f11734a.getChildAt(iMax - headerViewsCount).getMeasuredHeight() : 0;
                        }
                        View childAt = headerListView.f11735b.getChildAt(0);
                        this.f11743f = childAt;
                        this.f11742e = childAt != null ? childAt.getMeasuredHeight() : headerListView.f11735b.getHeight();
                        if (this.f11738a < 0) {
                            this.f11741d = headerListView.f11735b.getChildCount() > 0 ? headerListView.f11735b.getChildAt(0).getMeasuredHeight() : 0;
                            headerListView.f11735b.scrollTo(0, this.f11742e);
                        }
                        this.f11740c = this.f11743f != null && this.f11742e > 0 && this.f11741d > 0;
                    }
                    if (this.f11740c) {
                        int iAbs = Math.abs(top2) * (this.f11742e - this.f11741d) * this.f11738a;
                        int i17 = this.f11738a;
                        i15 = (iAbs / (i17 < 0 ? this.f11741d : this.f11742e)) + (i17 > 0 ? this.f11741d : this.f11742e);
                    } else {
                        i15 = 0;
                    }
                    headerListView.f11735b.scrollTo(0, -Math.min(0, top2 - i15));
                    if (!this.f11740c || i15 == headerListView.f11735b.getLayoutParams().height) {
                        return;
                    }
                    if (this.f11738a < 0) {
                        throw null;
                    }
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f11743f.getLayoutParams();
                    layoutParams.topMargin = i15 - layoutParams.height;
                    headerListView.f11735b.getLayoutParams().height = i15;
                    headerListView.f11735b.requestLayout();
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i12) {
            HeaderListView headerListView = HeaderListView.this;
            if (headerListView.f11737d != null) {
                headerListView.f11737d.onScrollStateChanged(absListView, i12);
            }
            this.f11744g = true;
        }
    }

    public HeaderListView(Context context) {
        super(context);
        a(context);
    }

    public static /* synthetic */ b access$100(HeaderListView headerListView) {
        headerListView.getClass();
        return null;
    }

    public final void a(Context context) {
        this.f11734a = (ListView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(2131559303, (ViewGroup) null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        this.f11734a.setLayoutParams(layoutParams);
        this.f11734a.setOnScrollListener(new a());
        this.f11734a.setVerticalScrollBarEnabled(true);
        this.f11734a.setOnItemClickListener(new xi.a(this));
        addView(this.f11734a);
        this.f11735b = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(10);
        this.f11735b.setLayoutParams(layoutParams2);
        this.f11735b.setGravity(80);
        addView(this.f11735b);
    }

    public void addFooterView(View view) {
        this.f11734a.addFooterView(view);
    }

    public void addHeaderView(View view) {
        this.f11734a.addHeaderView(view);
    }

    public ListView getListView() {
        return this.f11734a;
    }

    public View getmHeaderConvertView() {
        return this.f11736c;
    }

    public void removeFooterView(View view) {
        this.f11734a.removeFooterView(view);
    }

    public void removeHeaderView(View view) {
        this.f11734a.removeHeaderView(view);
    }

    public void setAdapter(b bVar) {
        this.f11734a.setAdapter((ListAdapter) bVar);
    }

    public void setListNoDivider() {
        ListView listView = this.f11734a;
        if (listView != null) {
            listView.setDivider(null);
            this.f11734a.setDividerHeight(0);
        }
    }

    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.f11737d = onScrollListener;
    }

    public HeaderListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }
}
