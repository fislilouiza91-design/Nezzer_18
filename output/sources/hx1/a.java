package hx1;

import androidx.annotation.NonNull;
import java.util.HashMap;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.common.b;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ResponseSource;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mtop f55447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MtopRequest f55448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MtopResponse f55449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MtopNetworkProp f55450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f55451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ApiID f55452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public f f55453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f55454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap f55455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ResponseSource f55456j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public cy1.a f55457k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f55458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap f55459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public MtopBuilder f55460n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f55461o;

    public final String a() {
        if (this.f55457k == null) {
            return "";
        }
        return ", headerFields=" + this.f55457k.f50534c;
    }
}
