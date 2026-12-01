package com.aliexpress.component.countrypicker;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StyleRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l0;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.common.pojo.Country;
import com.aliexpress.framework.api.pojo.AddressI18nMap;
import com.aliexpress.framework.api.pojo.AddressNode;
import com.aliexpress.framework.api.pojo.AddressNodesResult;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.task.task.BusinessResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ShippingAddressSelectActivity extends AEBasicActivity implements View.OnClickListener, SelectCountryFragment.b, SelectProvinceFragment.b, SelectCityFragment.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int ACTION_HIDE_FAIL = 4;
    public static final int ACTION_HIDE_LOADING = 2;
    public static final int ACTION_SHOW_FAIL = 3;
    public static final int ACTION_SHOW_LOADING = 1;
    public static final String EXTRA_SHIPPING_ADDRESS_CUSTOM_CITY_CODE_LIST = "EXTRA_SHIPPING_ADDRESS_CUSTOM_CITY_CODE_LIST";
    public static final String EXTRA_SHIPPING_ADDRESS_CUSTOM_COUNTRY_CODE_LIST = "EXTRA_SHIPPING_ADDRESS_CUSTOM_COUNTRY_CODE_LIST";
    public static final String EXTRA_SHIPPING_ADDRESS_CUSTOM_PROVINCE_CODE_LIST = "EXTRA_SHIPPING_ADDRESS_CUSTOM_PROVINCE_CODE_LIST";
    public static final String EXTRA_SHIPPING_ADDRESS_IS_AUTO_SAVE_COUNTRY = "EXTRA_SHIPPING_ADDRESS_IS_AUTO_SAVE_COUNTRY";
    public static final String EXTRA_SHIPPING_ADDRESS_IS_USE_LOCAL_ADDRESS = "EXTRA_SHIPPING_ADDRESS_IS_USE_LOCAL_ADDRESS";
    public static final String EXTRA_SHIPPING_ADDRESS_IS_USE_SERVER = "EXTRA_SHIPPING_ADDRESS_IS_USE_SERVER";
    public static final String EXTRA_SHIPPING_ADDRESS_NAV_INDEX = "EXTRA_SHIPPING_ADDRESS_NAV_INDEX";
    public static final String EXTRA_SHIPPING_ADDRESS_SELECT_RESULT = "EXTRA_SHIPPING_ADDRESS_SELECT_RESULT";
    public static final String EXTRA_SHIPPING_ADDRESS_TARGET_LANGUAGE = "EXTRA_SHIPPING_ADDRESS_TARGET_LANGUAGE";
    public static final String EXTRA_SHIPPING_ADDRESS_TITLE = "EXTRA_SHIPPING_ADDRESS_TITLE";
    static final int PAUSE_TIP_WINDOW_ANIMATION = 6;
    static final int RESUME_TIP_WINDOW_ANIMATION = 7;
    static final int SHOW_TIP_WINDOW = 5;
    public static final String TAG = "ShippingAddressSelectActivity";
    public View A;
    public View B;
    public Button C;
    public View D;
    public final c E;
    public PopupWindow F;
    public ObjectAnimator G;
    public ObjectAnimator H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ImageView a;
    public ViewPager b;
    public b c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public ImageView h;
    public View i;
    public View j;
    public TextView k;
    public AddressNodesResult l;
    public AddressNodesResult m;
    public String mCityListJson;
    public String mCityNavTitle;
    public String mCountryListJson;
    public String mProvinceListJson;
    public String mProvinceNavTitle;
    public String mTipBegin;
    public String mTipEnd;
    public String mTipLink;
    public AddressNode n;
    public CyPrCtPickerResult o;
    public ViewPager.h onPageChangeListener;
    public String p;
    public boolean q = false;
    public boolean r = true;
    public int s;
    public String t;
    public ArrayList<String> u;
    public ArrayList<String> v;
    public ArrayList<String> w;
    public SelectCountryFragment x;
    public SelectProvinceFragment y;
    public SelectCityFragment z;

    public class a implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onPageScrollStateChanged(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1697496457")) {
                iSurgeon.surgeon$dispatch("-1697496457", new Object[]{this, Integer.valueOf(i)});
            }
        }

        public final void onPageScrolled(int i, float f, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "405943830")) {
                iSurgeon.surgeon$dispatch("405943830", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
            }
        }

        public final void onPageSelected(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-250250622")) {
                iSurgeon.surgeon$dispatch("-250250622", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            ShippingAddressSelectActivity shippingAddressSelectActivity = ShippingAddressSelectActivity.this;
            shippingAddressSelectActivity.n(i);
            if (i == CyPrCtPickerResult.NAV_TO_PROVINCE) {
                ShippingAddressSelectActivity.access$600(shippingAddressSelectActivity);
            }
        }
    }

    public class b extends l0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final SparseArray<Fragment> f;
        public int g;

        public b(FragmentManager fragmentManager) {
            super(fragmentManager, 0);
            this.f = new SparseArray<>();
            this.g = 0;
        }

        public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1218612661")) {
                iSurgeon.surgeon$dispatch("-1218612661", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
            } else {
                this.f.remove(i);
                super.destroyItem(viewGroup, i, obj);
            }
        }

        public final Fragment e(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "395102820")) {
                return (Fragment) iSurgeon.surgeon$dispatch("395102820", new Object[]{this, Integer.valueOf(i)});
            }
            ShippingAddressSelectActivity shippingAddressSelectActivity = ShippingAddressSelectActivity.this;
            if (i == 0) {
                if (shippingAddressSelectActivity.x == null) {
                    com.aliexpress.component.countrypicker.b bVar = new com.aliexpress.component.countrypicker.b();
                    bVar.i();
                    bVar.c(shippingAddressSelectActivity.r);
                    bVar.d(shippingAddressSelectActivity.o.countryId);
                    if (shippingAddressSelectActivity.u != null && shippingAddressSelectActivity.u.size() > 0) {
                        bVar.g();
                        bVar.e(shippingAddressSelectActivity.u);
                    }
                    shippingAddressSelectActivity.x = bVar.a();
                    this.f.put(i, shippingAddressSelectActivity.x);
                }
                return shippingAddressSelectActivity.x;
            }
            if (i == 1) {
                if (shippingAddressSelectActivity.y == null) {
                    shippingAddressSelectActivity.y = new SelectProvinceFragment();
                    shippingAddressSelectActivity.y.G2();
                }
                shippingAddressSelectActivity.H(shippingAddressSelectActivity.y, false);
                return shippingAddressSelectActivity.y;
            }
            if (i != 2) {
                return null;
            }
            if (shippingAddressSelectActivity.z == null) {
                shippingAddressSelectActivity.z = new SelectCityFragment();
                shippingAddressSelectActivity.z.G2();
            }
            shippingAddressSelectActivity.E(shippingAddressSelectActivity.z, false);
            return shippingAddressSelectActivity.z;
        }

        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "659228322") ? ((Integer) iSurgeon.surgeon$dispatch("659228322", new Object[]{this})).intValue() : this.g;
        }

        public final CharSequence getPageTitle(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1066810804") ? (CharSequence) iSurgeon.surgeon$dispatch("-1066810804", new Object[]{this, Integer.valueOf(i)}) : InitSecurityBridge.BLANK_STRING;
        }

        public final Object instantiateItem(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1620412275") ? iSurgeon.surgeon$dispatch("1620412275", new Object[]{this, viewGroup, Integer.valueOf(i)}) : super.instantiateItem(viewGroup, i);
        }

        public final void setCount(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "510263976")) {
                iSurgeon.surgeon$dispatch("510263976", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.g = i;
            }
        }
    }

    public static class c extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public WeakReference<ShippingAddressSelectActivity> a;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-864295457")) {
                iSurgeon.surgeon$dispatch("-864295457", new Object[]{this, message});
                return;
            }
            ShippingAddressSelectActivity shippingAddressSelectActivity = this.a.get();
            if (shippingAddressSelectActivity == null || !shippingAddressSelectActivity.isAlive() || message == null) {
                return;
            }
            int i = message.what;
            if (i == 1) {
                shippingAddressSelectActivity.showLoadingView();
                return;
            }
            if (i == 2) {
                shippingAddressSelectActivity.hideLoadingView();
                return;
            }
            if (i == 3) {
                shippingAddressSelectActivity.showFailView();
                return;
            }
            if (i == 4) {
                shippingAddressSelectActivity.hideFailView();
            } else if (i == 5) {
                ShippingAddressSelectActivity.access$1700(shippingAddressSelectActivity);
            } else {
                if (i != 7) {
                    return;
                }
                ShippingAddressSelectActivity.access$1800(shippingAddressSelectActivity);
            }
        }
    }

    public ShippingAddressSelectActivity() {
        c cVar = new c();
        cVar.a = new WeakReference<>(this);
        this.E = cVar;
        this.I = false;
        this.J = false;
        this.K = false;
        this.onPageChangeListener = new a();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void access$1500(ShippingAddressSelectActivity shippingAddressSelectActivity, BusinessResult businessResult) {
        ArrayList arrayList;
        shippingAddressSelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "584735956")) {
            iSurgeon.surgeon$dispatch("584735956", new Object[]{shippingAddressSelectActivity, businessResult});
            return;
        }
        try {
            int i = businessResult.mResultCode;
            c cVar = shippingAddressSelectActivity.E;
            if (i == 0) {
                cVar.sendEmptyMessage(2);
                AddressNodesResult addressNodesResult = (AddressNodesResult) businessResult.getData();
                if (addressNodesResult == null || (arrayList = addressNodesResult.result) == null || arrayList.size() == 0 || addressNodesResult.result.get(0) == null || ((AddressNode) addressNodesResult.result.get(0)).children == null || ((AddressNode) addressNodesResult.result.get(0)).children.size() == 0) {
                    shippingAddressSelectActivity.completeSelection();
                }
                shippingAddressSelectActivity.D(addressNodesResult);
                return;
            }
            if (i == 1) {
                GdmBaseException gdmBaseException = (AkException) businessResult.getData();
                ug0.i.c(gdmBaseException, shippingAddressSelectActivity);
                try {
                    cVar.sendEmptyMessage(3);
                    shippingAddressSelectActivity.I = true;
                    yg0.b.a("SHIPPING_ADDRESS_SELECT_MODULE", "ShippingAddressSelectActivity", gdmBaseException);
                } catch (Exception e) {
                    com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e, new Object[0]);
                }
            }
        } catch (Exception e2) {
            com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e2, new Object[0]);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void access$1600(ShippingAddressSelectActivity shippingAddressSelectActivity, BusinessResult businessResult) {
        shippingAddressSelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379017201")) {
            iSurgeon.surgeon$dispatch("-1379017201", new Object[]{shippingAddressSelectActivity, businessResult});
            return;
        }
        try {
            int i = businessResult.mResultCode;
            c cVar = shippingAddressSelectActivity.E;
            if (i == 0) {
                cVar.sendEmptyMessage(2);
                shippingAddressSelectActivity.A((AddressNode) businessResult.getData());
            } else if (i == 1) {
                GdmBaseException gdmBaseException = (AkException) businessResult.getData();
                ug0.i.c(gdmBaseException, shippingAddressSelectActivity);
                try {
                    cVar.sendEmptyMessage(3);
                    shippingAddressSelectActivity.J = true;
                    yg0.b.a("SHIPPING_ADDRESS_SELECT_MODULE", "ShippingAddressSelectActivity", gdmBaseException);
                } catch (Exception e) {
                    com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e, new Object[0]);
                }
            }
        } catch (Exception e2) {
            com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e2, new Object[0]);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void access$1700(ShippingAddressSelectActivity shippingAddressSelectActivity) {
        LayoutInflater layoutInflaterFrom;
        shippingAddressSelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1329011049")) {
            iSurgeon.surgeon$dispatch("1329011049", new Object[]{shippingAddressSelectActivity});
            return;
        }
        if (shippingAddressSelectActivity.isAlive()) {
            Context applicationContext = shippingAddressSelectActivity.getApplicationContext();
            try {
                layoutInflaterFrom = LayoutInflater.from(applicationContext);
            } catch (Exception e) {
                com.aliexpress.service.utils.l.b("ShippingAddressSelectActivity", e.toString(), e, new Object[0]);
                layoutInflaterFrom = null;
            }
            if (layoutInflaterFrom == null) {
                return;
            }
            View viewInflate = layoutInflaterFrom.inflate(2131559002, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(2131363559);
            View viewFindViewById2 = viewInflate.findViewById(2131364255);
            View viewFindViewById3 = viewInflate.findViewById(2131363509);
            View viewFindViewById4 = viewInflate.findViewById(2131364412);
            View viewFindViewById5 = viewInflate.findViewById(2131364413);
            int i = Integer.parseInt(com.aliexpress.service.utils.a.c(applicationContext));
            viewInflate.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(Integer.parseInt(com.aliexpress.service.utils.a.b(applicationContext)), Integer.MIN_VALUE));
            int measuredWidth = viewInflate.getMeasuredWidth();
            int measuredHeight = viewInflate.getMeasuredHeight();
            int measuredWidth2 = viewFindViewById3.getMeasuredWidth();
            int measuredWidth3 = viewFindViewById4.getMeasuredWidth();
            PopupWindow popupWindow = new PopupWindow(viewInflate, measuredWidth, measuredHeight);
            shippingAddressSelectActivity.F = popupWindow;
            popupWindow.setOutsideTouchable(true);
            int[] iArr = new int[2];
            shippingAddressSelectActivity.b.getLocationOnScreen(iArr);
            int iA = iArr[1] - com.aliexpress.service.utils.a.a(applicationContext, 15.0f);
            int i2 = (i / 2) - (measuredWidth / 2);
            viewInflate.setOnClickListener(new v(shippingAddressSelectActivity));
            shippingAddressSelectActivity.F.setAnimationStyle(2131953115);
            if (shippingAddressSelectActivity.isAlive()) {
                try {
                    shippingAddressSelectActivity.F.showAtLocation(shippingAddressSelectActivity.b, 0, i2, iA);
                } catch (Exception e2) {
                    com.aliexpress.service.utils.l.b("ShippingAddressSelectActivity", e2.toString(), e2, new Object[0]);
                }
                viewFindViewById.startAnimation(AnimationUtils.loadAnimation(applicationContext, 2130772021));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById5, "alpha", CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1.0f);
                shippingAddressSelectActivity.H = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(500L);
                shippingAddressSelectActivity.H.setRepeatCount(-1);
                shippingAddressSelectActivity.H.setRepeatMode(2);
                shippingAddressSelectActivity.H.start();
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewFindViewById2, "translationX", CommonSearchBar.STYLE_ALPHA_TRANSPARENT, measuredWidth2 - measuredWidth3);
                shippingAddressSelectActivity.G = objectAnimatorOfFloat2;
                objectAnimatorOfFloat2.setDuration(1000L);
                shippingAddressSelectActivity.G.setRepeatCount(2);
                shippingAddressSelectActivity.G.setRepeatMode(1);
                shippingAddressSelectActivity.G.setStartDelay(300L);
                shippingAddressSelectActivity.G.addListener(new w(shippingAddressSelectActivity));
                shippingAddressSelectActivity.G.cancel();
                shippingAddressSelectActivity.G.start();
                ib0.a.c().E();
            }
        }
    }

    public static void access$1800(ShippingAddressSelectActivity shippingAddressSelectActivity) {
        shippingAddressSelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690080436")) {
            iSurgeon.surgeon$dispatch("-1690080436", new Object[]{shippingAddressSelectActivity});
            return;
        }
        ObjectAnimator objectAnimator = shippingAddressSelectActivity.G;
        if (objectAnimator == null || !objectAnimator.isPaused()) {
            return;
        }
        shippingAddressSelectActivity.G.resume();
    }

    public static AddressNodesResult access$2200(ShippingAddressSelectActivity shippingAddressSelectActivity, String str) {
        shippingAddressSelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118285859")) {
            return (AddressNodesResult) iSurgeon.surgeon$dispatch("-2118285859", new Object[]{shippingAddressSelectActivity, str});
        }
        zf0.c cVar = new zf0.c();
        cVar.b(str);
        cVar.d(shippingAddressSelectActivity.t);
        cVar.putRequest("useLocalAddress", String.valueOf(shippingAddressSelectActivity.q));
        try {
            return (AddressNodesResult) cVar.request();
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean access$2500(ShippingAddressSelectActivity shippingAddressSelectActivity, String str, String str2) {
        AddressNodesResult addressNodesResult;
        ArrayList result;
        List children;
        shippingAddressSelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "994519242")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("994519242", new Object[]{shippingAddressSelectActivity, str, str2})).booleanValue();
        }
        if (com.aliexpress.service.utils.x.c(str) || com.aliexpress.service.utils.x.c(str2) || (addressNodesResult = shippingAddressSelectActivity.m) == null || (result = addressNodesResult.getResult()) == null || result.size() <= 0 || (children = ((AddressNode) result.get(0)).getChildren()) == null) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < children.size(); i++) {
            AddressNode addressNode = (AddressNode) children.get(i);
            if (addressNode != null && addressNode.getCode() != null && addressNode.getCode().equalsIgnoreCase(str2) && addressNode.isHasChildren()) {
                z = true;
            }
        }
        return z;
    }

    public static AddressNode access$2600(ShippingAddressSelectActivity shippingAddressSelectActivity, String str, String str2) {
        shippingAddressSelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1032136360")) {
            return (AddressNode) iSurgeon.surgeon$dispatch("-1032136360", new Object[]{shippingAddressSelectActivity, str, str2});
        }
        zf0.b bVar = new zf0.b();
        bVar.c(str);
        bVar.b(str2);
        bVar.e(shippingAddressSelectActivity.t);
        bVar.putRequest("useLocalAddress", String.valueOf(shippingAddressSelectActivity.q));
        try {
            return (AddressNode) bVar.request();
        } catch (Exception unused) {
            return null;
        }
    }

    public static void access$2800(ShippingAddressSelectActivity shippingAddressSelectActivity, AddressI18nMap addressI18nMap) {
        shippingAddressSelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1347669826")) {
            iSurgeon.surgeon$dispatch("1347669826", new Object[]{shippingAddressSelectActivity, addressI18nMap});
        } else if (addressI18nMap != null) {
            shippingAddressSelectActivity.mCityNavTitle = addressI18nMap.cityNavTitle;
        }
    }

    public static void access$2900(ShippingAddressSelectActivity shippingAddressSelectActivity) {
        shippingAddressSelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-105011900")) {
            iSurgeon.surgeon$dispatch("-105011900", new Object[]{shippingAddressSelectActivity});
            return;
        }
        shippingAddressSelectActivity.v();
        int iU = shippingAddressSelectActivity.u();
        if (!TextUtils.isEmpty(shippingAddressSelectActivity.p)) {
            shippingAddressSelectActivity.d.setText(shippingAddressSelectActivity.p);
        }
        b bVar = shippingAddressSelectActivity.new b(shippingAddressSelectActivity.getSupportFragmentManager());
        shippingAddressSelectActivity.c = bVar;
        bVar.setCount(iU);
        shippingAddressSelectActivity.b.setAdapter(shippingAddressSelectActivity.c);
        shippingAddressSelectActivity.b.setCurrentItem(shippingAddressSelectActivity.s);
        shippingAddressSelectActivity.b.setOffscreenPageLimit(2);
    }

    public static void access$600(ShippingAddressSelectActivity shippingAddressSelectActivity) {
        shippingAddressSelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2070899670")) {
            iSurgeon.surgeon$dispatch("-2070899670", new Object[]{shippingAddressSelectActivity});
        } else if (ib0.a.c().s()) {
            shippingAddressSelectActivity.e.post(new x(shippingAddressSelectActivity));
        }
    }

    public final void A(AddressNode addressNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "860845444")) {
            iSurgeon.surgeon$dispatch("860845444", new Object[]{this, addressNode});
            return;
        }
        if (addressNode != null) {
            try {
                AddressNode addressNodeQ = q(addressNode);
                this.n = addressNodeQ;
                int i = ie.a.a;
                this.mCityListJson = JSON.toJSONString(addressNodeQ);
                AddressNode addressNode2 = this.n;
                if (addressNode2 != null) {
                    AddressI18nMap addressI18nMap = addressNode2.i18nMap;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1347669826")) {
                        iSurgeon2.surgeon$dispatch("1347669826", new Object[]{this, addressI18nMap});
                    } else if (addressI18nMap != null) {
                        this.mCityNavTitle = addressI18nMap.cityNavTitle;
                    }
                }
            } catch (Exception e) {
                com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e, new Object[0]);
            }
        }
        if (this.n == null || com.aliexpress.service.utils.x.c(this.mCityListJson)) {
            completeSelection();
        }
        SelectCityFragment selectCityFragment = this.z;
        if (selectCityFragment != null) {
            if (selectCityFragment.isAdded()) {
                E(this.z, true);
            } else {
                E(this.z, false);
            }
        }
        C();
    }

    public final void C() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1982756575")) {
            iSurgeon.surgeon$dispatch("1982756575", new Object[]{this});
            return;
        }
        v();
        this.c.setCount(u());
        this.c.notifyDataSetChanged();
        this.b.setCurrentItem(this.s);
    }

    public final void D(AddressNodesResult addressNodesResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-531109449")) {
            iSurgeon.surgeon$dispatch("-531109449", new Object[]{this, addressNodesResult});
            return;
        }
        if (addressNodesResult != null) {
            try {
                AddressNodesResult addressNodesResultR = r(addressNodesResult);
                this.m = addressNodesResultR;
                int i = ie.a.a;
                this.mProvinceListJson = JSON.toJSONString(addressNodesResultR);
                AddressNodesResult addressNodesResult2 = this.m;
                if (addressNodesResult2 != null) {
                    t(addressNodesResult2.i18nMap);
                }
            } catch (Exception e) {
                com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e, new Object[0]);
            }
        }
        if (this.m == null || com.aliexpress.service.utils.x.c(this.mProvinceListJson)) {
            completeSelection();
        }
        SelectProvinceFragment selectProvinceFragment = this.y;
        if (selectProvinceFragment != null) {
            if (selectProvinceFragment.isAdded()) {
                H(this.y, true);
            } else {
                H(this.y, false);
            }
        }
        this.o.isHasProvince = true;
        C();
    }

    public final void E(SelectCityFragment selectCityFragment, boolean z) {
        AddressCityDisplay$Pair addressCityDisplay$Pair;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278102180")) {
            iSurgeon.surgeon$dispatch("-278102180", new Object[]{this, selectCityFragment, Boolean.valueOf(z)});
            return;
        }
        selectCityFragment.K2(this.o.countryId);
        selectCityFragment.N2(this.o.provinceId);
        if (com.aliexpress.service.utils.x.f(this.o.cityName)) {
            addressCityDisplay$Pair = new AddressCityDisplay$Pair();
            addressCityDisplay$Pair.value = this.o.cityName;
        } else {
            addressCityDisplay$Pair = null;
        }
        selectCityFragment.O2(addressCityDisplay$Pair);
        selectCityFragment.M2();
        selectCityFragment.L2(this.mCityListJson);
        if (z) {
            selectCityFragment.J2();
        }
    }

    public final void F(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147078287")) {
            iSurgeon.surgeon$dispatch("1147078287", new Object[]{this, textView});
        } else {
            p(textView, 2131953116);
            o(textView, 2131233942);
        }
    }

    public final void G(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891134807")) {
            iSurgeon.surgeon$dispatch("891134807", new Object[]{this, textView});
        } else {
            p(textView, 2131953117);
            o(textView, 2131233942);
        }
    }

    public final void H(SelectProvinceFragment selectProvinceFragment, boolean z) {
        com.aliexpress.component.countrypicker.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "210950076")) {
            iSurgeon.surgeon$dispatch("210950076", new Object[]{this, selectProvinceFragment, Boolean.valueOf(z)});
            return;
        }
        selectProvinceFragment.K2(this.o.countryId);
        if (com.aliexpress.service.utils.x.f(this.o.provinceName) && com.aliexpress.service.utils.x.f(this.o.provinceId)) {
            aVar = new com.aliexpress.component.countrypicker.a();
            CyPrCtPickerResult cyPrCtPickerResult = this.o;
            aVar.a = cyPrCtPickerResult.provinceId;
            aVar.b = cyPrCtPickerResult.provinceName;
        } else {
            aVar = null;
        }
        selectProvinceFragment.M2(aVar);
        selectProvinceFragment.L2(this.mProvinceListJson);
        if (z) {
            selectProvinceFragment.J2();
        }
    }

    public final void J(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1574444695")) {
            iSurgeon.surgeon$dispatch("1574444695", new Object[]{this, Boolean.valueOf(z)});
        } else if (!z || this.K) {
            this.j.setVisibility(8);
        } else {
            this.j.setVisibility(0);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void completeSelection() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384136198")) {
            iSurgeon.surgeon$dispatch("-384136198", new Object[]{this});
            return;
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelable("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT", this.o);
        intent.putExtras(bundle);
        setResult(-1, intent);
        finish();
    }

    public void dismissTipView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1010713863")) {
            iSurgeon.surgeon$dispatch("1010713863", new Object[]{this});
            return;
        }
        PopupWindow popupWindow = this.F;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public AddressNodesResult getCountryListSync() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1438760687")) {
            return (AddressNodesResult) iSurgeon.surgeon$dispatch("-1438760687", new Object[]{this});
        }
        zf0.c cVar = new zf0.c();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "-1837823613") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1837823613", new Object[]{this})).booleanValue() : ib0.a.c().a("enable_country_manager_multi_language", true))) {
            cVar.c("en_US");
        }
        cVar.b(InitSecurityBridge.BLANK_STRING);
        try {
            return (AddressNodesResult) cVar.request();
        } catch (Exception unused) {
            return null;
        }
    }

    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "222290840") ? (String) iSurgeon.surgeon$dispatch("222290840", new Object[]{this}) : "SHIPPING_ADDRESS_SELECT";
    }

    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1748123328") ? (String) iSurgeon.surgeon$dispatch("1748123328", new Object[]{this}) : "10821038";
    }

    public void hideFailView() {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053372504")) {
            iSurgeon.surgeon$dispatch("2053372504", new Object[]{this});
        } else if (isAlive() && (view = this.A) != null && view.getVisibility() == 0) {
            this.A.setVisibility(8);
            this.B.setVisibility(8);
        }
    }

    public void hideLoadingView() {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1587904658")) {
            iSurgeon.surgeon$dispatch("-1587904658", new Object[]{this});
        } else if (isAlive() && (view = this.D) != null && view.getVisibility() == 0) {
            this.D.setVisibility(8);
        }
    }

    public final void n(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713058927")) {
            iSurgeon.surgeon$dispatch("-1713058927", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        G(this.e);
        G(this.f);
        G(this.g);
        if (i == 0) {
            F(this.e);
            J(false);
        } else if (i == 1) {
            F(this.f);
            J(true);
        } else {
            if (i != 2) {
                return;
            }
            F(this.g);
            J(true);
        }
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "606666992")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("606666992", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605486916")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1605486916", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void o(TextView textView, @DrawableRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "512286636")) {
            iSurgeon.surgeon$dispatch("512286636", new Object[]{this, textView, Integer.valueOf(i)});
        } else {
            textView.setBackgroundResource(i);
        }
    }

    @Override // com.aliexpress.component.countrypicker.SelectCityFragment.b
    public void onCitySelected(AddressCityDisplay$Pair addressCityDisplay$Pair) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-770091176")) {
            iSurgeon.surgeon$dispatch("-770091176", new Object[]{this, addressCityDisplay$Pair});
        } else {
            if (addressCityDisplay$Pair == null) {
                return;
            }
            CyPrCtPickerResult cyPrCtPickerResult = this.o;
            cyPrCtPickerResult.cityName = addressCityDisplay$Pair.value;
            cyPrCtPickerResult.cityId = addressCityDisplay$Pair.key;
            completeSelection();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346120018")) {
            iSurgeon.surgeon$dispatch("-1346120018", new Object[]{this, view});
            return;
        }
        int id = view.getId();
        if (id == 2131367224) {
            i = CyPrCtPickerResult.NAV_TO_COUNTRY;
        } else if (id == 2131367775) {
            i = CyPrCtPickerResult.NAV_TO_PROVINCE;
        } else if (id == 2131367173) {
            i = CyPrCtPickerResult.NAV_TO_CITY;
        }
        s(i);
    }

    public void onConfigurationChanged(Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-969096272")) {
            iSurgeon.surgeon$dispatch("-969096272", new Object[]{this, configuration});
        } else {
            super.onConfigurationChanged(configuration);
            dismissTipView();
        }
    }

    @Override // com.aliexpress.component.countrypicker.SelectCountryFragment.b
    public void onCountryItemClickListener(Country country) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1293404346")) {
            iSurgeon.surgeon$dispatch("1293404346", new Object[]{this, country});
            return;
        }
        if (country == null) {
            return;
        }
        if (country.getC().equals(this.o.countryId) && x()) {
            s(CyPrCtPickerResult.NAV_TO_PROVINCE);
            return;
        }
        this.o.clear();
        this.m = null;
        this.n = null;
        this.mProvinceListJson = null;
        this.mCityListJson = null;
        this.o.countryId = country.getC();
        this.o.countryName = country.getN();
        this.s = CyPrCtPickerResult.NAV_TO_PROVINCE;
        z();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142710898")) {
            iSurgeon.surgeon$dispatch("2142710898", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558989);
        e.a(this);
        Intent intent = getIntent();
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                this.o = (CyPrCtPickerResult) extras.getParcelable("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT");
            }
            this.p = intent.getStringExtra("EXTRA_SHIPPING_ADDRESS_TITLE");
            intent.getBooleanExtra("EXTRA_SHIPPING_ADDRESS_IS_USE_SERVER", true);
            this.q = intent.getBooleanExtra("EXTRA_SHIPPING_ADDRESS_IS_USE_LOCAL_ADDRESS", false);
            this.r = intent.getBooleanExtra("EXTRA_SHIPPING_ADDRESS_IS_AUTO_SAVE_COUNTRY", true);
            this.s = intent.getIntExtra("EXTRA_SHIPPING_ADDRESS_NAV_INDEX", CyPrCtPickerResult.NAV_TO_COUNTRY);
            this.t = intent.getStringExtra("EXTRA_SHIPPING_ADDRESS_TARGET_LANGUAGE");
            this.u = intent.getStringArrayListExtra("EXTRA_SHIPPING_ADDRESS_CUSTOM_COUNTRY_CODE_LIST");
            this.v = intent.getStringArrayListExtra("EXTRA_SHIPPING_ADDRESS_CUSTOM_PROVINCE_CODE_LIST");
            this.w = intent.getStringArrayListExtra("EXTRA_SHIPPING_ADDRESS_CUSTOM_CITY_CODE_LIST");
        }
        if (this.o == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "800313032")) {
            iSurgeon2.surgeon$dispatch("800313032", new Object[]{this});
        } else {
            this.i = findViewById(2131364754);
            this.d = (TextView) findViewById(2131362893);
            this.e = (TextView) findViewById(2131367224);
            this.f = (TextView) findViewById(2131367775);
            this.g = (TextView) findViewById(2131367173);
            this.h = (ImageView) findViewById(2131364100);
            this.j = findViewById(2131363557);
            this.k = (TextView) findViewById(2131368032);
            this.a = (ImageView) findViewById(2131364161);
            this.b = (ViewPager) findViewById(2131368501);
            this.D = findViewById(2131364734);
            this.A = findViewById(2131364735);
            this.B = findViewById(2131363517);
            this.C = (Button) findViewById(2131362506);
            this.D.setBackgroundColor(getResources().getColor(2131101136));
            this.a.setOnClickListener(new y(this));
            this.C.setOnClickListener(new z(this));
            this.b.addOnPageChangeListener(this.onPageChangeListener);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1706850836")) {
            iSurgeon3.surgeon$dispatch("1706850836", new Object[]{this});
        } else {
            d61.e.b().a(new t(this), new u(this), true);
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "379174450")) {
            iSurgeon.surgeon$dispatch("379174450", new Object[]{this});
            return;
        }
        super.onDestroy();
        dismissTipView();
        try {
            this.E.removeCallbacksAndMessages(null);
            ObjectAnimator objectAnimator = this.G;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                this.G.setTarget(null);
                this.G.removeAllListeners();
                this.G.removeAllUpdateListeners();
                this.G = null;
            }
            ObjectAnimator objectAnimator2 = this.H;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
                this.H.setTarget(null);
                this.H.removeAllListeners();
                this.H.removeAllUpdateListeners();
                this.H = null;
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.aliexpress.component.countrypicker.SelectProvinceFragment.b
    public void onProvinceSelected(com.aliexpress.component.countrypicker.a aVar) {
        AddressNodesResult addressNodesResult;
        ArrayList result;
        List children;
        boolean zBooleanValue = false;
        zBooleanValue = false;
        zBooleanValue = false;
        zBooleanValue = false;
        zBooleanValue = false;
        zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597612711")) {
            iSurgeon.surgeon$dispatch("597612711", new Object[]{this, aVar});
            return;
        }
        if (aVar == null) {
            return;
        }
        if (aVar.a.equals(this.o.provinceId) && com.aliexpress.service.utils.x.f(aVar.a)) {
            if (w()) {
                s(CyPrCtPickerResult.NAV_TO_CITY);
                return;
            } else {
                completeSelection();
                return;
            }
        }
        this.o.clearCity();
        this.n = null;
        CyPrCtPickerResult cyPrCtPickerResult = this.o;
        String str = aVar.a;
        cyPrCtPickerResult.provinceId = str;
        cyPrCtPickerResult.provinceName = aVar.b;
        this.s = CyPrCtPickerResult.NAV_TO_CITY;
        String str2 = cyPrCtPickerResult.countryId;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2055164874")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-2055164874", new Object[]{this, str2, str})).booleanValue();
        } else if (!com.aliexpress.service.utils.x.c(str2) && !com.aliexpress.service.utils.x.c(str) && (addressNodesResult = this.m) != null && (result = addressNodesResult.getResult()) != null && result.size() > 0 && (children = ((AddressNode) result.get(0)).getChildren()) != null) {
            boolean z = false;
            for (int i = 0; i < children.size(); i++) {
                AddressNode addressNode = (AddressNode) children.get(i);
                if (addressNode != null && addressNode.getCode() != null && addressNode.getCode().equalsIgnoreCase(str) && addressNode.isHasChildren()) {
                    z = true;
                }
            }
            zBooleanValue = z;
        }
        if (!zBooleanValue) {
            completeSelection();
        } else {
            this.o.isHasCity = true;
            y();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void p(TextView textView, @StyleRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1089449725")) {
            iSurgeon.surgeon$dispatch("1089449725", new Object[]{this, textView, Integer.valueOf(i)});
        } else if (Build.VERSION.SDK_INT < 23) {
            textView.setTextAppearance(getApplicationContext(), i);
        } else {
            androidx.core.widget.n.b(textView, i);
        }
    }

    public final AddressNode q(AddressNode addressNode) {
        ArrayList<String> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2087783914")) {
            return (AddressNode) iSurgeon.surgeon$dispatch("-2087783914", new Object[]{this, addressNode});
        }
        if (addressNode != null && (arrayList = this.w) != null && arrayList.size() != 0) {
            ArrayList arrayList2 = new ArrayList();
            for (AddressNode addressNode2 : addressNode.getChildren()) {
                if (this.w.contains(addressNode2.getCode())) {
                    arrayList2.add(addressNode2);
                }
            }
            addressNode.children = arrayList2;
        }
        return addressNode;
    }

    public final AddressNodesResult r(AddressNodesResult addressNodesResult) {
        ArrayList<String> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-39446497")) {
            return (AddressNodesResult) iSurgeon.surgeon$dispatch("-39446497", new Object[]{this, addressNodesResult});
        }
        if (addressNodesResult != null && (arrayList = this.v) != null && arrayList.size() != 0) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList result = addressNodesResult.getResult();
            List<AddressNode> arrayList3 = new ArrayList();
            if (result != null && result.size() > 0) {
                arrayList3 = ((AddressNode) result.get(0)).getChildren();
            }
            for (AddressNode addressNode : arrayList3) {
                if (this.v.contains(addressNode.getCode())) {
                    arrayList2.add(addressNode);
                }
            }
            if (result != null && result.size() > 0) {
                ((AddressNode) result.get(0)).setChildren(arrayList2);
            }
        }
        return addressNodesResult;
    }

    public final void s(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "73219931")) {
            iSurgeon.surgeon$dispatch("73219931", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.b.setCurrentItem(i);
            n(i);
        }
    }

    public void showFailView() {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1058187709")) {
            iSurgeon.surgeon$dispatch("1058187709", new Object[]{this});
            return;
        }
        if (!isAlive() || (view = this.A) == null || view.getVisibility() == 0) {
            return;
        }
        hideLoadingView();
        this.A.setVisibility(0);
        this.B.setVisibility(0);
    }

    public void showLoadingView() {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-978888215")) {
            iSurgeon.surgeon$dispatch("-978888215", new Object[]{this});
        } else {
            if (!isAlive() || (view = this.D) == null || view.getVisibility() == 0) {
                return;
            }
            hideFailView();
            this.D.setVisibility(0);
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }

    public final void t(AddressI18nMap addressI18nMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1969332765")) {
            iSurgeon.surgeon$dispatch("1969332765", new Object[]{this, addressI18nMap});
        } else if (addressI18nMap != null) {
            this.mProvinceNavTitle = addressI18nMap.provinceNavTitle;
            this.mTipBegin = addressI18nMap.tipBegin;
            this.mTipEnd = addressI18nMap.tipEnd;
            this.mTipLink = addressI18nMap.tipLink;
        }
    }

    public final int u() {
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-902910899")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-902910899", new Object[]{this})).intValue();
        }
        int i2 = this.s;
        CyPrCtPickerResult cyPrCtPickerResult = this.o;
        String str = cyPrCtPickerResult.countryId;
        String str2 = cyPrCtPickerResult.countryName;
        if (com.aliexpress.service.utils.x.f(str) && com.aliexpress.service.utils.x.f(str2)) {
            this.e.setText(str2);
            this.e.setOnClickListener(this);
            if (i2 == CyPrCtPickerResult.NAV_TO_COUNTRY) {
                F(this.e);
            } else {
                G(this.e);
            }
        }
        CyPrCtPickerResult cyPrCtPickerResult2 = this.o;
        String str3 = cyPrCtPickerResult2.provinceId;
        String str4 = cyPrCtPickerResult2.provinceName;
        if (x()) {
            if (com.aliexpress.service.utils.x.f(str3)) {
                this.f.setText(str4);
            } else {
                this.f.setText(this.mProvinceNavTitle);
            }
            this.f.setOnClickListener(this);
            if (i2 == CyPrCtPickerResult.NAV_TO_PROVINCE) {
                F(this.f);
            } else {
                G(this.f);
            }
            this.i.setVisibility(0);
        } else {
            this.f.setText(this.mProvinceNavTitle);
            TextView textView = this.f;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1376966201")) {
                iSurgeon2.surgeon$dispatch("1376966201", new Object[]{this, textView});
            } else {
                p(textView, 2131953117);
                o(textView, 0);
            }
            this.f.setOnClickListener(null);
            this.i.setVisibility(8);
            i = 1;
        }
        String str5 = this.o.cityName;
        if (!w()) {
            this.g.setVisibility(8);
            this.g.setOnClickListener(null);
            this.h.setVisibility(8);
            return i;
        }
        int i3 = i + 1;
        this.g.setVisibility(0);
        this.h.setVisibility(0);
        if (com.aliexpress.service.utils.x.f(str5)) {
            this.g.setText(str5);
        } else {
            this.g.setText(this.mCityNavTitle);
        }
        this.g.setOnClickListener(this);
        if (i2 == CyPrCtPickerResult.NAV_TO_CITY) {
            F(this.g);
            return i3;
        }
        G(this.g);
        return i3;
    }

    public final void v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1534345379")) {
            iSurgeon.surgeon$dispatch("-1534345379", new Object[]{this});
            return;
        }
        String str = this.mTipBegin;
        String str2 = this.mTipEnd;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1071454987")) {
                iSurgeon2.surgeon$dispatch("-1071454987", new Object[]{this});
                return;
            } else {
                this.K = true;
                return;
            }
        }
        String strTrim = str.trim();
        String strB = android.taobao.windvane.jsbridge.api.d.b(strTrim, str2.trim());
        int length = strB.length();
        int length2 = strTrim.length();
        if (length2 == 0) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1071454987")) {
                iSurgeon3.surgeon$dispatch("-1071454987", new Object[]{this});
                return;
            } else {
                this.K = true;
                return;
            }
        }
        this.k.setOnClickListener(new a0(this));
        try {
            SpannableString spannableString = new SpannableString(strB);
            spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(2131100054)), length2, length, 33);
            this.k.setText(spannableString);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e, new Object[0]);
        }
    }

    public final boolean w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1913407304")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1913407304", new Object[]{this})).booleanValue();
        }
        return !com.aliexpress.service.utils.x.c(this.mCityListJson);
    }

    public final boolean x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892682579")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1892682579", new Object[]{this})).booleanValue();
        }
        return !com.aliexpress.service.utils.x.c(this.mProvinceListJson);
    }

    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762528594")) {
            iSurgeon.surgeon$dispatch("-762528594", new Object[]{this});
            return;
        }
        this.E.sendEmptyMessage(1);
        tg0.b bVarC = tg0.b.c();
        CyPrCtPickerResult cyPrCtPickerResult = this.o;
        bVarC.b(cyPrCtPickerResult.countryId, cyPrCtPickerResult.provinceId, this.t, this.q, new c0(this));
    }

    public final void z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118324663")) {
            iSurgeon.surgeon$dispatch("-118324663", new Object[]{this});
        } else {
            this.E.sendEmptyMessage(1);
            tg0.k.a().c(this.o.countryId, this.t, this.q, new b0(this));
        }
    }
}
