package com.aliexpress.w.library.page.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.f;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/w/library/page/base/BaseFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Lcom/aliexpress/w/library/page/base/d;", "Lke/f;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class BaseFragment extends AEBasicFragment implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    public abstract void E2(@NotNull View view);

    public abstract int F2();

    @NotNull
    public final Map<String, Object> G2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-216204184") ? (Map) iSurgeon.surgeon$dispatch("-216204184", new Object[]{this}) : this.a;
    }

    public abstract void H2();

    @Override // com.aliexpress.w.library.page.base.d
    public final f b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-523093991") ? (BaseFragment) iSurgeon.surgeon$dispatch("-523093991", new Object[]{this}) : this;
    }

    @Override // com.aliexpress.w.library.page.base.d
    @NotNull
    public final Map<String, Object> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1821129684") ? (Map) iSurgeon.surgeon$dispatch("-1821129684", new Object[]{this}) : this.a;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1566604877")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1566604877", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2081681951")) {
            return (View) iSurgeon.surgeon$dispatch("-2081681951", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(F2(), viewGroup, false);
        i.e(viewInflate, AKPopConfig.ATTACH_MODE_VIEW);
        E2(viewInflate);
        H2();
        return viewInflate;
    }
}
