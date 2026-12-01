package com.alibaba.felin.core.listitem;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPopupHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MDListItemMenuView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.appcompat.view.menu.b f9695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SupportMenuInflater f9696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MenuPopupHelper f9697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.appcompat.view.menu.b.a f9698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f9701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f9702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9703j;

    public class a implements Comparator<MenuItemImpl> {
        @Override // java.util.Comparator
        public final int compare(MenuItemImpl menuItemImpl, MenuItemImpl menuItemImpl2) {
            return Integer.valueOf(menuItemImpl.getOrder()).compareTo(Integer.valueOf(menuItemImpl2.getOrder()));
        }
    }

    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MenuItemImpl f9704a;

        public b(MenuItemImpl menuItemImpl) {
            this.f9704a = menuItemImpl;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MDListItemMenuView mDListItemMenuView = MDListItemMenuView.this;
            if (mDListItemMenuView.f9698e != null) {
                mDListItemMenuView.f9698e.onMenuItemSelected(mDListItemMenuView.f9695b, this.f9704a);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MDListItemMenuView.this.f9697d.show();
        }
    }

    public MDListItemMenuView(Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        if (this.f9696c == null) {
            this.f9696c = new SupportMenuInflater(getContext());
        }
        return this.f9696c;
    }

    private ImageView getOverflowActionView() {
        return (ImageView) LayoutInflater.from(getContext()).inflate(2131559951, (ViewGroup) this, false);
    }

    public final void a() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            com.alibaba.felin.core.listitem.a.c((ImageView) getChildAt(i10), this.f9699f);
            if (this.f9703j && i10 == getChildCount() - 1) {
                com.alibaba.felin.core.listitem.a.c((ImageView) getChildAt(i10), this.f9700g);
            }
        }
    }

    public void reset(@NonNull androidx.appcompat.view.menu.b bVar, int i10) {
        boolean z10;
        removeAllViews();
        this.f9695b = bVar;
        this.f9697d = new MenuPopupHelper(getContext(), this.f9695b, this);
        new ArrayList();
        this.f9702i = new ArrayList();
        this.f9701h = new ArrayList();
        androidx.appcompat.view.menu.b bVar2 = this.f9695b;
        bVar2.j();
        ArrayList<MenuItemImpl> arrayList = bVar2.f718i;
        this.f9701h = arrayList;
        androidx.appcompat.view.menu.b bVar3 = this.f9695b;
        bVar3.j();
        arrayList.addAll(bVar3.f719j);
        Collections.sort(this.f9701h, new a());
        ArrayList<MenuItemImpl> arrayList2 = this.f9701h;
        ArrayList arrayList3 = new ArrayList();
        for (MenuItemImpl menuItemImpl : arrayList2) {
            if (menuItemImpl.getIcon() != null && (menuItemImpl.requiresActionButton() || menuItemImpl.requestsActionButton())) {
                arrayList3.add(menuItemImpl);
            }
        }
        if (arrayList3.size() < this.f9701h.size() || i10 < arrayList3.size()) {
            i10--;
            z10 = true;
        } else {
            z10 = false;
        }
        ArrayList arrayList4 = new ArrayList();
        if (i10 > 0) {
            for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                MenuItemImpl menuItemImpl2 = (MenuItemImpl) arrayList3.get(i11);
                if (menuItemImpl2.getIcon() != null) {
                    ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(2131559950, (ViewGroup) this, false);
                    imageView.setImageDrawable(menuItemImpl2.getIcon());
                    com.alibaba.felin.core.listitem.a.c(imageView, this.f9699f);
                    addView(imageView);
                    this.f9702i.add(menuItemImpl2);
                    arrayList4.add(Integer.valueOf(menuItemImpl2.getItemId()));
                    imageView.setOnClickListener(new b(menuItemImpl2));
                    i10--;
                    if (i10 == 0) {
                        break;
                    }
                }
            }
        }
        this.f9703j = z10;
        if (z10) {
            ImageView overflowActionView = getOverflowActionView();
            overflowActionView.setImageResource(2131232983);
            com.alibaba.felin.core.listitem.a.c(overflowActionView, this.f9700g);
            addView(overflowActionView);
            overflowActionView.setOnClickListener(new c());
            this.f9695b.x(this.f9698e);
        }
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            this.f9695b.removeItem(((Integer) it.next()).intValue());
        }
    }

    public void setActionIconColor(int i10) {
        this.f9699f = i10;
        a();
    }

    public void setMenuCallback(androidx.appcompat.view.menu.b.a aVar) {
        this.f9698e = aVar;
    }

    public void setOverflowColor(int i10) {
        this.f9700g = i10;
        a();
    }

    public MDListItemMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9694a = -1;
        this.f9702i = new ArrayList();
        new ArrayList();
        this.f9703j = false;
        int iB = com.alibaba.felin.core.listitem.a.b(getContext());
        this.f9699f = iB;
        this.f9700g = iB;
    }

    public void reset(int i10, int i11) {
        this.f9694a = i10;
        removeAllViews();
        if (this.f9694a == -1) {
            return;
        }
        androidx.appcompat.view.menu.b bVar = new androidx.appcompat.view.menu.b(getContext());
        getMenuInflater().inflate(this.f9694a, bVar);
        reset(bVar, i11);
    }
}
