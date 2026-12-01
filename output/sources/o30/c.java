package o30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.utils.Monitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Monitor.TargetClass
public final class c implements o30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f63709a = new c();
    }

    public static c c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2140595770") ? (c) iSurgeon.surgeon$dispatch("2140595770", new Object[0]) : a.f63709a;
    }

    @Override // o30.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387200853")) {
            iSurgeon.surgeon$dispatch("387200853", new Object[]{this, Boolean.TRUE});
        }
    }

    @Override // o30.a
    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550536023")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1550536023", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // o30.a
    public final void clearKeyCodeMap(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1419619712")) {
            iSurgeon.surgeon$dispatch("1419619712", new Object[]{this, str});
        } else {
            y20.a.X().j(str);
        }
    }

    @Override // o30.a
    public final String getCurActivityInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1208910928") ? (String) iSurgeon.surgeon$dispatch("-1208910928", new Object[]{this}) : y20.a.X().v();
    }

    @Override // o30.a
    public final String getCurActivityKeyCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-436816608") ? (String) iSurgeon.surgeon$dispatch("-436816608", new Object[]{this}) : y20.a.X().w();
    }

    @Override // o30.a
    public final String getCurFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1784644274") ? (String) iSurgeon.surgeon$dispatch("-1784644274", new Object[]{this}) : y20.a.X().x();
    }

    @Override // o30.a
    public final String getCurKeyCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1790596689") ? (String) iSurgeon.surgeon$dispatch("-1790596689", new Object[]{this}) : y20.a.X().y();
    }

    @Override // o30.a
    public final String getCurUri() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1390670383") ? (String) iSurgeon.surgeon$dispatch("1390670383", new Object[]{this}) : y20.a.X().z();
    }

    @Override // o30.a
    public final String getPreFragmentName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1114374887") ? (String) iSurgeon.surgeon$dispatch("1114374887", new Object[]{this, str}) : y20.a.X().S(str);
    }

    @Override // o30.a
    public final boolean isCurActivityMainProcess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-384766358") ? ((Boolean) iSurgeon.surgeon$dispatch("-384766358", new Object[]{this})).booleanValue() : y20.a.X().b0();
    }

    @Override // o30.a
    public final boolean isPreActivityFinishing() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2047533452") ? ((Boolean) iSurgeon.surgeon$dispatch("-2047533452", new Object[]{this})).booleanValue() : y20.a.X().l0();
    }

    @Override // o30.a
    public final void updateCurPageInfo(String str, String str2, String str3, String str4, String str5, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-595435997")) {
            iSurgeon.surgeon$dispatch("-595435997", new Object[]{this, str, str2, str3, str4, str5, Boolean.valueOf(z12)});
        } else {
            y20.a.X().F0(str, str2, str3, str4, str5, z12);
        }
    }

    @Override // o30.a
    public final void updateIsCurActivityMainProcess(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1879570409")) {
            iSurgeon.surgeon$dispatch("-1879570409", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            y20.a.X().G0(z12);
        }
    }

    @Override // o30.a
    public final void updateIsPreActivityFinishing(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "174882701")) {
            iSurgeon.surgeon$dispatch("174882701", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            y20.a.X().H0(z12);
        }
    }
}
