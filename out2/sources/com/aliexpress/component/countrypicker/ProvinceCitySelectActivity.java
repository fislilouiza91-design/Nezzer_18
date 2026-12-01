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
import com.aliexpress.component.countrypicker.v2.ui.SelectProvinceFragmentV2;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.framework.api.pojo.AddressI18nMap;
import com.aliexpress.framework.api.pojo.AddressNode;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ProvinceCitySelectActivity extends AEBasicActivity implements View.OnClickListener, SelectProvinceFragmentV2.b, SelectCityFragment.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int ACTION_HIDE_FAIL = 4;
    public static final int ACTION_HIDE_LOADING = 2;
    public static final int ACTION_SHOW_FAIL = 3;
    public static final int ACTION_SHOW_LOADING = 1;
    public static final String EXTRA_SHIPPING_ADDRESS_CLICK_EXTRA_STATIS = "EXTRA_SHIPPING_ADDRESS_CLICK_EXTRA_STATIS";
    public static final String EXTRA_SHIPPING_ADDRESS_CUSTOM_CITY_CODE_LIST = "EXTRA_SHIPPING_ADDRESS_CUSTOM_CITY_CODE_LIST";
    public static final String EXTRA_SHIPPING_ADDRESS_CUSTOM_COUNTRY_CODE_LIST = "EXTRA_SHIPPING_ADDRESS_CUSTOM_COUNTRY_CODE_LIST";
    public static final String EXTRA_SHIPPING_ADDRESS_CUSTOM_EVENT_EXTRA_STATIS = "EXTRA_SHIPPING_ADDRESS_CUSTOM_EVENT_EXTRA_STATIS";
    public static final String EXTRA_SHIPPING_ADDRESS_CUSTOM_PROVINCE_CODE_LIST = "EXTRA_SHIPPING_ADDRESS_CUSTOM_PROVINCE_CODE_LIST";
    public static final String EXTRA_SHIPPING_ADDRESS_IS_AUTO_SAVE_COUNTRY = "EXTRA_SHIPPING_ADDRESS_IS_AUTO_SAVE_COUNTRY";
    public static final String EXTRA_SHIPPING_ADDRESS_IS_USE_LOCAL_ADDRESS = "EXTRA_SHIPPING_ADDRESS_IS_USE_LOCAL_ADDRESS";
    public static final String EXTRA_SHIPPING_ADDRESS_IS_USE_SERVER = "EXTRA_SHIPPING_ADDRESS_IS_USE_SERVER";
    public static final String EXTRA_SHIPPING_ADDRESS_NAV_INDEX = "EXTRA_SHIPPING_ADDRESS_NAV_INDEX";
    public static final String EXTRA_SHIPPING_ADDRESS_PAGE_EXTRA_STATIS = "EXTRA_SHIPPING_ADDRESS_PAGE_EXTRA_STATIS";
    public static final String EXTRA_SHIPPING_ADDRESS_REQ_SOURCE = "EXTRA_SHIPPING_ADDRESS_REQ_SOURCE";
    public static final String EXTRA_SHIPPING_ADDRESS_SELECT_RESULT = "EXTRA_SHIPPING_ADDRESS_SELECT_RESULT";
    public static final String EXTRA_SHIPPING_ADDRESS_TARGET_LANGUAGE = "EXTRA_SHIPPING_ADDRESS_TARGET_LANGUAGE";
    public static final String EXTRA_SHIPPING_ADDRESS_TITLE = "EXTRA_SHIPPING_ADDRESS_TITLE";
    static final int PAUSE_TIP_WINDOW_ANIMATION = 6;
    static final int RESUME_TIP_WINDOW_ANIMATION = 7;
    static final int SHOW_TIP_WINDOW = 5;
    public static final String TAG = "ShippingAddressSelectActivity";
    public View A;
    public final e B;
    public PopupWindow C;
    public ObjectAnimator D;
    public boolean E;
    public boolean F;
    public boolean G;
    public long H;
    public boolean I;
    public final HashMap J;
    public ImageView a;
    public ViewPager b;
    public d c;
    public TextView d;
    public TextView e;
    public TextView f;
    public ImageView g;
    public View h;
    public View i;
    public TextView j;
    public AddressNode k;
    public AddressNode l;
    public CyPrCtPickerResult m;
    public String mCityListJson;
    public String mCityNavTitle;
    public String mProvinceListJson;
    public String mProvinceNavTitle;
    public String mReqSource;
    public String mTipBegin;
    public String mTipEnd;
    public String mTipLink;
    public String n;
    public ViewPager.h onPageChangeListener;
    public int p;
    public String q;
    public ArrayList<String> r;
    public ArrayList<String> s;
    public SelectProvinceFragmentV2 v;
    public SelectCityFragment w;
    public View x;
    public View y;
    public Button z;
    public boolean o = false;
    public HashMap<String, String> t = null;
    public HashMap<String, String> u = null;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        /* JADX WARN: Type inference failed for: r5v1, types: [android.content.Context, com.aliexpress.component.countrypicker.ProvinceCitySelectActivity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1797185389")) {
                iSurgeon.surgeon$dispatch("-1797185389", new Object[]{this, view});
                return;
            }
            ?? r5 = ProvinceCitySelectActivity.this;
            if (TextUtils.isEmpty(r5.mTipLink)) {
                return;
            }
            Nav.d((Context) r5).z(r5.mTipLink);
        }
    }

    public class b implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onPageScrollStateChanged(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-14994272")) {
                iSurgeon.surgeon$dispatch("-14994272", new Object[]{this, Integer.valueOf(i)});
            }
        }

        public final void onPageScrolled(int i, float f, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-857710273")) {
                iSurgeon.surgeon$dispatch("-857710273", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
            }
        }

        public final void onPageSelected(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2054577131")) {
                iSurgeon.surgeon$dispatch("2054577131", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            ProvinceCitySelectActivity provinceCitySelectActivity = ProvinceCitySelectActivity.this;
            provinceCitySelectActivity.n(i);
            if (i == 0) {
                ProvinceCitySelectActivity.access$700(provinceCitySelectActivity);
            }
        }
    }

    public class c implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void onBusinessResult(BusinessResult businessResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1859701144")) {
                iSurgeon.surgeon$dispatch("1859701144", new Object[]{this, businessResult});
                return;
            }
            ProvinceCitySelectActivity provinceCitySelectActivity = ProvinceCitySelectActivity.this;
            if (provinceCitySelectActivity.isAlive()) {
                ProvinceCitySelectActivity.access$1300(provinceCitySelectActivity, businessResult);
            }
        }
    }

    public class d extends l0 {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final SparseArray<Fragment> f;
        public int g;

        public d(FragmentManager fragmentManager) {
            super(fragmentManager, 0);
            this.f = new SparseArray<>();
            this.g = 0;
        }

        public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1816399476")) {
                iSurgeon.surgeon$dispatch("1816399476", new Object[]{this, viewGroup, Integer.valueOf(i), obj});
            } else {
                this.f.remove(i);
                super.destroyItem(viewGroup, i, obj);
            }
        }

        public final Fragment e(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "767590747")) {
                return (Fragment) iSurgeon.surgeon$dispatch("767590747", new Object[]{this, Integer.valueOf(i)});
            }
            ProvinceCitySelectActivity provinceCitySelectActivity = ProvinceCitySelectActivity.this;
            if (i == 0) {
                if (provinceCitySelectActivity.v == null) {
                    provinceCitySelectActivity.v = new SelectProvinceFragmentV2();
                    provinceCitySelectActivity.v.G2();
                }
                provinceCitySelectActivity.F(provinceCitySelectActivity.v, false);
                return provinceCitySelectActivity.v;
            }
            if (i != 1) {
                return null;
            }
            if (provinceCitySelectActivity.w == null) {
                provinceCitySelectActivity.w = new SelectCityFragment();
                provinceCitySelectActivity.w.G2();
            }
            provinceCitySelectActivity.C(provinceCitySelectActivity.w, false);
            return provinceCitySelectActivity.w;
        }

        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1658842485") ? ((Integer) iSurgeon.surgeon$dispatch("-1658842485", new Object[]{this})).intValue() : this.g;
        }

        public final CharSequence getPageTitle(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-582531403") ? (CharSequence) iSurgeon.surgeon$dispatch("-582531403", new Object[]{this, Integer.valueOf(i)}) : InitSecurityBridge.BLANK_STRING;
        }

        public final Object instantiateItem(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "15470250") ? iSurgeon.surgeon$dispatch("15470250", new Object[]{this, viewGroup, Integer.valueOf(i)}) : super.instantiateItem(viewGroup, i);
        }

        public final void setCount(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1664512991")) {
                iSurgeon.surgeon$dispatch("1664512991", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.g = i;
            }
        }
    }

    public static class e extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public WeakReference<ProvinceCitySelectActivity> a;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2088245127")) {
                iSurgeon.surgeon$dispatch("-2088245127", new Object[]{this, message});
                return;
            }
            ProvinceCitySelectActivity provinceCitySelectActivity = this.a.get();
            if (provinceCitySelectActivity == null || !provinceCitySelectActivity.isAlive() || message == null) {
                return;
            }
            int i = message.what;
            if (i == 1) {
                provinceCitySelectActivity.showLoadingView();
                return;
            }
            if (i == 2) {
                provinceCitySelectActivity.hideLoadingView();
                return;
            }
            if (i == 3) {
                provinceCitySelectActivity.showFailView();
                return;
            }
            if (i == 4) {
                provinceCitySelectActivity.hideFailView();
            } else if (i == 5) {
                ProvinceCitySelectActivity.access$1400(provinceCitySelectActivity);
            } else {
                if (i != 7) {
                    return;
                }
                ProvinceCitySelectActivity.access$1500(provinceCitySelectActivity);
            }
        }
    }

    public ProvinceCitySelectActivity() {
        e eVar = new e();
        eVar.a = new WeakReference<>(this);
        this.B = eVar;
        this.E = false;
        this.F = false;
        this.G = false;
        this.J = new HashMap(3);
        this.onPageChangeListener = new b();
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
    public static void access$1200(ProvinceCitySelectActivity provinceCitySelectActivity, BusinessResult businessResult) {
        provinceCitySelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922027011")) {
            iSurgeon.surgeon$dispatch("-1922027011", new Object[]{provinceCitySelectActivity, businessResult});
            return;
        }
        try {
            int i = businessResult.mResultCode;
            e eVar = provinceCitySelectActivity.B;
            if (i == 0) {
                eVar.sendEmptyMessage(2);
                provinceCitySelectActivity.A((AddressNode) businessResult.getData());
            } else if (i == 1) {
                GdmBaseException gdmBaseException = (AkException) businessResult.getData();
                ug0.i.c(gdmBaseException, provinceCitySelectActivity);
                try {
                    eVar.sendEmptyMessage(3);
                    provinceCitySelectActivity.E = true;
                    yg0.b.a("SHIPPING_ADDRESS_SELECT_MODULE", "ShippingAddressSelectActivity", gdmBaseException);
                } catch (Exception e2) {
                    com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e2, new Object[0]);
                }
            }
        } catch (Exception e3) {
            com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e3, new Object[0]);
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
    public static void access$1300(ProvinceCitySelectActivity provinceCitySelectActivity, BusinessResult businessResult) {
        provinceCitySelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508290488")) {
            iSurgeon.surgeon$dispatch("1508290488", new Object[]{provinceCitySelectActivity, businessResult});
            return;
        }
        try {
            int i = businessResult.mResultCode;
            e eVar = provinceCitySelectActivity.B;
            if (i == 0) {
                eVar.sendEmptyMessage(2);
                provinceCitySelectActivity.y((AddressNode) businessResult.getData());
            } else if (i == 1) {
                GdmBaseException gdmBaseException = (AkException) businessResult.getData();
                ug0.i.c(gdmBaseException, provinceCitySelectActivity);
                try {
                    eVar.sendEmptyMessage(3);
                    provinceCitySelectActivity.F = true;
                    yg0.b.a("SHIPPING_ADDRESS_SELECT_MODULE", "ShippingAddressSelectActivity", gdmBaseException);
                } catch (Exception e2) {
                    com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e2, new Object[0]);
                }
            }
        } catch (Exception e3) {
            com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e3, new Object[0]);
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
    public static void access$1400(ProvinceCitySelectActivity provinceCitySelectActivity) {
        LayoutInflater layoutInflaterFrom;
        provinceCitySelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2146756782")) {
            iSurgeon.surgeon$dispatch("-2146756782", new Object[]{provinceCitySelectActivity});
            return;
        }
        if (provinceCitySelectActivity.isAlive()) {
            Context applicationContext = provinceCitySelectActivity.getApplicationContext();
            try {
                layoutInflaterFrom = LayoutInflater.from(applicationContext);
            } catch (Exception e2) {
                com.aliexpress.service.utils.l.b("ShippingAddressSelectActivity", e2.toString(), e2, new Object[0]);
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
            provinceCitySelectActivity.C = popupWindow;
            popupWindow.setOutsideTouchable(true);
            int[] iArr = new int[2];
            provinceCitySelectActivity.b.getLocationOnScreen(iArr);
            int iA = iArr[1] - com.aliexpress.service.utils.a.a(applicationContext, 15.0f);
            viewInflate.setOnClickListener(new i(provinceCitySelectActivity));
            provinceCitySelectActivity.C.setAnimationStyle(2131953115);
            provinceCitySelectActivity.C.showAtLocation(provinceCitySelectActivity.b, 0, (i / 2) - (measuredWidth / 2), iA);
            viewFindViewById.startAnimation(AnimationUtils.loadAnimation(applicationContext, 2130772021));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById5, "alpha", CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1.0f);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.start();
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewFindViewById2, "translationX", CommonSearchBar.STYLE_ALPHA_TRANSPARENT, measuredWidth2 - measuredWidth3);
            provinceCitySelectActivity.D = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1000L);
            provinceCitySelectActivity.D.setRepeatCount(2);
            provinceCitySelectActivity.D.setRepeatMode(1);
            provinceCitySelectActivity.D.setStartDelay(300L);
            provinceCitySelectActivity.D.addListener(new j(provinceCitySelectActivity));
            provinceCitySelectActivity.D.cancel();
            provinceCitySelectActivity.D.start();
            ib0.a.c().E();
        }
    }

    public static void access$1500(ProvinceCitySelectActivity provinceCitySelectActivity) {
        provinceCitySelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1821113469")) {
            iSurgeon.surgeon$dispatch("-1821113469", new Object[]{provinceCitySelectActivity});
            return;
        }
        ObjectAnimator objectAnimator = provinceCitySelectActivity.D;
        if (objectAnimator == null || !objectAnimator.isPaused()) {
            return;
        }
        provinceCitySelectActivity.D.resume();
    }

    public static AddressNode access$1900(ProvinceCitySelectActivity provinceCitySelectActivity, String str) {
        provinceCitySelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "850995602")) {
            return (AddressNode) iSurgeon.surgeon$dispatch("850995602", new Object[]{provinceCitySelectActivity, str});
        }
        gc0.a aVar = new gc0.a();
        aVar.c(str);
        aVar.d(provinceCitySelectActivity.q);
        aVar.putRequest("useLocalAddress", String.valueOf(provinceCitySelectActivity.o));
        try {
            return aVar.request();
        } catch (Exception unused) {
            return null;
        }
    }

    public static void access$200(ProvinceCitySelectActivity provinceCitySelectActivity) {
        provinceCitySelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648761280")) {
            iSurgeon.surgeon$dispatch("648761280", new Object[]{provinceCitySelectActivity});
            return;
        }
        provinceCitySelectActivity.B.sendEmptyMessage(1);
        gc0.a aVar = new gc0.a();
        aVar.c(provinceCitySelectActivity.m.countryId);
        aVar.d(provinceCitySelectActivity.q);
        aVar.putRequest("useLocalAddress", String.valueOf(provinceCitySelectActivity.o));
        aVar.asyncRequest(new n(provinceCitySelectActivity));
    }

    public static boolean access$2200(ProvinceCitySelectActivity provinceCitySelectActivity, String str, String str2) {
        AddressNode addressNode;
        List children;
        provinceCitySelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "507593395")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("507593395", new Object[]{provinceCitySelectActivity, str, str2})).booleanValue();
        }
        if (com.aliexpress.service.utils.x.c(str) || com.aliexpress.service.utils.x.c(str2) || (addressNode = provinceCitySelectActivity.k) == null || (children = addressNode.getChildren()) == null) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < children.size(); i++) {
            AddressNode addressNode2 = (AddressNode) children.get(i);
            if (addressNode2 != null && addressNode2.getCode() != null && addressNode2.getCode().equalsIgnoreCase(str2) && addressNode2.isHasChildren()) {
                z = true;
            }
        }
        return z;
    }

    public static AddressNode access$2300(ProvinceCitySelectActivity provinceCitySelectActivity, String str, String str2) {
        provinceCitySelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110835393")) {
            return (AddressNode) iSurgeon.surgeon$dispatch("1110835393", new Object[]{provinceCitySelectActivity, str, str2});
        }
        zf0.b bVar = new zf0.b();
        bVar.c(str);
        bVar.b(str2);
        bVar.e(provinceCitySelectActivity.q);
        bVar.putRequest("useLocalAddress", String.valueOf(provinceCitySelectActivity.o));
        try {
            return (AddressNode) bVar.request();
        } catch (Exception unused) {
            return null;
        }
    }

    public static void access$2500(ProvinceCitySelectActivity provinceCitySelectActivity, AddressI18nMap addressI18nMap) {
        provinceCitySelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87714667")) {
            iSurgeon.surgeon$dispatch("87714667", new Object[]{provinceCitySelectActivity, addressI18nMap});
        } else if (addressI18nMap != null) {
            provinceCitySelectActivity.mCityNavTitle = addressI18nMap.cityNavTitle;
        }
    }

    public static void access$2600(ProvinceCitySelectActivity provinceCitySelectActivity) {
        provinceCitySelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1343883629")) {
            iSurgeon.surgeon$dispatch("1343883629", new Object[]{provinceCitySelectActivity});
            return;
        }
        provinceCitySelectActivity.v();
        provinceCitySelectActivity.G();
        int iU = provinceCitySelectActivity.u();
        if (!TextUtils.isEmpty(provinceCitySelectActivity.n)) {
            provinceCitySelectActivity.d.setText(provinceCitySelectActivity.n);
        }
        d dVar = provinceCitySelectActivity.new d(provinceCitySelectActivity.getSupportFragmentManager());
        provinceCitySelectActivity.c = dVar;
        dVar.setCount(iU);
        provinceCitySelectActivity.b.setAdapter(provinceCitySelectActivity.c);
        int i = provinceCitySelectActivity.p;
        if (i < iU) {
            provinceCitySelectActivity.b.setCurrentItem(i);
        }
        provinceCitySelectActivity.b.setOffscreenPageLimit(2);
    }

    public static void access$700(ProvinceCitySelectActivity provinceCitySelectActivity) {
        provinceCitySelectActivity.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-622004141")) {
            iSurgeon.surgeon$dispatch("-622004141", new Object[]{provinceCitySelectActivity});
        } else if (ib0.a.c().s()) {
            provinceCitySelectActivity.e.post(new k(provinceCitySelectActivity));
        }
    }

    public final void A(AddressNode addressNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1243163840")) {
            iSurgeon.surgeon$dispatch("1243163840", new Object[]{this, addressNode});
            return;
        }
        if (addressNode != null) {
            try {
                AddressNode addressNodeR = r(addressNode);
                this.k = addressNodeR;
                int i = ie.a.a;
                this.mProvinceListJson = JSON.toJSONString(addressNodeR);
                AddressNode addressNode2 = this.k;
                if (addressNode2 != null) {
                    t(addressNode2.i18nMap);
                }
            } catch (Exception e2) {
                com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e2, new Object[0]);
            }
        }
        if (this.k == null || com.aliexpress.service.utils.x.c(this.mProvinceListJson)) {
            completeSelection();
        }
        SelectProvinceFragmentV2 selectProvinceFragmentV2 = this.v;
        if (selectProvinceFragmentV2 != null) {
            if (selectProvinceFragmentV2.isAdded()) {
                F(this.v, true);
            } else {
                F(this.v, false);
            }
        }
        z();
    }

    public final void C(SelectCityFragment selectCityFragment, boolean z) {
        AddressCityDisplay$Pair addressCityDisplay$Pair;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508302597")) {
            iSurgeon.surgeon$dispatch("1508302597", new Object[]{this, selectCityFragment, Boolean.valueOf(z)});
            return;
        }
        selectCityFragment.K2(this.m.countryId);
        selectCityFragment.N2(this.m.provinceId);
        if (com.aliexpress.service.utils.x.f(this.m.cityName)) {
            addressCityDisplay$Pair = new AddressCityDisplay$Pair();
            addressCityDisplay$Pair.value = this.m.cityName;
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

    public final void D(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "215896262")) {
            iSurgeon.surgeon$dispatch("215896262", new Object[]{this, textView});
        } else {
            p(textView, 2131953116);
            o(textView, 2131233942);
        }
    }

    public final void E(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-40047218")) {
            iSurgeon.surgeon$dispatch("-40047218", new Object[]{this, textView});
        } else {
            p(textView, 2131953117);
            o(textView, 2131233942);
        }
    }

    public final void F(SelectProvinceFragmentV2 selectProvinceFragmentV2, boolean z) {
        com.aliexpress.component.countrypicker.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14549751")) {
            iSurgeon.surgeon$dispatch("-14549751", new Object[]{this, selectProvinceFragmentV2, Boolean.valueOf(z)});
            return;
        }
        selectProvinceFragmentV2.K2(this.m.countryId);
        if (com.aliexpress.service.utils.x.f(this.m.provinceName) && com.aliexpress.service.utils.x.f(this.m.provinceId)) {
            aVar = new com.aliexpress.component.countrypicker.a();
            CyPrCtPickerResult cyPrCtPickerResult = this.m;
            aVar.a = cyPrCtPickerResult.provinceId;
            aVar.b = cyPrCtPickerResult.provinceName;
        } else {
            aVar = null;
        }
        selectProvinceFragmentV2.M2(aVar);
        selectProvinceFragmentV2.L2(this.mProvinceListJson);
        if (z) {
            selectProvinceFragmentV2.J2();
        }
    }

    public final void G() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2094630656")) {
            iSurgeon.surgeon$dispatch("2094630656", new Object[]{this, Boolean.TRUE});
        } else if (this.G) {
            this.i.setVisibility(8);
        } else {
            this.i.setVisibility(0);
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
        if (InstrumentAPI.support(iSurgeon, "1920691555")) {
            iSurgeon.surgeon$dispatch("1920691555", new Object[]{this});
            return;
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelable("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT", this.m);
        intent.putExtras(bundle);
        setResult(-1, intent);
        this.I = true;
        finish();
    }

    public void dismissTipView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "636093502")) {
            iSurgeon.surgeon$dispatch("636093502", new Object[]{this});
            return;
        }
        PopupWindow popupWindow = this.C;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766667378")) {
            return (Map) iSurgeon.surgeon$dispatch("-766667378", new Object[]{this});
        }
        HashMap<String, String> map = this.t;
        return (map == null || map.isEmpty()) ? super/*com.aliexpress.framework.AlgBaseActivity*/.getKvMap() : new HashMap(this.t);
    }

    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1146402289") ? (String) iSurgeon.surgeon$dispatch("-1146402289", new Object[]{this}) : "SHIPPING_ADDRESS_SELECT";
    }

    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2026658007") ? (String) iSurgeon.surgeon$dispatch("-2026658007", new Object[]{this}) : "10821038";
    }

    public void hideFailView() {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275506353")) {
            iSurgeon.surgeon$dispatch("-275506353", new Object[]{this});
        } else if (isAlive() && (view = this.x) != null && view.getVisibility() == 0) {
            this.x.setVisibility(8);
            this.y.setVisibility(8);
        }
    }

    public void hideLoadingView() {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316233961")) {
            iSurgeon.surgeon$dispatch("-316233961", new Object[]{this});
        } else if (isAlive() && (view = this.A) != null && view.getVisibility() == 0) {
            this.A.setVisibility(8);
        }
    }

    public final void n(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1318254266")) {
            iSurgeon.surgeon$dispatch("1318254266", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        E(this.e);
        E(this.f);
        if (i == 0) {
            D(this.e);
            G();
        } else {
            if (i != 1) {
                return;
            }
            D(this.f);
            G();
        }
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1722211865")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1722211865", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550347995")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1550347995", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void o(TextView textView, @DrawableRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049595747")) {
            iSurgeon.surgeon$dispatch("1049595747", new Object[]{this, textView, Integer.valueOf(i)});
        } else {
            textView.setBackgroundResource(i);
        }
    }

    @Override // com.aliexpress.component.countrypicker.SelectCityFragment.b
    public void onCitySelected(AddressCityDisplay$Pair addressCityDisplay$Pair) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919934095")) {
            iSurgeon.surgeon$dispatch("1919934095", new Object[]{this, addressCityDisplay$Pair});
        } else {
            if (addressCityDisplay$Pair == null) {
                return;
            }
            CyPrCtPickerResult cyPrCtPickerResult = this.m;
            cyPrCtPickerResult.cityName = addressCityDisplay$Pair.value;
            cyPrCtPickerResult.cityId = addressCityDisplay$Pair.key;
            completeSelection();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1894742885")) {
            iSurgeon.surgeon$dispatch("1894742885", new Object[]{this, view});
        } else {
            int id = view.getId();
            s((id == 2131367775 || id != 2131367173) ? 0 : 1);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-484816871")) {
            iSurgeon.surgeon$dispatch("-484816871", new Object[]{this, configuration});
        } else {
            super.onConfigurationChanged(configuration);
            dismissTipView();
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
    public void onCreate(Bundle bundle) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-469754213")) {
            iSurgeon.surgeon$dispatch("-469754213", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558982);
        com.aliexpress.component.countrypicker.e.a(this);
        this.H = System.currentTimeMillis();
        Intent intent = getIntent();
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                this.m = (CyPrCtPickerResult) extras.getParcelable("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT");
            }
            this.n = intent.getStringExtra("EXTRA_SHIPPING_ADDRESS_TITLE");
            intent.getBooleanExtra("EXTRA_SHIPPING_ADDRESS_IS_USE_SERVER", true);
            this.o = intent.getBooleanExtra("EXTRA_SHIPPING_ADDRESS_IS_USE_LOCAL_ADDRESS", false);
            intent.getBooleanExtra("EXTRA_SHIPPING_ADDRESS_IS_AUTO_SAVE_COUNTRY", true);
            this.p = intent.getIntExtra("EXTRA_SHIPPING_ADDRESS_NAV_INDEX", 0);
            this.q = intent.getStringExtra("EXTRA_SHIPPING_ADDRESS_TARGET_LANGUAGE");
            this.r = intent.getStringArrayListExtra("EXTRA_SHIPPING_ADDRESS_CUSTOM_PROVINCE_CODE_LIST");
            this.s = intent.getStringArrayListExtra("EXTRA_SHIPPING_ADDRESS_CUSTOM_CITY_CODE_LIST");
            String stringExtra = intent.getStringExtra(EXTRA_SHIPPING_ADDRESS_REQ_SOURCE);
            this.mReqSource = stringExtra;
            if (TextUtils.isEmpty(stringExtra)) {
                this.mReqSource = CyPrCtPickerV2ResultParams.TYPE_OTHER;
            }
            Serializable serializableExtra = intent.getSerializableExtra(EXTRA_SHIPPING_ADDRESS_PAGE_EXTRA_STATIS);
            if (serializableExtra != null && (serializableExtra instanceof HashMap)) {
                this.t = (HashMap) serializableExtra;
            }
            Serializable serializableExtra2 = intent.getSerializableExtra(EXTRA_SHIPPING_ADDRESS_CLICK_EXTRA_STATIS);
            if (serializableExtra2 != null && (serializableExtra2 instanceof HashMap)) {
            }
            Serializable serializableExtra3 = intent.getSerializableExtra(EXTRA_SHIPPING_ADDRESS_CUSTOM_EVENT_EXTRA_STATIS);
            if (serializableExtra3 != null && (serializableExtra3 instanceof HashMap)) {
                this.u = (HashMap) serializableExtra3;
            }
        }
        if (this.m == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "910977864")) {
            iSurgeon2.surgeon$dispatch("910977864", new Object[]{this});
        } else {
            CyPrCtPickerResult cyPrCtPickerResult = this.m;
            if (cyPrCtPickerResult != null) {
                HashMap map = this.J;
                map.put("reqLevel1", cyPrCtPickerResult.countryId);
                boolean zIsEmpty = TextUtils.isEmpty(this.m.provinceId);
                String str2 = ImageSet.ID_ALL_MEDIA;
                if (!zIsEmpty || !TextUtils.isEmpty(this.m.provinceName)) {
                    if (TextUtils.isEmpty(this.m.provinceId)) {
                        str = !TextUtils.isEmpty(this.m.provinceName) ? ImageSet.ID_ALL_MEDIA : "0";
                    } else {
                        str = this.m.provinceId;
                    }
                    map.put("reqLevel2", str);
                }
                if (!TextUtils.isEmpty(this.m.cityId) || !TextUtils.isEmpty(this.m.cityName)) {
                    if (!TextUtils.isEmpty(this.m.cityId)) {
                        str2 = this.m.cityId;
                    } else if (TextUtils.isEmpty(this.m.cityName)) {
                        str2 = "0";
                    }
                    map.put("reqLevel3", str2);
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "940639039")) {
            iSurgeon3.surgeon$dispatch("940639039", new Object[]{this});
        } else {
            this.h = findViewById(2131364754);
            this.d = (TextView) findViewById(2131362893);
            this.e = (TextView) findViewById(2131367775);
            this.f = (TextView) findViewById(2131367173);
            this.g = (ImageView) findViewById(2131364100);
            this.i = findViewById(2131363557);
            this.j = (TextView) findViewById(2131368032);
            this.a = (ImageView) findViewById(2131364161);
            this.b = (ViewPager) findViewById(2131368501);
            this.A = findViewById(2131364734);
            this.x = findViewById(2131364735);
            this.y = findViewById(2131363517);
            this.z = (Button) findViewById(2131362506);
            this.A.setBackgroundColor(getResources().getColor(2131101136));
            this.a.setOnClickListener(new l(this));
            this.z.setOnClickListener(new m(this));
            this.b.addOnPageChangeListener(this.onPageChangeListener);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-622028021")) {
            iSurgeon4.surgeon$dispatch("-622028021", new Object[]{this});
        } else {
            d61.e.b().a(new g(this), new h(this), true);
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "434313371")) {
            iSurgeon.surgeon$dispatch("434313371", new Object[]{this});
            return;
        }
        super.onDestroy();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1494644442")) {
            iSurgeon2.surgeon$dispatch("-1494644442", new Object[]{this});
        } else if (this.m != null) {
            long jCeil = (long) Math.ceil(((System.currentTimeMillis() - this.H) * 1.0d) / 1000.0d);
            HashMap map = new HashMap();
            HashMap<String, String> map2 = this.u;
            if (map2 != null && !map2.isEmpty()) {
                map.putAll(this.u);
            }
            map.put("actionType", this.I ? "OK" : "cancel");
            map.put("pageStay", String.valueOf(jCeil));
            map.put("reqSource", this.mReqSource);
            map.put("reqCountryCode", this.m.countryId);
            if (this.I) {
                map.put("respLevel1", this.m.countryId);
                CyPrCtPickerResult cyPrCtPickerResult = this.m;
                if (cyPrCtPickerResult.isHasProvince) {
                    map.put("respLevel2", !TextUtils.isEmpty(cyPrCtPickerResult.provinceId) ? this.m.provinceId : "0");
                }
                CyPrCtPickerResult cyPrCtPickerResult2 = this.m;
                if (cyPrCtPickerResult2.isHasCity) {
                    map.put("respLevel3", TextUtils.isEmpty(cyPrCtPickerResult2.cityId) ? "0" : this.m.cityId);
                }
            }
            map.putAll(this.J);
            ke.i.u("AEAddressRegionSelect", map);
        }
        dismissTipView();
    }

    @Override // com.aliexpress.component.countrypicker.v2.ui.SelectProvinceFragmentV2.b
    public void onProvinceSelected(com.aliexpress.component.countrypicker.a aVar) {
        AddressNode addressNode;
        List children;
        boolean zBooleanValue = false;
        zBooleanValue = false;
        zBooleanValue = false;
        zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726511376")) {
            iSurgeon.surgeon$dispatch("1726511376", new Object[]{this, aVar});
            return;
        }
        if (aVar == null) {
            return;
        }
        if (aVar.a.equals(this.m.provinceId) && com.aliexpress.service.utils.x.f(aVar.a)) {
            if (w()) {
                s(1);
                return;
            } else {
                completeSelection();
                return;
            }
        }
        this.m.clearCity();
        this.l = null;
        CyPrCtPickerResult cyPrCtPickerResult = this.m;
        String str = aVar.a;
        cyPrCtPickerResult.provinceId = str;
        cyPrCtPickerResult.provinceName = aVar.b;
        this.p = 1;
        String str2 = cyPrCtPickerResult.countryId;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-519128481")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-519128481", new Object[]{this, str2, str})).booleanValue();
        } else if (!com.aliexpress.service.utils.x.c(str2) && !com.aliexpress.service.utils.x.c(str) && (addressNode = this.k) != null && (children = addressNode.getChildren()) != null) {
            boolean z = false;
            for (int i = 0; i < children.size(); i++) {
                AddressNode addressNode2 = (AddressNode) children.get(i);
                if (addressNode2 != null && addressNode2.getCode() != null && addressNode2.getCode().equalsIgnoreCase(str) && addressNode2.isHasChildren()) {
                    z = true;
                }
            }
            zBooleanValue = z;
        }
        if (!zBooleanValue) {
            completeSelection();
        } else {
            this.m.isHasCity = true;
            x();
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
        if (InstrumentAPI.support(iSurgeon, "602523878")) {
            iSurgeon.surgeon$dispatch("602523878", new Object[]{this, textView, Integer.valueOf(i)});
        } else if (Build.VERSION.SDK_INT < 23) {
            textView.setTextAppearance(getApplicationContext(), i);
        } else {
            androidx.core.widget.n.b(textView, i);
        }
    }

    public final AddressNode q(AddressNode addressNode) {
        ArrayList<String> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1097684417")) {
            return (AddressNode) iSurgeon.surgeon$dispatch("-1097684417", new Object[]{this, addressNode});
        }
        if (addressNode != null && (arrayList = this.s) != null && arrayList.size() != 0) {
            ArrayList arrayList2 = new ArrayList();
            List<AddressNode> children = addressNode.getChildren();
            if (children != null && children.size() > 0) {
                for (AddressNode addressNode2 : children) {
                    if (this.s.contains(addressNode2.getCode())) {
                        arrayList2.add(addressNode2);
                    }
                }
            }
            addressNode.children = arrayList2;
        }
        return addressNode;
    }

    public final AddressNode r(AddressNode addressNode) {
        ArrayList<String> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1244557572")) {
            return (AddressNode) iSurgeon.surgeon$dispatch("1244557572", new Object[]{this, addressNode});
        }
        if (addressNode != null && (arrayList = this.r) != null && arrayList.size() != 0) {
            ArrayList arrayList2 = new ArrayList();
            List<AddressNode> children = addressNode.getChildren();
            if (children != null && children.size() > 0) {
                for (AddressNode addressNode2 : children) {
                    if (this.r.contains(addressNode2.getCode())) {
                        arrayList2.add(addressNode2);
                    }
                }
            }
            addressNode.children = arrayList2;
        }
        return addressNode;
    }

    public final void s(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2039308370")) {
            iSurgeon.surgeon$dispatch("2039308370", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        d dVar = this.c;
        if (dVar != null && i < dVar.g) {
            this.b.setCurrentItem(i);
        }
        n(i);
    }

    public void showFailView() {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1270691148")) {
            iSurgeon.surgeon$dispatch("-1270691148", new Object[]{this});
            return;
        }
        if (!isAlive() || (view = this.x) == null || view.getVisibility() == 0) {
            return;
        }
        hideLoadingView();
        this.x.setVisibility(0);
        this.y.setVisibility(0);
    }

    public void showLoadingView() {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "292782482")) {
            iSurgeon.surgeon$dispatch("292782482", new Object[]{this});
        } else {
            if (!isAlive() || (view = this.A) == null || view.getVisibility() == 0) {
                return;
            }
            hideFailView();
            this.A.setVisibility(0);
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }

    public final void t(AddressI18nMap addressI18nMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539229754")) {
            iSurgeon.surgeon$dispatch("-539229754", new Object[]{this, addressI18nMap});
        } else if (addressI18nMap != null) {
            this.mProvinceNavTitle = addressI18nMap.provinceNavTitle;
            this.mTipBegin = addressI18nMap.tipBegin;
            this.mTipEnd = addressI18nMap.tipEnd;
            this.mTipLink = addressI18nMap.tipLink;
        }
    }

    public final int u() {
        boolean zBooleanValue;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1314026250")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1314026250", new Object[]{this})).intValue();
        }
        int i2 = this.p;
        CyPrCtPickerResult cyPrCtPickerResult = this.m;
        String str = cyPrCtPickerResult.provinceId;
        String str2 = cyPrCtPickerResult.provinceName;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-97456964")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-97456964", new Object[]{this})).booleanValue();
        } else {
            zBooleanValue = !com.aliexpress.service.utils.x.c(this.mProvinceListJson);
        }
        if (zBooleanValue) {
            if (com.aliexpress.service.utils.x.f(str)) {
                this.e.setText(str2);
            } else {
                this.e.setText(this.mProvinceNavTitle);
            }
            this.e.setOnClickListener(this);
            if (i2 == 0) {
                D(this.e);
            } else {
                E(this.e);
            }
            this.h.setVisibility(0);
            i = 1;
        } else {
            this.e.setText(this.mProvinceNavTitle);
            TextView textView = this.e;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1727024290")) {
                iSurgeon3.surgeon$dispatch("1727024290", new Object[]{this, textView});
            } else {
                p(textView, 2131953117);
                o(textView, 0);
            }
            this.e.setOnClickListener(null);
            this.h.setVisibility(8);
            i = 0;
        }
        String str3 = this.m.cityName;
        if (!w()) {
            this.f.setVisibility(8);
            this.f.setOnClickListener(null);
            this.g.setVisibility(8);
            return i;
        }
        int i3 = i + 1;
        this.f.setVisibility(0);
        this.g.setVisibility(0);
        if (com.aliexpress.service.utils.x.f(str3)) {
            this.f.setText(str3);
        } else {
            this.f.setText(this.mCityNavTitle);
        }
        this.f.setOnClickListener(this);
        if (i2 == 1) {
            D(this.f);
            return i3;
        }
        E(this.f);
        return i3;
    }

    public final void v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1195838228")) {
            iSurgeon.surgeon$dispatch("1195838228", new Object[]{this});
            return;
        }
        String str = this.mTipBegin;
        String str2 = this.mTipEnd;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "32696798")) {
                iSurgeon2.surgeon$dispatch("32696798", new Object[]{this});
                return;
            } else {
                this.G = true;
                return;
            }
        }
        String strTrim = str.trim();
        String strB = android.taobao.windvane.jsbridge.api.d.b(strTrim, str2.trim());
        int length = strB.length();
        int length2 = strTrim.length();
        if (length2 == 0) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "32696798")) {
                iSurgeon3.surgeon$dispatch("32696798", new Object[]{this});
                return;
            } else {
                this.G = true;
                return;
            }
        }
        this.j.setOnClickListener(new a());
        try {
            SpannableString spannableString = new SpannableString(strB);
            spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(2131100054)), length2, length, 33);
            this.j.setText(spannableString);
        } catch (Exception e2) {
            com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e2, new Object[0]);
        }
    }

    public final boolean w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1094207839")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1094207839", new Object[]{this})).booleanValue();
        }
        return !com.aliexpress.service.utils.x.c(this.mCityListJson);
    }

    public final void x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1203559845")) {
            iSurgeon.surgeon$dispatch("1203559845", new Object[]{this});
            return;
        }
        this.B.sendEmptyMessage(1);
        tg0.b bVarC = tg0.b.c();
        CyPrCtPickerResult cyPrCtPickerResult = this.m;
        bVarC.b(cyPrCtPickerResult.countryId, cyPrCtPickerResult.provinceId, this.q, this.o, new c());
    }

    public final void y(AddressNode addressNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "460604795")) {
            iSurgeon.surgeon$dispatch("460604795", new Object[]{this, addressNode});
            return;
        }
        if (addressNode != null) {
            try {
                AddressNode addressNodeQ = q(addressNode);
                this.l = addressNodeQ;
                int i = ie.a.a;
                this.mCityListJson = JSON.toJSONString(addressNodeQ);
                AddressNode addressNode2 = this.l;
                if (addressNode2 != null) {
                    AddressI18nMap addressI18nMap = addressNode2.i18nMap;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "87714667")) {
                        iSurgeon2.surgeon$dispatch("87714667", new Object[]{this, addressI18nMap});
                    } else if (addressI18nMap != null) {
                        this.mCityNavTitle = addressI18nMap.cityNavTitle;
                    }
                }
            } catch (Exception e2) {
                com.aliexpress.service.utils.l.d("ShippingAddressSelectActivity", e2, new Object[0]);
            }
        }
        if (this.l == null || com.aliexpress.service.utils.x.c(this.mCityListJson)) {
            completeSelection();
        }
        SelectCityFragment selectCityFragment = this.w;
        if (selectCityFragment != null) {
            if (selectCityFragment.isAdded()) {
                C(this.w, true);
            } else {
                C(this.w, false);
            }
        }
        z();
    }

    public final void z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608136214")) {
            iSurgeon.surgeon$dispatch("1608136214", new Object[]{this});
            return;
        }
        v();
        G();
        int iU = u();
        if (this.c == null) {
            this.c = new d(getSupportFragmentManager());
        }
        this.c.setCount(iU);
        ViewPager viewPager = this.b;
        if (viewPager != null && viewPager.getAdapter() == null) {
            this.b.setAdapter(this.c);
        }
        this.c.notifyDataSetChanged();
        int i = this.p;
        if (i < iU) {
            this.b.setCurrentItem(i);
        }
    }
}
