package v6;

import anet.channel.statist.RequestStatistic;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements e3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f16627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f16628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f16629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RequestStatistic f16630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f16631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f16632f;

    public l(m mVar, String str, String str2, k kVar, RequestStatistic requestStatistic, int i10) {
        this.f16632f = mVar;
        this.f16627a = str;
        this.f16628b = str2;
        this.f16629c = kVar;
        this.f16630d = requestStatistic;
        this.f16631e = i10;
    }

    @Override // e3.c
    public final void onEvent(anet.channel.k kVar, int i10, e3.b bVar) {
        if (i10 == 2) {
            fh.b.c("TnetHttpDetectMgr", "detect session disconnected, sessionKey:" + this.f16627a);
            this.f16632f.f16635a.remove(this.f16627a);
            return;
        }
        if (i10 != 256) {
            if (i10 != 512) {
                return;
            }
            fh.b.c("TnetHttpDetectMgr", "detect session connected, sessionKey:" + this.f16627a);
            this.f16632f.f16635a.put(this.f16627a, kVar);
            this.f16632f.b(kVar, this.f16628b, this.f16629c, this.f16630d, this.f16631e);
            return;
        }
        fh.b.c("TnetHttpDetectMgr", "detect session connect fail, sessionKey:" + this.f16627a);
        this.f16632f.f16635a.remove(this.f16627a);
        int i11 = bVar == null ? 0 : bVar.f13022a;
        String str = bVar == null ? CodeInputView.EMPTY_TEXT : bVar.f13023b;
        this.f16630d.ret = -1;
        this.f16630d.statusCode = i11;
        this.f16630d.msg = str;
        m.a(this.f16632f, this.f16629c, this.f16630d, this.f16631e);
    }
}
