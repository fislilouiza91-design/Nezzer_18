package com.aliexpress.component.photopickerv2.activity.product;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l0;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopickerv2.activity.IOnUpdateStatusForEachSource$CHOOSE_SOURCE;
import com.aliexpress.component.photopickerv2.activity.PhotoPickerHomeFragment;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.selectconfig.MultiSelectConfig;
import com.aliexpress.component.photopickerv2.presenter.IPickerPresenter;
import com.aliexpress.framework.base.AEBasicFragment;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import ke.i;
import ld0.h;
import od0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ProductImagePickerFragment extends AEBasicFragment implements h.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final int[] h = {2131891515};
    public static final int[] i = {2131891515, 2131891514, 2131891508};
    public MultiSelectConfig a;
    public IPickerPresenter b;
    public PhotoPickerHomeFragment c;
    public ViewPager d;
    public TabLayout e;
    public a f;
    public int g;

    public class a extends l0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int[] f;
        public final Resources g;
        public final HashMap<Integer, ProductListFragment> h;

        public a(FragmentManager fragmentManager, Resources resources, Boolean bool) {
            super(fragmentManager, 0);
            this.h = new HashMap<>();
            this.f = bool.booleanValue() ? ProductImagePickerFragment.i : ProductImagePickerFragment.h;
            this.g = resources;
        }

        public final Fragment e(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "911861008")) {
                return (Fragment) iSurgeon.surgeon$dispatch("911861008", new Object[]{this, Integer.valueOf(i)});
            }
            HashMap<Integer, ProductListFragment> map = this.h;
            ProductListFragment productListFragment = map.get(Integer.valueOf(i));
            if (productListFragment != null) {
                return productListFragment;
            }
            ProductImagePickerFragment productImagePickerFragment = ProductImagePickerFragment.this;
            ProductListFragment productListFragmentF2 = ProductListFragment.F2(i, productImagePickerFragment.a, productImagePickerFragment.b);
            map.put(Integer.valueOf(i), productListFragmentF2);
            return productListFragmentF2;
        }

        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "941724022") ? ((Integer) iSurgeon.surgeon$dispatch("941724022", new Object[]{this})).intValue() : this.f.length;
        }

        @Nullable
        public final CharSequence getPageTitle(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "462849824") ? (CharSequence) iSurgeon.surgeon$dispatch("462849824", new Object[]{this, Integer.valueOf(i)}) : this.g.getString(this.f[i]);
        }

        public final void refreshData() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "12784329")) {
                iSurgeon.surgeon$dispatch("12784329", new Object[]{this});
                return;
            }
            Iterator<ProductListFragment> it = this.h.values().iterator();
            while (it.hasNext()) {
                it.next().J2();
            }
        }
    }

    @Override // ld0.h.b
    public final void A(ImageItem imageItem, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2096139867")) {
            iSurgeon.surgeon$dispatch("-2096139867", new Object[]{this, imageItem, Integer.valueOf(i2)});
            return;
        }
        ArrayList<ImageItem> arrayListA = k.b.a();
        if (arrayListA.contains(imageItem)) {
            arrayListA.remove(imageItem);
        } else {
            arrayListA.add(imageItem);
        }
        if (arrayListA.size() == 1) {
            i.D("select_photo_page", "MediaChoose");
        }
        refreshData();
        this.c.J2(IOnUpdateStatusForEachSource$CHOOSE_SOURCE.AE_PRODUCT, imageItem.isVideo());
    }

    public final void E2(PhotoPickerHomeFragment photoPickerHomeFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-888533395")) {
            iSurgeon.surgeon$dispatch("-888533395", new Object[]{this, photoPickerHomeFragment});
        } else {
            this.c = photoPickerHomeFragment;
        }
    }

    @Override // ld0.h.b
    public final void h2(int i2, ImageItem imageItem, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080224130")) {
            iSurgeon.surgeon$dispatch("-1080224130", new Object[]{this, imageItem, Integer.valueOf(i2), Integer.valueOf(i3)});
        }
    }

    public final void onAttachFragment(Fragment fragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2122677266")) {
            iSurgeon.surgeon$dispatch("2122677266", new Object[]{this, fragment});
        } else if (fragment instanceof ProductListFragment) {
            ((ProductListFragment) fragment).I2(this);
        }
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875016577")) {
            iSurgeon.surgeon$dispatch("1875016577", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1461732052")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("1461732052", new Object[]{this})).booleanValue();
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.a = (MultiSelectConfig) arguments.getSerializable("MultiSelectConfig");
                IPickerPresenter iPickerPresenter = (IPickerPresenter) arguments.getSerializable("IPickerPresenter");
                this.b = iPickerPresenter;
                if (iPickerPresenter == null) {
                    MultiSelectConfig multiSelectConfig = this.a;
                }
            }
        }
        this.g = getContext().getSharedPreferences("feed_publish_author_key", 0).getInt("userType", 3);
    }

    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1895779997") ? (View) iSurgeon.surgeon$dispatch("-1895779997", new Object[]{this, layoutInflater, viewGroup, bundle}) : layoutInflater.inflate(2131560471, viewGroup, false);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782545818")) {
            iSurgeon.surgeon$dispatch("782545818", new Object[]{this, view, bundle});
            return;
        }
        super/*tf0.b*/.onViewCreated(view, bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-817137852")) {
            iSurgeon2.surgeon$dispatch("-817137852", new Object[]{this, view});
            return;
        }
        TabLayout tabLayoutFindViewById = view.findViewById(2131365423);
        this.e = tabLayoutFindViewById;
        if (this.g == 1) {
            tabLayoutFindViewById.setVisibility(8);
        }
        ViewPager viewPagerFindViewById = view.findViewById(2131365422);
        this.d = viewPagerFindViewById;
        viewPagerFindViewById.setOffscreenPageLimit(3);
        this.d.addOnPageChangeListener(new kd0.a());
        this.e.setupWithViewPager(this.d);
        a aVar = new a(getChildFragmentManager(), getResources(), Boolean.valueOf(this.g != 1));
        this.f = aVar;
        this.d.setAdapter(aVar);
        if (this.g == 1) {
            i.D("select_photo_page", "myproducts_click");
        } else {
            i.D("select_photo_page", "wishlist_click");
        }
    }

    public final void refreshData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1992648457")) {
            iSurgeon.surgeon$dispatch("-1992648457", new Object[]{this});
        } else {
            this.f.refreshData();
        }
    }
}
