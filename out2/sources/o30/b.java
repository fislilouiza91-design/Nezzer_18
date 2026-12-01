package o30;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.utils.Monitor;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Monitor.TargetClass
public final class b implements o30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public volatile String a;
    public volatile String b;

    @Monitor.TargetField(name = "page")
    public volatile String c;

    @Monitor.TargetField(name = "native_url")
    public volatile String d;

    @Monitor.TargetField(name = "page_fragment")
    public volatile String e;
    public volatile ConcurrentHashMap f;
    public volatile boolean g;
    public volatile boolean h;
    public volatile boolean i;

    public static class a {
        public static final b a;

        static {
            b bVar = new b();
            bVar.f = new ConcurrentHashMap();
            bVar.g = false;
            bVar.h = true;
            bVar.i = false;
            a = bVar;
        }
    }

    public static o30.a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "493789996")) {
            return (o30.a) iSurgeon.surgeon$dispatch("493789996", new Object[0]);
        }
        return !PopLayer.m().x() ? c.c() : a.a;
    }

    @Override // o30.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1170720993")) {
            iSurgeon.surgeon$dispatch("1170720993", new Object[]{this, Boolean.TRUE});
        } else {
            this.i = true;
        }
    }

    @Override // o30.a
    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1937315275") ? ((Boolean) iSurgeon.surgeon$dispatch("-1937315275", new Object[]{this})).booleanValue() : this.i;
    }

    @Override // o30.a
    public final void clearKeyCodeMap(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "120856692")) {
            iSurgeon.surgeon$dispatch("120856692", new Object[]{this, str});
        } else {
            this.f.remove(str);
        }
    }

    @Override // o30.a
    public final String getCurActivityInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "515309988") ? (String) iSurgeon.surgeon$dispatch("515309988", new Object[]{this}) : this.d;
    }

    @Override // o30.a
    public final String getCurActivityKeyCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1980368212") ? (String) iSurgeon.surgeon$dispatch("-1980368212", new Object[]{this}) : this.a;
    }

    @Override // o30.a
    public final String getCurFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-60423358") ? (String) iSurgeon.surgeon$dispatch("-60423358", new Object[]{this}) : this.e;
    }

    @Override // o30.a
    public final String getCurKeyCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1007076549") ? (String) iSurgeon.surgeon$dispatch("-1007076549", new Object[]{this}) : this.b;
    }

    @Override // o30.a
    public final String getCurUri() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1003891131") ? (String) iSurgeon.surgeon$dispatch("1003891131", new Object[]{this}) : this.c;
    }

    @Override // o30.a
    public final String getPreFragmentName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-316705829") ? (String) iSurgeon.surgeon$dispatch("-316705829", new Object[]{this, str}) : (String) this.f.get(str);
    }

    @Override // o30.a
    public final boolean isCurActivityMainProcess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1006397194") ? ((Boolean) iSurgeon.surgeon$dispatch("-1006397194", new Object[]{this})).booleanValue() : this.h;
    }

    @Override // o30.a
    public final boolean isPreActivityFinishing() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1368851456") ? ((Boolean) iSurgeon.surgeon$dispatch("-1368851456", new Object[]{this})).booleanValue() : this.g;
    }

    @Override // o30.a
    public final void updateCurPageInfo(String str, String str2, String str3, String str4, String str5, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-797447505")) {
            iSurgeon.surgeon$dispatch("-797447505", new Object[]{this, str, str2, str3, str4, str5, Boolean.valueOf(z)});
            return;
        }
        this.a = str;
        this.e = str2;
        this.b = str3;
        this.c = str4;
        this.d = str5;
        this.g = z;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f.put(str, str2);
    }

    @Override // o30.a
    public final void updateIsCurActivityMainProcess(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "934717451")) {
            iSurgeon.surgeon$dispatch("934717451", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.h = z;
        }
    }

    @Override // o30.a
    public final void updateIsPreActivityFinishing(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1031441537")) {
            iSurgeon.surgeon$dispatch("1031441537", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.g = z;
        }
    }
}
