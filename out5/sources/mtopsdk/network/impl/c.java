package mtopsdk.network.impl;

import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends by1.b {
    public z3.a h;
    public anetwork.channel.aidl.adapter.b i;

    @Override // by1.d
    public final boolean a(int i) {
        return i == -200;
    }

    @Override // by1.c
    public final void b(by1.e eVar) {
        TBSdkLog.d("mtopsdk.ANetworkStreamCallImpl", this.d, "[enqueue]send data");
        cy1.a aVar = this.a;
        this.c = this.i.a(dy1.a.b(aVar), aVar.q, new g(this, eVar, aVar.e, aVar.i));
    }
}
