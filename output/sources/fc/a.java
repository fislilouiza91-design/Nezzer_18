package fc;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.taobao.phenix.builder.HttpLoaderBuilder;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f52763a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f52764b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f52765c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f52766d;

    public a() {
        HashSet hashSet = new HashSet();
        this.f52766d = hashSet;
        hashSet.add("gw.api.alibaba.com");
        hashSet.add("api.aliexpress.com");
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1106546327")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1106546327", new Object[]{this})).intValue();
        }
        return 2000;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148137876")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1148137876", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-737715961") ? ((Integer) iSurgeon.surgeon$dispatch("-737715961", new Object[]{this})).intValue() : JosStatusCodes.RTN_CODE_COMMON_ERROR;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "637257287") ? ((Integer) iSurgeon.surgeon$dispatch("637257287", new Object[]{this})).intValue() : HttpLoaderBuilder.DEFAULT_CONNECT_TIMEOUT;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "880468669") ? ((Boolean) iSurgeon.surgeon$dispatch("880468669", new Object[]{this})).booleanValue() : this.f52764b;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1776273263") ? ((Boolean) iSurgeon.surgeon$dispatch("1776273263", new Object[]{this})).booleanValue() : this.f52763a;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1597520239")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1597520239", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final Set<String> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2022472002") ? (Set) iSurgeon.surgeon$dispatch("2022472002", new Object[]{this}) : this.f52766d;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "244214827") ? ((Boolean) iSurgeon.surgeon$dispatch("244214827", new Object[]{this})).booleanValue() : this.f52765c;
    }

    public final void j(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "584617799")) {
            iSurgeon.surgeon$dispatch("584617799", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f52764b = z12;
        }
    }

    public final void k(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426883197")) {
        } else {
            this.f52763a = z12;
        }
    }
}
