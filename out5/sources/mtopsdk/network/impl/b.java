package mtopsdk.network.impl;

import android.content.Context;
import com.taobao.orange.OConstant;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import mtopsdk.common.util.TBSdkLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends by1.b {
    public z3.a h;
    public anetwork.channel.aidl.adapter.b i;

    public class a implements Runnable {
        public final /* synthetic */ by1.e a;
        public final /* synthetic */ cy1.c b;

        public a(by1.e eVar, cy1.c cVar) {
            this.a = eVar;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.a.a(this.b);
            } catch (Exception e) {
                TBSdkLog.e("mtopsdk.ANetworkCallImpl", b.this.d, "[enqueue]call NetworkCallback.onResponse error.", e);
            }
        }
    }

    @Override // by1.d
    public final boolean a(int i) {
        return i == -200;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:44:0x0111  */
    /* JADX WARN: Code duplicated, block: B:45:0x0116  */
    /* JADX WARN: Code duplicated, block: B:48:0x0123  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00d6, please report this as an issue */
    @Override // by1.c
    public final void b(by1.e eVar) {
        sx1.b bVar;
        String str;
        int iHashCode;
        cy1.a aVar = this.a;
        sx1.b bVar2 = null;
        if (by1.b.f && by1.b.e) {
            String str2 = aVar.r;
            String str3 = this.d;
            if (str2 == null) {
                TBSdkLog.d("mtopsdk.AbstractCallImpl", str3, "[getMockResponse] apiName is null!");
            } else {
                Context context = this.b;
                if (context == null) {
                    TBSdkLog.d("mtopsdk.AbstractCallImpl", str3, "[getMockResponse] mContext is null!");
                } else {
                    try {
                        byte[] bArrG = mtopsdk.common.util.c.g(context.getFilesDir().getCanonicalPath() + "/mock/deMock/" + str2 + ".json");
                        if (bArrG != null) {
                            try {
                                JSONObject jSONObject = new JSONObject(new String(bArrG));
                                bVar = new sx1.b();
                                try {
                                    bVar.a = str2;
                                    String strOptString = jSONObject.optString("mock_body");
                                    if (strOptString != null) {
                                        bVar.d = strOptString.getBytes(OConstant.UTF_8);
                                    }
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("response_header");
                                    if (jSONObjectOptJSONObject != null) {
                                        bVar.c = new HashMap();
                                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            String string = jSONObjectOptJSONObject.getString(next);
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.add(string);
                                            bVar.c.put(next, arrayList);
                                        }
                                    }
                                    String strOptString2 = jSONObject.optString("response_status");
                                    if (strOptString2 != null) {
                                        bVar.b = Integer.parseInt(strOptString2);
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    TBSdkLog.e("mtopsdk.AbstractCallImpl", str3, "[getMockData] get MockData error.api=".concat(str2), e);
                                }
                            } catch (Exception e2) {
                                e = e2;
                                bVar = null;
                            }
                        }
                    } catch (IOException e3) {
                        TBSdkLog.e("mtopsdk.AbstractCallImpl", str3, android.taobao.windvane.extra.uc.i.b("[getMockResponse] parse ExternalFilesDir/mock/deMock/", str2, ".json filePath error."), e3);
                    }
                    if (bVar != null) {
                        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.g("mtopsdk.ANetworkCallImpl", this.d, "[enqueue]get MockResponse succeed.mockResponse=" + bVar);
                        }
                        int i = bVar.b;
                        HashMap map = bVar.c;
                        by1.a aVar2 = new by1.a(map, bVar.d);
                        cy1.c.a aVar3 = new cy1.c.a();
                        aVar3.a = aVar;
                        aVar3.b = i;
                        aVar3.c = i;
                        aVar3.d = null;
                        aVar3.e = map;
                        aVar3.f = aVar2;
                        aVar3.g = null;
                        cy1.c cVarA = aVar3.a();
                        str = this.d;
                        if (str != null) {
                            iHashCode = str.hashCode();
                        } else {
                            iHashCode = hashCode();
                        }
                        mtopsdk.mtop.util.e.i(iHashCode, new a(eVar, cVarA));
                        return;
                    }
                    bVar2 = bVar;
                }
            }
            bVar = null;
            if (bVar != null) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.g("mtopsdk.ANetworkCallImpl", this.d, "[enqueue]get MockResponse succeed.mockResponse=" + bVar);
                }
                int i2 = bVar.b;
                HashMap map2 = bVar.c;
                by1.a aVar4 = new by1.a(map2, bVar.d);
                cy1.c.a aVar5 = new cy1.c.a();
                aVar5.a = aVar;
                aVar5.b = i2;
                aVar5.c = i2;
                aVar5.d = null;
                aVar5.e = map2;
                aVar5.f = aVar4;
                aVar5.g = null;
                cy1.c cVarA2 = aVar5.a();
                str = this.d;
                if (str != null) {
                    iHashCode = str.hashCode();
                } else {
                    iHashCode = hashCode();
                }
                mtopsdk.mtop.util.e.i(iHashCode, new a(eVar, cVarA2));
                return;
            }
            bVar2 = bVar;
        }
        if (bVar2 == null) {
            this.c = this.i.a(dy1.a.b(aVar), aVar.q, new d(this, eVar, aVar.e));
        }
    }
}
