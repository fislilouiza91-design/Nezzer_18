package k4;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import rh.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f14351a;

    public final void a(@NonNull String str, @NonNull sh.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1374234614")) {
            iSurgeon.surgeon$dispatch("-1374234614", new Object[]{this, str, aVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1391268964")) {
            iSurgeon2.surgeon$dispatch("-1391268964", new Object[]{this, str, aVar});
            return;
        }
        if (this.f14351a == null) {
            this.f14351a = new HashMap();
        }
        this.f14351a.put(str, aVar);
    }

    public final h.c b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "71636524")) {
            return (h.c) iSurgeon.surgeon$dispatch("71636524", new Object[]{this, str});
        }
        if (this.f14351a == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return (h.c) this.f14351a.get(str);
    }

    public final void c(int i10, int i11, JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735495918")) {
            iSurgeon.surgeon$dispatch("1735495918", new Object[]{this, str, Integer.valueOf(i10), Integer.valueOf(i11), jSONObject});
            return;
        }
        h.c cVarB = b(str);
        if (cVarB != null) {
            cVarB.n(i10, i11);
        }
    }

    public final void d(int i10, int i11, JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1102626887")) {
            iSurgeon.surgeon$dispatch("1102626887", new Object[]{this, str, Integer.valueOf(i10), Integer.valueOf(i11), jSONObject});
            return;
        }
        h.c cVarB = b(str);
        if (cVarB != null) {
            cVarB.e();
        }
    }

    public final void e(int i10, int i11, JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-784088857")) {
            iSurgeon.surgeon$dispatch("-784088857", new Object[]{this, str, Integer.valueOf(i10), Integer.valueOf(i11), jSONObject});
            return;
        }
        h.c cVarB = b(str);
        if (cVarB != null) {
            cVarB.i(i10, i11);
        }
    }

    public final void f(@NonNull String str, @NonNull sh.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "516062655")) {
            iSurgeon.surgeon$dispatch("516062655", new Object[]{this, str, aVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-709597821")) {
            iSurgeon2.surgeon$dispatch("-709597821", new Object[]{this, str});
        } else {
            if (this.f14351a == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f14351a.remove(str);
        }
    }
}
