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
    public ListView f9625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RelativeLayout f9626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f9627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbsListView.OnScrollListener f9628d;

    public class a implements AbsListView.OnScrollListener {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9632d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f9633e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f9634f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9629a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f9630b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f9631c = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f9635g = false;

        public a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i10, int i11, int i12) {
            int iMax;
            int i13;
            HeaderListView headerListView = HeaderListView.this;
            if (headerListView.f9628d != null) {
                headerListView.f9628d.onScroll(absListView, i10, i11, i12);
            }
            if (this.f9635g) {
                int headerViewsCount = i10 - headerListView.f9625a.getHeaderViewsCount();
                if (headerViewsCount < 0) {
                    headerListView.f9626b.removeAllViews();
                    return;
                }
                if (i11 > 0 && headerListView.f9626b.getChildAt(0) == null) {
                    HeaderListView headerListView2 = HeaderListView.this;
                    if (headerListView2.f9626b.getChildAt(0) != null) {
                        headerListView2.f9626b.removeViewAt(0);
                    }
                    HeaderListView.access$100(headerListView2);
                    throw null;
                }
                if (i11 == 0) {
                    iMax = -1;
                } else {
                    int top = headerListView.f9625a.getChildAt(0).getTop();
                    int i14 = 0;
                    while (i14 < i11 && top < headerListView.f9626b.getHeight()) {
                        top += headerListView.f9625a.getChildAt(i14).getHeight();
                        i14++;
                    }
                    iMax = Math.max(headerViewsCount, (i14 + headerViewsCount) - 1);
                }
                if (i12 > 0 && -1 != iMax) {
                    this.f9629a = iMax - (-1);
                    HeaderListView.access$100(headerListView);
                    throw null;
                }
                if (this.f9630b) {
                    int top2 = iMax >= headerViewsCount ? headerListView.f9625a.getChildAt(iMax - headerViewsCount).getTop() : 0;
                    if (!this.f9631c) {
                        if (this.f9629a > 0) {
                            this.f9632d = iMax >= headerViewsCount ? headerListView.f9625a.getChildAt(iMax - headerViewsCount).getMeasuredHeight() : 0;
                        }
                        View childAt = headerListView.f9626b.getChildAt(0);
                        this.f9634f = childAt;
                        this.f9633e = childAt != null ? childAt.getMeasuredHeight() : headerListView.f9626b.getHeight();
                        if (this.f9629a < 0) {
                            this.f9632d = headerListView.f9626b.getChildCount() > 0 ? headerListView.f9626b.getChildAt(0).getMeasuredHeight() : 0;
                            headerListView.f9626b.scrollTo(0, this.f9633e);
                        }
                        this.f9631c = this.f9634f != null && this.f9633e > 0 && this.f9632d > 0;
                    }
                    if (this.f9631c) {
                        int iAbs = Math.abs(top2) * (this.f9633e - this.f9632d) * this.f9629a;
                        int i15 = this.f9629a;
                        i13 = (iAbs / (i15 < 0 ? this.f9632d : this.f9633e)) + (i15 > 0 ? this.f9632d : this.f9633e);
                    } else {
                        i13 = 0;
                    }
                    headerListView.f9626b.scrollTo(0, -Math.min(0, top2 - i13));
                    if (!this.f9631c || i13 == headerListView.f9626b.getLayoutParams().height) {
                        return;
                    }
                    if (this.f9629a < 0) {
                        throw null;
                    }
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f9634f.getLayoutParams();
                    layoutParams.topMargin = i13 - layoutParams.height;
                    headerListView.f9626b.getLayoutParams().height = i13;
                    headerListView.f9626b.requestLayout();
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i10) {
            HeaderListView headerListView = HeaderListView.this;
            if (headerListView.f9628d != null) {
                headerListView.f9628d.onScrollStateChanged(absListView, i10);
            }
            this.f9635g = true;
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
        this.f9625a = (ListView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(2131559303, (ViewGroup) null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        this.f9625a.setLayoutParams(layoutParams);
        this.f9625a.setOnScrollListener(new a());
        this.f9625a.setVerticalScrollBarEnabled(true);
        this.f9625a.setOnItemClickListener(new xi.a(this));
        addView(this.f9625a);
        this.f9626b = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(10);
        this.f9626b.setLayoutParams(layoutParams2);
        this.f9626b.setGravity(80);
        addView(this.f9626b);
    }

    public void addFooterView(View view) {
        this.f9625a.addFooterView(view);
    }

    public void addHeaderView(View view) {
        this.f9625a.addHeaderView(view);
    }

    public ListView getListView() {
        return this.f9625a;
    }

    public View getmHeaderConvertView() {
        return this.f9627c;
    }

    public void removeFooterView(View view) {
        this.f9625a.removeFooterView(view);
    }

    public void removeHeaderView(View view) {
        this.f9625a.removeHeaderView(view);
    }

    public void setAdapter(b bVar) {
        this.f9625a.setAdapter((ListAdapter) bVar);
    }

    public void setListNoDivider() {
        ListView listView = this.f9625a;
        if (listView != null) {
            listView.setDivider(null);
            this.f9625a.setDividerHeight(0);
        }
    }

    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.f9628d = onScrollListener;
    }

    public HeaderListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }
}
