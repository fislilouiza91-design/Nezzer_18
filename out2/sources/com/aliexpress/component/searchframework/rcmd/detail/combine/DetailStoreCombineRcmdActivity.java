package com.aliexpress.component.searchframework.rcmd.detail.combine;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.b;
import com.alibaba.aliexpress.android.newsearch.search.collectbill.CollectViewCreator;
import com.alibaba.aliexpress.android.newsearch.search.collectbill.ICollectBillViewCreator;
import com.alibaba.aliexpress.android.search.core.pop.feedback.m;
import com.alibaba.aliexpress.android.search.core.pop.feedback.n;
import com.alibaba.aliexpress.android.search.core.pop.feedback.o;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import ee0.a;
import java.util.HashMap;
import java.util.Map;
import tg0.e;
import tg0.i;
import wa0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class DetailStoreCombineRcmdActivity extends AEBasicActivity implements ICollectBillViewCreator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String KEY_TPP_PARAMS = "tppParams";
    public CollectViewCreator a;
    public RelativeLayout b;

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
    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "341354605")) {
            iSurgeon.surgeon$dispatch("341354605", new Object[]{this});
        } else {
            super/*com.aliexpress.framework.AlgBaseActivity*/.finish();
            overridePendingTransition(0, 2130771981);
        }
    }

    @Nullable
    public CollectViewCreator getCollectCreator() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-443914348") ? (CollectViewCreator) iSurgeon.surgeon$dispatch("-443914348", new Object[]{this}) : this.a;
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
    public Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "308355194")) {
            return (Map) iSurgeon.surgeon$dispatch("308355194", new Object[]{this});
        }
        HashMap map = new HashMap();
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("combineOrder");
            if (!TextUtils.isEmpty(stringExtra)) {
                map.put("combineOrder", stringExtra);
            }
        }
        map.put("countryId", e.q().g());
        map.put("language", i.e().getAppLanguage());
        return map;
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1704019979")) {
            iSurgeon.surgeon$dispatch("-1704019979", new Object[]{this});
        } else {
            finish();
            ke.i.D((String) null, "Close");
        }
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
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
    public final void o(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065971823")) {
            iSurgeon.surgeon$dispatch("1065971823", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        setContainerHeight(z);
        DetailStoreCombineRcmdNewFragment detailStoreCombineRcmdNewFragmentF2 = DetailStoreCombineRcmdNewFragment.F2(getIntent());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        b bVar = new b(supportFragmentManager);
        bVar.j(2131361945, detailStoreCombineRcmdNewFragmentF2, "DetailStoreCombineRcmdFragment");
        bVar.o(true);
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671990450")) {
            iSurgeon.surgeon$dispatch("-1671990450", new Object[]{this});
        } else {
            finish();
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
        Exception exc;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-951417041")) {
            iSurgeon.surgeon$dispatch("-951417041", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558493);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(2131361946);
        this.b = relativeLayout;
        relativeLayout.setOnClickListener(new a());
        ke.i.g("detail_cart_exp", getKvMap());
        findViewById(2131361949).setOnClickListener(new m(this, 5));
        findViewById(2131361944).setOnClickListener(new n(this, 5));
        findViewById(2131361948).setOnClickListener(new o(this, 4));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-507803606")) {
            iSurgeon2.surgeon$dispatch("-507803606", new Object[]{this});
            return;
        }
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("combineOrder");
            if (TextUtils.isEmpty(stringExtra) || !"true".equals(stringExtra)) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "731720478")) {
                    iSurgeon3.surgeon$dispatch("731720478", new Object[]{this});
                    return;
                } else {
                    setContainerHeight(false);
                    return;
                }
            }
            this.a = new CollectViewCreator();
            HashMap map = new HashMap();
            String stringExtra2 = intent.getStringExtra("shopCart");
            Bundle extras = intent.getExtras();
            if (extras != null && extras.keySet() != null) {
                try {
                    String string = extras.getString("combineOrderParams");
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject jSONObject = JSON.parseObject(string).getJSONObject("progressInfo");
                        String string2 = "false";
                        if (jSONObject != null) {
                            try {
                                string2 = jSONObject.getString("progressFinish");
                            } catch (Exception e) {
                                exc = e;
                                exc.printStackTrace();
                            }
                        }
                        for (String str : extras.keySet()) {
                            Object obj = extras.get(str);
                            if (obj != null) {
                                map.put(str, obj);
                            }
                        }
                        try {
                            this.a.createBillView(this, map, stringExtra2, "detail", false);
                            o("true".equals(string2));
                        } catch (Exception e2) {
                            e = e2;
                            exc = e;
                            exc.printStackTrace();
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127314479")) {
            iSurgeon.surgeon$dispatch("2127314479", new Object[]{this});
            return;
        }
        super.onDestroy();
        CollectViewCreator collectViewCreator = this.a;
        if (collectViewCreator != null) {
            collectViewCreator.destroy();
            this.a = null;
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
    public void setContainerHeight(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762133830")) {
            iSurgeon.surgeon$dispatch("-762133830", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        int iA = c.a();
        int iA2 = com.aliexpress.service.utils.a.a(this, 244.0f);
        if (!z) {
            iA2 = (int) (iA * 0.75f);
        }
        if (layoutParams != null) {
            layoutParams.height = iA2;
        } else {
            layoutParams = new FrameLayout.LayoutParams(-1, iA2);
        }
        this.b.setLayoutParams(layoutParams);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
