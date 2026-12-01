package com.alibaba.aliexpress.android.search;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBaseOverFlowActivity;
import com.aliexpress.framework.module.adapter.OverflowAdapter;
import com.aliexpress.service.utils.l;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ke.i;
import t8.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ProductListActivity extends AEBaseOverFlowActivity implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String PRICE_BREAK_QUERY = "OldAddOnQuery";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f6611a = Pattern.compile("www.aliexpress.com/category/(\\d+)/(.+).htm");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x7.a f6612b;

    public int getMaxStackSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851102544")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1851102544", new Object[]{this})).intValue();
        }
        return 4;
    }

    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1148826573") ? (String) iSurgeon.surgeon$dispatch("1148826573", new Object[]{this}) : "ProductList";
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public final xb.a n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606735846")) {
            return (xb.a) iSurgeon.surgeon$dispatch("-606735846", new Object[]{this});
        }
        if (this.f6612b == null) {
            this.f6612b = new x7.a(this);
        }
        return this.f6612b;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needMaxStackSizeControl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557358490")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("557358490", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-149309275")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-149309275", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463861668")) {
            iSurgeon.surgeon$dispatch("1463861668", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), intent});
        } else {
            super/*com.aliexpress.framework.base.AEBasicActivity*/.onActivityResult(i10, i11, intent);
            this.f6612b.c(i10, i11, intent);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861186021")) {
            iSurgeon.surgeon$dispatch("-1861186021", new Object[]{this, configuration});
        } else {
            super/*com.aliexpress.framework.base.AEBasicActivity*/.onConfigurationChanged(configuration);
        }
    }

    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813921309")) {
            iSurgeon.surgeon$dispatch("813921309", new Object[]{this, bundle});
            return;
        }
        i.K("ProductList");
        super.onCreate(bundle);
        n().onCreate(bundle);
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "368192157")) {
            iSurgeon.surgeon$dispatch("368192157", new Object[]{this});
        } else {
            super.onDestroy();
        }
    }

    public void onNewIntent(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939096376")) {
            iSurgeon.surgeon$dispatch("939096376", new Object[]{this, intent});
        } else {
            super/*com.aliexpress.framework.base.AEBasicActivity*/.onNewIntent(intent);
            n().a(intent);
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2024974982")) {
            iSurgeon.surgeon$dispatch("2024974982", new Object[]{this});
        } else {
            super/*com.aliexpress.framework.base.AEBasicActivity*/.onResume();
            n().onResume();
        }
    }

    public OverflowAdapter.OverflowType overflowType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1909099641") ? (OverflowAdapter.OverflowType) iSurgeon.surgeon$dispatch("1909099641", new Object[]{this}) : OverflowAdapter.OverflowType.All;
    }

    public void parseURLParams() {
        Uri data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2031142288")) {
            iSurgeon.surgeon$dispatch("2031142288", new Object[]{this});
            return;
        }
        try {
            super/*com.aliexpress.framework.base.BaseBusinessActivity*/.parseURLParams();
            if (getIntent() == null || (data = getIntent().getData()) == null) {
                return;
            }
            Matcher matcher = this.f6611a.matcher(data.toString());
            if (matcher.find()) {
                getIntent().putExtra("CATEGORY_ID", matcher.group(1));
            }
            if (TextUtils.isEmpty(data.getQueryParameter("CatId"))) {
                return;
            }
            getIntent().putExtra("CATEGORY_ID", data.getQueryParameter("CatId"));
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
