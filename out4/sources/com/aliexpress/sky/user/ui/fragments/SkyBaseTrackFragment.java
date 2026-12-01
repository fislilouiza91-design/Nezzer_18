package com.aliexpress.sky.user.ui.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.util.c0;
import dm.j;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.g;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class SkyBaseTrackFragment extends SkyBusinessFragment implements ke.f, le.a, com.alibaba.aliexpress.masonry.track.visibility.c, com.aliexpress.sky.user.ui.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String d;
    public com.alibaba.aliexpress.masonry.track.visibility.b e;
    public final String c = getClass().getSimpleName();
    public final g f = new g(this);
    public boolean g = false;

    public final boolean L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1996645917")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1996645917", new Object[]{this})).booleanValue();
        }
        le.a parentFragment = getParentFragment();
        if (parentFragment == null) {
            return true;
        }
        return !(parentFragment instanceof le.a) ? parentFragment.isVisible() : VisibilityLifecycle.VisibleState.VISIBLE.equals(parentFragment.getVisibilityLifecycle().d());
    }

    public final boolean M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-163608073")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-163608073", new Object[]{this})).booleanValue();
        }
        return !getUserVisibleHint() || this.g;
    }

    public final void N2(boolean z) {
        boolean z2;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "242329283")) {
            iSurgeon.surgeon$dispatch("242329283", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1107724821")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1107724821", new Object[]{this, Boolean.valueOf(z)})).booleanValue();
        } else if (!M2() ? isHidden() || !z || !L2() : ((z2 = this.g) && !z) || !z2 || !getUserVisibleHint() || !L2()) {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            getVisibilityLifecycle().a();
        } else if (!M2() || this.g) {
            getVisibilityLifecycle().f();
        }
    }

    public final void generateNewPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962801640")) {
            iSurgeon.surgeon$dispatch("-962801640", new Object[]{this});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.d = ne.a.b(activity.getApplicationContext());
        }
    }

    public final Activity getHostActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-51735800") ? (Activity) iSurgeon.surgeon$dispatch("-51735800", new Object[]{this}) : getActivity();
    }

    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760566153")) {
            return (Map) iSurgeon.surgeon$dispatch("-760566153", new Object[]{this});
        }
        return null;
    }

    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "421907640") ? (String) iSurgeon.surgeon$dispatch("421907640", new Object[]{this}) : this.c;
    }

    public final String getPageId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1715790643")) {
            return (String) iSurgeon.surgeon$dispatch("1715790643", new Object[]{this});
        }
        if (x.c(this.d)) {
            generateNewPageId();
        }
        return this.d;
    }

    public final String getSPM_A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-865041377") ? (String) iSurgeon.surgeon$dispatch("-865041377", new Object[]{this}) : "a1z65";
    }

    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-653690464") ? (String) iSurgeon.surgeon$dispatch("-653690464", new Object[]{this}) : this.c;
    }

    @Override // com.aliexpress.sky.user.ui.a
    @NonNull
    public final String getSelectedCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "615458101")) {
            return (String) iSurgeon.surgeon$dispatch("615458101", new Object[]{this});
        }
        return getHostActivity() instanceof com.aliexpress.sky.user.ui.a ? ((com.aliexpress.sky.user.ui.a) getHostActivity()).getSelectedCountryCode() : SkyConfigManager.l().n(isEnableSelectedCountry());
    }

    public final g getSpmTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "163259502") ? (g) iSurgeon.surgeon$dispatch("163259502", new Object[]{this}) : this.f;
    }

    public final VisibilityLifecycle getVisibilityLifecycle() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1692383335")) {
            return (VisibilityLifecycle) iSurgeon.surgeon$dispatch("1692383335", new Object[]{this});
        }
        com.alibaba.aliexpress.masonry.track.visibility.b bVar = this.e;
        if (bVar != null) {
            return bVar;
        }
        com.alibaba.aliexpress.masonry.track.visibility.b bVar2 = new com.alibaba.aliexpress.masonry.track.visibility.b(this);
        this.e = bVar2;
        return bVar2;
    }

    @Override // com.aliexpress.sky.user.ui.a
    public final boolean isEnableSelectedCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "424494563")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("424494563", new Object[]{this})).booleanValue();
        }
        if (getHostActivity() instanceof com.aliexpress.sky.user.ui.a) {
            return ((com.aliexpress.sky.user.ui.a) getHostActivity()).isEnableSelectedCountry();
        }
        return false;
    }

    public final /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1773613468") ? ((Boolean) iSurgeon.surgeon$dispatch("1773613468", new Object[]{this})).booleanValue() : true ^ TextUtils.isEmpty(this.c);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397094738")) {
            iSurgeon.surgeon$dispatch("397094738", new Object[]{this, bundle});
            return;
        }
        i.K(getPage());
        super.onCreate(bundle);
        getVisibilityLifecycle().b(this);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-536692462")) {
            iSurgeon.surgeon$dispatch("-536692462", new Object[]{this});
        } else {
            super.onDestroy();
            getVisibilityLifecycle().e();
        }
    }

    public void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781894061")) {
            iSurgeon.surgeon$dispatch("781894061", new Object[]{this});
        } else {
            super.onDestroyView();
            c0.j(this);
        }
    }

    public final void onHiddenChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801354510")) {
            iSurgeon.surgeon$dispatch("-1801354510", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super.onHiddenChanged(z);
        try {
            N2(!z);
        } catch (Exception e) {
            l.d("", e, new Object[0]);
            j.a("SkyBaseTrackFragment_onHiddenChanged_error", e);
        }
    }

    public final void onInVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1659901216")) {
            iSurgeon.surgeon$dispatch("-1659901216", new Object[]{this, aVar});
        } else if (needTrack()) {
            c0.l(this);
        }
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1602180266")) {
            iSurgeon.surgeon$dispatch("-1602180266", new Object[]{this});
            return;
        }
        super.onPause();
        try {
            N2(false);
        } catch (Exception e) {
            l.d("", e, new Object[0]);
            j.a("SkyBaseTrackFragment_onPause_error", e);
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-775161487")) {
            iSurgeon.surgeon$dispatch("-775161487", new Object[]{this});
            return;
        }
        super.onResume();
        try {
            N2(true);
        } catch (Exception e) {
            l.d("", e, new Object[0]);
            j.a("SkyBaseTrackFragment_onResume_error", e);
        }
        i.k(getPage(), (LinkedHashMap) null, (HashMap) null);
    }

    public void onVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1210826715")) {
            iSurgeon.surgeon$dispatch("1210826715", new Object[]{this, aVar});
        } else if (needTrack()) {
            c0.k(this, getKvMap());
        }
    }

    public final void onVisibleChanged(@Nullable le.a aVar, @NonNull VisibilityLifecycle.VisibleState visibleState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1670180590")) {
            iSurgeon.surgeon$dispatch("1670180590", new Object[]{this, aVar, visibleState});
        }
    }

    public final void setPage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-98521818")) {
            iSurgeon.surgeon$dispatch("-98521818", new Object[]{this, str});
        }
    }

    @Override // com.aliexpress.sky.user.ui.a
    public final void setSelectedCountryCode(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720945951")) {
            iSurgeon.surgeon$dispatch("-720945951", new Object[]{this, str});
        } else if (getHostActivity() instanceof com.aliexpress.sky.user.ui.a) {
            ((com.aliexpress.sky.user.ui.a) getHostActivity()).setSelectedCountryCode(str);
        }
    }

    public final void setUserVisibleHint(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1570980061")) {
            iSurgeon.surgeon$dispatch("-1570980061", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super.setUserVisibleHint(z);
        if (z) {
            try {
                if (this.g) {
                    return;
                }
                this.g = true;
                getVisibilityLifecycle().b(this);
            } catch (Exception e) {
                l.d("", e, new Object[0]);
                j.a("SkyBaseTrackFragment_setUserVisibleHint_error", e);
            }
        }
    }

    public final /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
