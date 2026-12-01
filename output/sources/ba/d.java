package ba;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.android.search.core.net.bean.error.NetError;
import com.alibaba.aliexpress.android.search.core.net.bean.error.ResultError;
import com.alibaba.aliexpress.android.search.core.net.datasource.net.ResultException;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public byte[] f5714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public JSONObject f5715b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f5717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f5720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f5721h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5716c = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public NetError f5722i = null;

    @NonNull
    public static JSONObject c(@NonNull d dVar) throws ResultException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1347567763")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1347567763", new Object[]{dVar});
        }
        dVar.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if ((InstrumentAPI.support(iSurgeon2, "46082655") ? (JSONObject) iSurgeon2.surgeon$dispatch("46082655", new Object[]{dVar}) : dVar.f5715b) != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon3, "46082655") ? (JSONObject) iSurgeon3.surgeon$dispatch("46082655", new Object[]{dVar}) : dVar.f5715b;
        }
        if (dVar.h()) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            throw new ResultException(new ResultError(InstrumentAPI.support(iSurgeon4, "396933999") ? (NetError) iSurgeon4.surgeon$dispatch("396933999", new Object[]{dVar}) : dVar.f5722i));
        }
        byte[] bArrB = dVar.b();
        if (bArrB == null || bArrB.length == 0) {
            throw new ResultException(new ResultError(5));
        }
        try {
            String str = new String(bArrB, "UTF-8");
            if (TextUtils.isEmpty(str)) {
                ResultError resultError = new ResultError(5);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("state", (Object) "resultStr is isEmpty");
                resultError.setExtraError(jSONObject);
                throw new ResultException(resultError);
            }
            try {
                return JSON.parseObject(str);
            } catch (JSONException e12) {
                e12.printStackTrace();
                ResultError resultError2 = new ResultError(7, e12);
                JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("state", "parseJSON Exception");
                jSONObjectA.put("Exception", (Object) e12.getMessage());
                resultError2.setExtraError(jSONObjectA);
                throw new ResultException(resultError2);
            }
        } catch (UnsupportedEncodingException e13) {
            e13.printStackTrace();
            ResultError resultError3 = new ResultError(6, e13);
            JSONObject jSONObjectA2 = com.aliexpress.android.aeaicart.ui.a.a("state", "encode exception");
            jSONObjectA2.put("Exception", (Object) e13.getMessage());
            resultError3.setExtraError(jSONObjectA2);
            throw new ResultException(resultError3);
        }
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1188317584") ? (String) iSurgeon.surgeon$dispatch("1188317584", new Object[]{this}) : this.f5717d;
    }

    @Nullable
    public final byte[] b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1143431361") ? (byte[]) iSurgeon.surgeon$dispatch("1143431361", new Object[]{this}) : this.f5714a;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2026347544") ? ((Long) iSurgeon.surgeon$dispatch("-2026347544", new Object[]{this})).longValue() : this.f5718e;
    }

    public final Long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-662180216") ? (Long) iSurgeon.surgeon$dispatch("-662180216", new Object[]{this}) : this.f5721h;
    }

    public final Long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "453470927") ? (Long) iSurgeon.surgeon$dispatch("453470927", new Object[]{this}) : this.f5720g;
    }

    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1093960548") ? (String) iSurgeon.surgeon$dispatch("-1093960548", new Object[]{this}) : this.f5719f;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2079733589") ? ((Boolean) iSurgeon.surgeon$dispatch("-2079733589", new Object[]{this})).booleanValue() : true ^ this.f5716c;
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "512901862")) {
            iSurgeon.surgeon$dispatch("512901862", new Object[]{this, str});
        } else {
            this.f5717d = str;
        }
    }

    public final void j(@Nullable byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657876009")) {
            iSurgeon.surgeon$dispatch("-1657876009", new Object[]{this, bArr});
        } else {
            this.f5714a = bArr;
        }
    }

    public final void k(@NonNull NetError netError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432755741")) {
            iSurgeon.surgeon$dispatch("432755741", new Object[]{this, netError});
        } else {
            this.f5716c = false;
            this.f5722i = netError;
        }
    }

    public final void l(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1364141155")) {
            iSurgeon.surgeon$dispatch("-1364141155", new Object[]{this, jSONObject});
        } else {
            this.f5715b = jSONObject;
        }
    }

    public final void m(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1767167292")) {
            iSurgeon.surgeon$dispatch("-1767167292", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f5718e = j12;
        }
    }

    public final void n(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657563744")) {
            iSurgeon.surgeon$dispatch("-1657563744", new Object[]{this, l12});
        } else {
            this.f5721h = l12;
        }
    }

    public final void o(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947104455")) {
            iSurgeon.surgeon$dispatch("-947104455", new Object[]{this, l12});
        } else {
            this.f5720g = l12;
        }
    }

    public final void p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1169292198")) {
            iSurgeon.surgeon$dispatch("-1169292198", new Object[]{this, str});
        } else {
            this.f5719f = str;
        }
    }
}
