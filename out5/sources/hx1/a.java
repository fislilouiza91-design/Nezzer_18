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
    public Mtop a;
    public MtopRequest b;
    public MtopResponse c;
    public MtopNetworkProp d;
    public b e;
    public ApiID f;

    @NonNull
    public f g;
    public String h;
    public HashMap i;
    public ResponseSource j;
    public cy1.a k;
    public String l;
    public HashMap m;
    public MtopBuilder n;
    public int o;

    public final String a() {
        if (this.k == null) {
            return "";
        }
        return ", headerFields=" + this.k.c;
    }
}
