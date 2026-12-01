package com.aliexpress.android.globalhouyiadapter.view;

import android.content.Intent;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.eventcenter.EventCenter;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class HouyiCountryPickerActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int REQUEST_CODE_FOR_COUNTRY_PICKER = 1001;

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2107554532")) {
            iSurgeon.surgeon$dispatch("2107554532", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i == 1001 && intent != null) {
            String stringExtra = intent.getStringExtra("country_code");
            if (stringExtra != null) {
                tg0.e.q().I(stringExtra, "HouyiCountryPickerActivity");
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-529121437")) {
                    iSurgeon2.surgeon$dispatch("-529121437", new Object[]{this});
                } else {
                    b.b.b("shipToEvent", 100, EventCenter.b());
                }
            }
            aj1.j.c("HouyiCountryPickerActivity", "new_shipto_page_click", android.taobao.windvane.jsbridge.c.a("changedCountryCode", stringExtra, "popTrackTag", "true"));
        }
        finish();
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
        if (InstrumentAPI.support(iSurgeon, "-845536547")) {
            iSurgeon.surgeon$dispatch("-845536547", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131559548);
        HashMap map = new HashMap();
        map.put("curCountryCode", tg0.e.q().g());
        map.put("popTrackTag", "true");
        aj1.j.i("HouyiCountryPickerActivity", "new_shipto_page_show", map);
        com.aliexpress.component.countrypicker.b bVar = new com.aliexpress.component.countrypicker.b();
        bVar.k(getString(2131887251));
        bVar.h(false);
        bVar.c(false);
        startActivityForResult(bVar.b(this), 1001);
        overridePendingTransition(2130772035, 2130772036);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
