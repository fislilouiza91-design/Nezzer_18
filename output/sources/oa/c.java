package oa;

import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c extends eb0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f64113d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f64114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AeSearchBarActionPointDTO f64115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f64116c = true;

    public static c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1040443469") ? (c) iSurgeon.surgeon$dispatch("1040443469", new Object[0]) : f64113d;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1936337734") ? ((Boolean) iSurgeon.surgeon$dispatch("-1936337734", new Object[]{this})).booleanValue() : this.f64116c;
    }

    public final AeSearchBarActionPointDTO c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-715820776") ? (AeSearchBarActionPointDTO) iSurgeon.surgeon$dispatch("-715820776", new Object[]{this}) : this.f64115b;
    }

    public final e d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "359721627") ? (e) iSurgeon.surgeon$dispatch("359721627", new Object[]{this}) : this.f64114a;
    }

    public final void e(AeSearchBarActionPointDTO aeSearchBarActionPointDTO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943183562")) {
            iSurgeon.surgeon$dispatch("1943183562", new Object[]{this, aeSearchBarActionPointDTO});
        } else {
            aeSearchBarActionPointDTO.fromMemoryCache = true;
            this.f64115b = aeSearchBarActionPointDTO;
        }
    }

    public final void f(AeSearchBarActionPointDTO aeSearchBarActionPointDTO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047784998")) {
            iSurgeon.surgeon$dispatch("2047784998", new Object[]{this, aeSearchBarActionPointDTO});
        }
    }

    public final void g(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240177209")) {
            iSurgeon.surgeon$dispatch("1240177209", new Object[]{this, eVar});
        } else {
            this.f64114a = eVar;
        }
    }
}
