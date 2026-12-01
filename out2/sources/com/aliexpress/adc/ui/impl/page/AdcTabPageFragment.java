package com.aliexpress.adc.ui.impl.page;

import android.net.Uri;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.prefetch.html.j;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import com.aliexpress.adc.ui.model.mvvm.AdcAppViewModel;
import com.aliexpress.adc.utils.w;
import com.aliexpress.adc.utils.y;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.g;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/aliexpress/adc/ui/impl/page/AdcTabPageFragment;", "Lcom/aliexpress/adc/ui/impl/page/AdcPageFragment;", "<init>", "()V", "Lkotlin/l;", "checkUCInitStatus", "processTabSnapShotUrlConvert", "onBindUI", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AdcTabPageFragment extends AdcPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private final void checkUCInitStatus() {
        AdcAppInfoBean mAppInfoBean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211534928")) {
            iSurgeon.surgeon$dispatch("211534928", new Object[]{this});
            return;
        }
        try {
            if (!b0.a.a().c()) {
                AdcAppViewModel adcAppViewModel = (AdcAppViewModel) y.a(this, AdcAppViewModel.class);
                if (adcAppViewModel != null && (mAppInfoBean = adcAppViewModel.getMAppInfoBean()) != null) {
                    mAppInfoBean.resetUri(w.a.a(mAppInfoBean.getOriginUri(), i0.k(new Pair[]{new Pair("noUC", "true")})));
                }
                return;
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    private final void processTabSnapShotUrlConvert() {
        AdcAppViewModel adcAppViewModel;
        AdcAppInfoBean mAppInfoBean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "792706068")) {
            iSurgeon.surgeon$dispatch("792706068", new Object[]{this});
            return;
        }
        com.aliexpress.adc.config.e eVar = com.aliexpress.adc.config.e.d;
        if (!eVar.u() || (adcAppViewModel = (AdcAppViewModel) y.a(this, AdcAppViewModel.class)) == null || (mAppInfoBean = adcAppViewModel.getMAppInfoBean()) == null) {
            return;
        }
        Uri originUri = mAppInfoBean.getOriginUri();
        if (sr.l.a(originUri)) {
            dr.c cVarA = dr.a.a.a();
            if (cVarA == null || !cVarA.b(originUri)) {
                j jVar = j.a;
                boolean zD = jVar.d(originUri);
                if (!zD && eVar.c("enable_use_direct_snapshot_for_embed", true)) {
                    String strH = com.aliexpress.adc.config.d.d.h("prerender_activity_id", "300003448");
                    String strG = er.a.g(originUri);
                    if (strG.length() > 0 && kotlin.text.w.u(strH, strG, false)) {
                        zD = jVar.d(w.a.g(originUri, r.g(new String[]{"adc_scenetype", "embed"})));
                        com.aliexpress.adc.utils.d.e("AdcTabPageFragment, embed scene, hit direct snapshot, exist = " + zD);
                    }
                }
                if (zD) {
                    mAppInfoBean.resetUri(jVar.c(originUri));
                    StringBuilder sb = new StringBuilder("bindUI, hit snapshot, index = ");
                    Bundle arguments = getArguments();
                    sb.append(arguments != null ? Integer.valueOf(arguments.getInt("tabIndex")) : null);
                    sb.append(" , pageId = ");
                    sb.append(er.a.m(originUri));
                    com.aliexpress.adc.utils.d.e(sb.toString());
                }
            }
        }
    }

    @Override // com.aliexpress.adc.ui.impl.page.AdcPageFragment
    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    @Override // com.aliexpress.adc.ui.base.BaseAdcAppFragment
    public void onBindUI() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-131033454")) {
            iSurgeon.surgeon$dispatch("-131033454", new Object[]{this});
        } else {
            processTabSnapShotUrlConvert();
            checkUCInitStatus();
        }
    }

    @Override // com.aliexpress.adc.ui.impl.page.AdcPageFragment
    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
