package com.alibaba.aliexpress.android.search.nav;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;
import androidx.p002lifecycle.z0;
import com.alibaba.aliexpress.android.search.activate.bean.EventSearchDoorAtmosphere;
import com.alibaba.aliexpress.android.search.activate.bean.HeaderAtmosphereBean;
import com.alibaba.aliexpress.android.search.activate.nav.SearchAncFragment;
import com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import com.alibaba.droid.ripper.c;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.annotation.Subscribe;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.module.search.service.ISearchService;
import com.aliexpress.service.utils.x;
import java.io.Serializable;
import java.util.List;
import ke.i;
import oi.d;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SearchActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String KEY_BACK_RELOAD_HINT = "back_reload_hint";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7347a = true;

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1348415172")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1348415172", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    public int getMaxStackSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "910496778")) {
            return ((Integer) iSurgeon.surgeon$dispatch("910496778", new Object[]{this})).intValue();
        }
        IHomeService serviceInstance = c.getServiceInstance(IHomeService.class);
        return (serviceInstance == null || !serviceInstance.isFoldDevice()) ? 1 : 2;
    }

    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1670109613") ? (String) iSurgeon.surgeon$dispatch("-1670109613", new Object[]{this}) : "Search";
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    @RequiresApi(api = 23)
    public final Drawable n(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1056055327")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-1056055327", new Object[]{this, Integer.valueOf(i10)});
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        shapeDrawable.getPaint().setColor(-1);
        Rect rect = new Rect();
        rect.top = 0;
        rect.left = 0;
        rect.bottom = 10;
        rect.right = 10;
        shapeDrawable.setBounds(rect);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RectShape());
        shapeDrawable2.getPaint().setColor(i10);
        Rect rect2 = new Rect();
        rect2.top = 0;
        rect2.left = 0;
        rect2.bottom = 10;
        rect2.right = 10;
        shapeDrawable2.setBounds(rect2);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, shapeDrawable2});
        layerDrawable.setLayerHeight(1, com.aliexpress.service.utils.a.a(this, 120.0f));
        return layerDrawable;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needMaxStackSizeControl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-226311596")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-226311596", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-176733141")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-176733141", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-368484874")) {
            iSurgeon.surgeon$dispatch("-368484874", new Object[]{this});
        } else {
            super.onBackPressed();
            overridePendingTransition(0, 0);
        }
    }

    public void onCreate(Bundle bundle) {
        List<AeSearchBarActionPointDTO> querys;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1381542871")) {
            iSurgeon.surgeon$dispatch("1381542871", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        e.j(((AEBasicActivity) this).TAG, "srpTemplatePreload time = currentTimes =" + (System.currentTimeMillis() - jCurrentTimeMillis));
        setContentView(2131559965);
        if (bundle == null) {
            CharSequence charSequenceExtra = getIntent().getCharSequenceExtra("query");
            String stringExtra = getIntent().getStringExtra("companyId");
            getIntent().getStringExtra(SearchPageParams.KEY_ST);
            String stringExtra2 = getIntent().getStringExtra(com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams.KEY_SELLER_ADMIN_SEQ);
            String stringExtra3 = getIntent().getStringExtra("sellerId");
            this.f7347a = getIntent().getBooleanExtra(KEY_BACK_RELOAD_HINT, true);
            Serializable serializableExtra = getIntent().getSerializableExtra(KEY_BACK_RELOAD_HINT);
            if (serializableExtra instanceof String) {
                try {
                    this.f7347a = Boolean.parseBoolean((String) serializableExtra);
                } catch (Exception e10) {
                    e.i(((AEBasicActivity) this).TAG, a8.a.a(CodeInputView.EMPTY_TEXT, e10));
                }
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-486599208")) {
                iSurgeon2.surgeon$dispatch("-486599208", new Object[]{this});
            } else {
                String stringExtra4 = getIntent().getStringExtra("index");
                if (x.f(stringExtra4)) {
                    try {
                        int i10 = Integer.parseInt(stringExtra4);
                        oa.e eVarD = oa.c.a().d();
                        if (eVarD != null && eVarD.c() != null && (querys = eVarD.c().getQuerys()) != null && querys.size() > 0 && i10 < querys.size()) {
                            oa.c.a().e(querys.get(i10));
                        }
                    } catch (Exception e11) {
                        e.i(((AEBasicActivity) this).TAG, a8.a.a(CodeInputView.EMPTY_TEXT, e11));
                    }
                }
            }
            String stringExtra5 = getIntent().getStringExtra("priceBreak");
            if (stringExtra2 == null) {
                try {
                    Uri data = getIntent().getData();
                    if (data != null) {
                        data.getQueryParameter(com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams.KEY_SELLER_ADMIN_SEQ);
                    }
                } catch (Exception e12) {
                    e.h("SearchActivity", e12, new Object[0]);
                }
            }
            if (stringExtra3 == null) {
                try {
                    Uri data2 = getIntent().getData();
                    if (data2 != null) {
                        stringExtra3 = data2.getQueryParameter("sellerId");
                    }
                } catch (Exception e13) {
                    e.h("SearchActivity", e13, new Object[0]);
                }
            }
            if (getIntent().getStringExtra("storeNo") == null) {
                try {
                    Uri data3 = getIntent().getData();
                    if (data3 != null) {
                        data3.getQueryParameter("storeNo");
                    }
                } catch (Exception e14) {
                    e.h("SearchActivity", e14, new Object[0]);
                }
            }
            boolean booleanExtra = getIntent().getBooleanExtra("af_only", false);
            String stringExtra6 = getIntent().getStringExtra("searchBizScene");
            if (stringExtra6 == null) {
                try {
                    Uri data4 = getIntent().getData();
                    if (data4 != null) {
                        stringExtra6 = data4.getQueryParameter("searchBizScene");
                    }
                } catch (Exception e15) {
                    e.h("SearchActivity", e15, new Object[0]);
                }
                String str = stringExtra6;
                if (str != null) {
                    getIntent().putExtra("searchBizScene", str);
                }
            }
            if (stringExtra3 != null && getIntent().getStringExtra("sellerId") == null) {
                getIntent().putExtra("sellerId", stringExtra3);
            }
            AEBasicFragment searchAncFragment = new SearchAncFragment();
            if (Build.VERSION.SDK_INT >= 23) {
                d.e(getResources().getColor(2131101134), 0, this);
            } else {
                d.e(getResources().getColor(2131099903), 112, this);
            }
            d.d(this, findViewById(2131362912));
            d.g(this);
            Bundle bundle2 = new Bundle();
            bundle2.putCharSequence("query", charSequenceExtra);
            bundle2.putString("companyId", stringExtra);
            bundle2.putBoolean("af_only", booleanExtra);
            bundle2.putString("priceBreak", stringExtra5);
            if (getIntent().getExtras() != null) {
                bundle2.putAll(getIntent().getExtras());
            }
            searchAncFragment.setArguments(bundle2);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
            bVar.j(2131362912, searchAncFragment, "searchFragment");
            bVar.o(false);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1952765054")) {
                iSurgeon3.surgeon$dispatch("1952765054", new Object[]{this});
            } else {
                ((j8.b) new z0(this).a(j8.b.class)).T0(this);
            }
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1017954284")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1017954284", new Object[]{this, menu})).booleanValue();
        }
        return true;
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1814936791")) {
            iSurgeon.surgeon$dispatch("1814936791", new Object[]{this});
            return;
        }
        super.onDestroy();
        if (this.f7347a) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1927817032")) {
                iSurgeon2.surgeon$dispatch("-1927817032", new Object[0]);
            } else {
                c.getServiceInstance(ISearchService.class).asycGetSearchBoxHintData(new b(), true);
            }
        }
    }

    @Subscribe
    public void onHeaderAtmosphere(EventSearchDoorAtmosphere eventSearchDoorAtmosphere) {
        HeaderAtmosphereBean headerAtmosphereBean;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006591693")) {
            iSurgeon.surgeon$dispatch("-2006591693", new Object[]{this, eventSearchDoorAtmosphere});
            return;
        }
        if (Build.VERSION.SDK_INT < 23 || (headerAtmosphereBean = eventSearchDoorAtmosphere.headerAtmosphereBean) == null || (str = headerAtmosphereBean.color) == null) {
            return;
        }
        try {
            findViewById(2131362912).setBackground(n(Color.parseColor(str)));
            getWindow().setStatusBarColor(0);
            getWindow().getDecorView().setSystemUiVisibility(1024);
            ImageButton imageButton = (ImageButton) findViewById(2131367868);
            if (imageButton != null) {
                imageButton.setImageResource(2131232887);
            }
            ImageView imageView = (ImageView) findViewById(2131366245);
            if (imageView != null) {
                imageView.setImageResource(2131233908);
            }
            View viewFindViewById = findViewById(2131361832);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(-1);
                viewFindViewById.setBackgroundResource(2131231359);
            }
            View viewFindViewById2 = findViewById(2131363200);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundResource(2131231343);
            }
            ImageView imageView2 = (ImageView) findViewById(2131366241);
            if (imageView2 != null) {
                imageView2.setImageResource(2131233905);
            }
            View viewFindViewById3 = findViewById(2131368231);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setBackgroundResource(2131233898);
            }
        } catch (Exception e10) {
            e.i(((AEBasicActivity) this).TAG, a8.a.a(CodeInputView.EMPTY_TEXT, e10));
        }
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1360652755") ? ((Boolean) iSurgeon.surgeon$dispatch("-1360652755", new Object[]{this, Integer.valueOf(i10), keyEvent})).booleanValue() : super.onKeyDown(i10, keyEvent);
    }

    public void onNewIntent(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "576739058")) {
            iSurgeon.surgeon$dispatch("576739058", new Object[]{this, intent});
        } else {
            super.onNewIntent(intent);
            setIntent(intent);
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1243900196")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1243900196", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        com.aliexpress.service.utils.a.l(this, true);
        i.D(getPage(), "BackPressed");
        finish();
        return true;
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1823726683")) {
            iSurgeon.surgeon$dispatch("1823726683", new Object[]{this});
        } else {
            super.onPause();
            vm.e.a().f(this);
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1946228468")) {
            iSurgeon.surgeon$dispatch("-1946228468", new Object[]{this});
        } else {
            super.onResume();
            vm.e.a().a(this);
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
