package com.aliexpress.component.photopickerv2.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopickerv2.activity.multi.config.CustomImgPickerPresenter;
import com.aliexpress.component.photopickerv2.activity.product.ProductImagePickerFragment;
import com.aliexpress.component.photopickerv2.bean.ImageItem;
import com.aliexpress.component.photopickerv2.bean.PickerError;
import com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarMenuView;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.i;
import od0.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/component/photopickerv2/activity/PhotoPickerHomeFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "photo_picker_release"}, k = 1, mv = {1, 4, 0})
@SuppressLint({"RestrictedApi"})
public final class PhotoPickerHomeFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public BottomNavigationView a;
    public int c;
    public int d;
    public int e;
    public Fragment g;
    public nd0.a h;
    public OnImagePickCompleteListener2 i;
    public Toolbar j;
    public TextView k;
    public final HashMap<Integer, TextView> b = new HashMap<>();
    public final HashMap<Integer, Fragment> f = new HashMap<>();

    public PhotoPickerHomeFragment() {
        k.b.a().clear();
    }

    public final List<NavigationBarItemView> E2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1170063928")) {
            return (List) iSurgeon.surgeon$dispatch("-1170063928", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        BottomNavigationView bottomNavigationView = this.a;
        if (bottomNavigationView == null) {
            i.o("bottomNavigationView");
            throw null;
        }
        int size = bottomNavigationView.getMenu().size();
        for (int i = 0; i < size; i++) {
            BottomNavigationView bottomNavigationView2 = this.a;
            if (bottomNavigationView2 == null) {
                i.o("bottomNavigationView");
                throw null;
            }
            NavigationBarItemView navigationBarItemViewFindItemViewAt = bottomNavigationView2.findItemViewAt(i);
            if (navigationBarItemViewFindItemViewAt == null) {
                i.m();
                throw null;
            }
            i.b(navigationBarItemViewFindItemViewAt, "bottomNavigationView.findItemViewAt(i)!!");
            arrayList.add(i, navigationBarItemViewFindItemViewAt);
        }
        return arrayList;
    }

    public final void F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759384948")) {
            iSurgeon.surgeon$dispatch("-759384948", new Object[]{this});
            return;
        }
        OnImagePickCompleteListener2 onImagePickCompleteListener2 = this.i;
        if (onImagePickCompleteListener2 != null) {
            onImagePickCompleteListener2.onPickFailed(PickerError.CANCEL);
        } else {
            i.o("mCallBack");
            throw null;
        }
    }

    public final void G2(@NotNull OnImagePickCompleteListener2 onImagePickCompleteListener2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-528008503")) {
            iSurgeon.surgeon$dispatch("-528008503", new Object[]{this, onImagePickCompleteListener2});
        } else {
            this.i = onImagePickCompleteListener2;
        }
    }

    public final void H2(int i) {
        Fragment productImagePickerFragment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-800650875")) {
            iSurgeon.surgeon$dispatch("-800650875", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        ke.i.D(getPage(), i == 2131365420 ? "camera_roll_click" : "aliexpress_click");
        FragmentManager childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.b bVar = new androidx.fragment.app.b(childFragmentManager);
        Fragment fragment = this.g;
        if (fragment != null) {
            bVar.h(fragment);
        }
        HashMap<Integer, Fragment> map = this.f;
        Fragment fragment2 = map.get(Integer.valueOf(i));
        if (fragment2 == null) {
            if (i == 2131365420) {
                nd0.a aVar = this.h;
                if (aVar == null) {
                    i.o("mBuilder");
                    throw null;
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1675292443")) {
                    productImagePickerFragment = (Fragment) iSurgeon2.surgeon$dispatch("1675292443", new Object[]{this, aVar});
                } else {
                    productImagePickerFragment = aVar.d(null);
                    i.b(productImagePickerFragment, "builder.pickWithFragment(null)");
                }
            } else {
                nd0.a aVar2 = this.h;
                if (aVar2 == null) {
                    i.o("mBuilder");
                    throw null;
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "902100641")) {
                    productImagePickerFragment = (Fragment) iSurgeon3.surgeon$dispatch("902100641", new Object[]{this, aVar2});
                } else {
                    productImagePickerFragment = new ProductImagePickerFragment();
                    productImagePickerFragment.E2(this);
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("MultiSelectConfig", aVar2.b());
                    bundle.putSerializable("IPickerPresenter", aVar2.a());
                    productImagePickerFragment.setArguments(bundle);
                }
            }
            fragment2 = productImagePickerFragment;
            map.put(Integer.valueOf(i), fragment2);
        }
        if (!fragment2.isAdded()) {
            bVar.g(2131365414, fragment2, (String) null, 1);
        }
        bVar.m(fragment2);
        bVar.o(true);
        this.g = fragment2;
    }

    public final void I2(TextView textView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1562527283")) {
            iSurgeon.surgeon$dispatch("-1562527283", new Object[]{this, textView, Integer.valueOf(i)});
            return;
        }
        if (textView != null) {
            if (i <= 0) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(String.valueOf(i));
            }
        }
    }

    public final void J2(@NotNull IOnUpdateStatusForEachSource$CHOOSE_SOURCE iOnUpdateStatusForEachSource$CHOOSE_SOURCE, boolean z) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934133269")) {
            iSurgeon.surgeon$dispatch("-934133269", new Object[]{this, iOnUpdateStatusForEachSource$CHOOSE_SOURCE, Boolean.valueOf(z)});
            return;
        }
        i.g(iOnUpdateStatusForEachSource$CHOOSE_SOURCE, "from");
        Toolbar toolbar = this.j;
        if (toolbar == null) {
            i.o("toolbar_actionbar");
            throw null;
        }
        k kVar = k.b;
        if (kVar.a().size() == 0) {
            string = getResources().getString(2131891512);
        } else {
            string = z ? MessageFormat.format(getResources().getString(2131891513), InitSecurityBridge.BLANK_STRING, 1) : MessageFormat.format(getResources().getString(2131891511), InitSecurityBridge.BLANK_STRING, Integer.valueOf(kVar.a().size()));
        }
        toolbar.setTitle(string);
        TextView textView = this.k;
        if (textView == null) {
            i.o("picker_btn_home_next");
            throw null;
        }
        textView.setEnabled(kVar.a().size() > 0);
        int i = a.a[iOnUpdateStatusForEachSource$CHOOSE_SOURCE.ordinal()];
        HashMap<Integer, TextView> map = this.b;
        HashMap<Integer, Fragment> map2 = this.f;
        if (i == 1) {
            com.aliexpress.component.photopickerv2.activity.multi.a aVar = (com.aliexpress.component.photopickerv2.activity.multi.a) map2.get(2131365420);
            if (aVar != null) {
                aVar.refreshData();
            }
            this.d = (kVar.a().size() - this.e) + this.d;
            I2(map.get(2131365419), this.d);
            this.e = kVar.a().size();
            return;
        }
        if (i != 2) {
            return;
        }
        ProductImagePickerFragment productImagePickerFragment = map2.get(2131365419);
        if (productImagePickerFragment != null) {
            productImagePickerFragment.refreshData();
        }
        this.c = (kVar.a().size() - this.e) + this.c;
        I2(map.get(2131365420), this.c);
        this.e = kVar.a().size();
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2054818307") ? (String) iSurgeon.surgeon$dispatch("-2054818307", new Object[]{this}) : "select_photo_page";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1480309001")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1480309001", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onAttachFragment(@Nullable Fragment fragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1442967334")) {
            iSurgeon.surgeon$dispatch("1442967334", new Object[]{this, fragment});
            return;
        }
        if (fragment instanceof ProductImagePickerFragment) {
            ((ProductImagePickerFragment) fragment).E2(this);
        } else if (fragment instanceof com.aliexpress.component.photopickerv2.activity.multi.a) {
            com.aliexpress.component.photopickerv2.activity.multi.a aVar = (com.aliexpress.component.photopickerv2.activity.multi.a) fragment;
            aVar.i3(this);
            aVar.h3(new OnImagePickCompleteListener2() { // from class: com.aliexpress.component.photopickerv2.activity.PhotoPickerHomeFragment.onAttachFragment.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener
                public void onImagePickComplete(@NotNull ArrayList<ImageItem> items) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-651236969")) {
                        iSurgeon2.surgeon$dispatch("-651236969", new Object[]{this, items});
                    } else {
                        i.g(items, "items");
                    }
                }

                @Override // com.aliexpress.component.photopickerv2.data.OnImagePickCompleteListener2
                public void onPickFailed(@NotNull PickerError error) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "258944366")) {
                        iSurgeon2.surgeon$dispatch("258944366", new Object[]{this, error});
                        return;
                    }
                    i.g(error, "error");
                    k.b.a().clear();
                    OnImagePickCompleteListener2 onImagePickCompleteListener2 = PhotoPickerHomeFragment.this.i;
                    if (onImagePickCompleteListener2 != null) {
                        onImagePickCompleteListener2.onPickFailed(error);
                    } else {
                        i.o("mCallBack");
                        throw null;
                    }
                }
            });
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1906340489")) {
            return (View) iSurgeon.surgeon$dispatch("-1906340489", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.g(layoutInflater, "inflater");
        return layoutInflater.inflate(2131560468, viewGroup, false);
    }

    public final void onDestroyView() {
        super.onDestroyView();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1666747511")) {
            iSurgeon.surgeon$dispatch("-1666747511", new Object[]{this});
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980205050")) {
            iSurgeon.surgeon$dispatch("-1980205050", new Object[]{this, view, bundle});
            return;
        }
        i.g(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        BottomNavigationView bottomNavigationViewFindViewById = view.findViewById(2131365421);
        i.b(bottomNavigationViewFindViewById, "view.findViewById(R.id.picker_nav_view_home)");
        this.a = bottomNavigationViewFindViewById;
        Toolbar toolbarFindViewById = view.findViewById(2131366871);
        i.b(toolbarFindViewById, "view.findViewById(R.id.toolbar_actionbar)");
        this.j = toolbarFindViewById;
        View viewFindViewById = view.findViewById(2131365412);
        i.b(viewFindViewById, "view.findViewById(R.id.picker_btn_home_next)");
        this.k = (TextView) viewFindViewById;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1867900520")) {
            iSurgeon2.surgeon$dispatch("1867900520", new Object[]{this});
        } else {
            Context context = getContext();
            if (context == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
            td0.k.b((Activity) context);
            Toolbar toolbar = this.j;
            if (toolbar == null) {
                i.o("toolbar_actionbar");
                throw null;
            }
            toolbar.setNavigationIcon(2131232187);
            Toolbar toolbar2 = this.j;
            if (toolbar2 == null) {
                i.o("toolbar_actionbar");
                throw null;
            }
            toolbar2.setTitle(getResources().getString(2131891512));
            Toolbar toolbar3 = this.j;
            if (toolbar3 == null) {
                i.o("toolbar_actionbar");
                throw null;
            }
            toolbar3.setNavigationOnClickListener(new c(this));
            TextView textView = this.k;
            if (textView == null) {
                i.o("picker_btn_home_next");
                throw null;
            }
            textView.setOnClickListener(new d(this));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-275927068")) {
            iSurgeon3.surgeon$dispatch("-275927068", new Object[]{this});
            return;
        }
        int iA = com.aliexpress.service.utils.a.a(getContext(), 4.0f);
        int iA2 = com.aliexpress.service.utils.a.a(getContext(), 1.0f);
        int iA3 = com.aliexpress.service.utils.a.a(getContext(), 12.0f);
        BottomNavigationView bottomNavigationView = this.a;
        if (bottomNavigationView == null) {
            i.o("bottomNavigationView");
            throw null;
        }
        bottomNavigationView.setCustomIconOrContainerMargin(true);
        BottomNavigationView bottomNavigationView2 = this.a;
        if (bottomNavigationView2 == null) {
            i.o("bottomNavigationView");
            throw null;
        }
        bottomNavigationView2.setCustomIconOrContainerMarginTop(iA);
        BottomNavigationView bottomNavigationView3 = this.a;
        if (bottomNavigationView3 == null) {
            i.o("bottomNavigationView");
            throw null;
        }
        bottomNavigationView3.setCustomIconOrContainerMarginBottom(iA2);
        BottomNavigationView bottomNavigationView4 = this.a;
        if (bottomNavigationView4 == null) {
            i.o("bottomNavigationView");
            throw null;
        }
        bottomNavigationView4.setItemPaddingBottom(0);
        BottomNavigationView bottomNavigationView5 = this.a;
        if (bottomNavigationView5 == null) {
            i.o("bottomNavigationView");
            throw null;
        }
        bottomNavigationView5.setLabelGroupMargin(0, 0, 0, iA3);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "2100131980")) {
            iSurgeon4.surgeon$dispatch("2100131980", new Object[]{this});
        } else {
            Iterator<NavigationBarItemView> it = E2().iterator();
            while (it.hasNext()) {
                it.next().setIconExactSize(com.aliexpress.service.utils.a.a(getContext(), 24.0f), com.aliexpress.service.utils.a.a(getContext(), 24.0f));
            }
            BottomNavigationView bottomNavigationView6 = this.a;
            if (bottomNavigationView6 == null) {
                i.o("bottomNavigationView");
                throw null;
            }
            NavigationBarMenuView menuView = bottomNavigationView6.getMenuView();
            if (menuView == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarMenuView");
            }
            menuView.updateMenuView();
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1036241779")) {
            iSurgeon5.surgeon$dispatch("-1036241779", new Object[]{this, 10, 10});
        } else {
            for (NavigationBarItemView navigationBarItemView : E2()) {
                ImageView icon = navigationBarItemView.getIcon();
                i.b(icon, "itemView.icon");
                Drawable drawable = icon.getDrawable();
                if (drawable != null) {
                    drawable.setBounds(0, 0, drawable.getMinimumWidth() + 10, drawable.getMinimumHeight() + 10);
                    navigationBarItemView.getSmallLabel().setCompoundDrawables(drawable, null, null, null);
                    TextView smallLabel = navigationBarItemView.getSmallLabel();
                    i.b(smallLabel, "itemView.smallLabel");
                    smallLabel.setCompoundDrawablePadding(10);
                    navigationBarItemView.getLargeLabel().setCompoundDrawables(drawable, null, null, null);
                    TextView largeLabel = navigationBarItemView.getLargeLabel();
                    i.b(largeLabel, "itemView.largeLabel");
                    largeLabel.setCompoundDrawablePadding(10);
                }
                FrameLayout iconContainer = navigationBarItemView.getIconContainer();
                i.b(iconContainer, "itemView.iconContainer");
                iconContainer.setVisibility(8);
            }
            BottomNavigationView bottomNavigationView7 = this.a;
            if (bottomNavigationView7 == null) {
                i.o("bottomNavigationView");
                throw null;
            }
            NavigationBarMenuView menuView2 = bottomNavigationView7.getMenuView();
            if (menuView2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarMenuView");
            }
            menuView2.updateMenuView();
        }
        BottomNavigationView bottomNavigationView8 = this.a;
        if (bottomNavigationView8 == null) {
            i.o("bottomNavigationView");
            throw null;
        }
        bottomNavigationView8.setOnItemSelectedListener(new b(this));
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "116924437")) {
            iSurgeon6.surgeon$dispatch("116924437", new Object[]{this});
        } else {
            Iterator<NavigationBarItemView> it2 = E2().iterator();
            while (it2.hasNext()) {
                ViewGroup viewGroup = (NavigationBarItemView) it2.next();
                View viewInflate = LayoutInflater.from(getContext()).inflate(2131560467, viewGroup, true);
                i.b(viewInflate, "LayoutInflater.from(cont…home_nav, itemView, true)");
                TextView textView2 = (TextView) viewInflate.findViewById(2131365230);
                i.b(textView2, "badgeTextView");
                ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                if (layoutParams == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = com.aliexpress.service.utils.a.a(getContext(), 8.0f);
                textView2.setLayoutParams(layoutParams2);
                textView2.setSelected(false);
                HashMap<Integer, TextView> map = this.b;
                MenuItemImpl itemData = viewGroup.getItemData();
                Integer numValueOf = itemData != null ? Integer.valueOf(itemData.getItemId()) : null;
                if (numValueOf == null) {
                    i.m();
                    throw null;
                }
                map.put(numValueOf, textView2);
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "708785712")) {
            iSurgeon7.surgeon$dispatch("708785712", new Object[]{this});
        } else {
            nd0.a aVarI = id0.a.i(new CustomImgPickerPresenter()).g().e().j().c(td0.d.a()).m().f().l().q().k().p().o().n().h().i();
            i.b(aVarI, "ImagePicker.withMulti(Cu…etMinVideoDuration(5000L)");
            this.h = aVarI;
        }
        H2(2131365420);
    }
}
