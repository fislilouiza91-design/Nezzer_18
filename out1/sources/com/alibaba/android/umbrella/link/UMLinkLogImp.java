package com.alibaba.android.umbrella.link;

import android.os.Handler;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.android.umbrella.link.export.UMTagKey;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public final class UMLinkLogImp implements UMLinkLogInterface {
    private static final String TAG = "umbrella";

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void commitFailure(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6, String str7) {
        if (k.b().f9270a.c(str4, str)) {
            return;
        }
        h hVarB = k.b();
        hVarB.getClass();
        g gVar = new g(hVarB, str4, str5, str, str6, str3, str2, map, str7);
        Handler handler = hVarB.f9271b.f9274a;
        if (handler == null) {
            gVar.run();
        } else {
            handler.post(gVar);
        }
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void commitSuccess(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        if (k.b().f9270a.c(str4, str)) {
            return;
        }
        h hVarB = k.b();
        hVarB.getClass();
        f fVar = new f(hVarB, str4, str5, str, str3, str2, map);
        Handler handler = hVarB.f9271b.f9274a;
        if (handler == null) {
            fVar.run();
        } else {
            handler.post(fVar);
        }
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public l createLinkId(String str) {
        return new l(ci.c.a(str));
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logBegin(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, @Nullable Map<UMDimKey, Object> map, @Nullable bi.a aVar) {
        if (k.b().f9270a.c(str, str3)) {
            return;
        }
        k.b().b(str, str2, str3, lVar, 1, null, null, map, d.a(aVar));
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logEnd(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, @NonNull String str4, @NonNull String str5, @Nullable Map<UMDimKey, Object> map, @Nullable bi.a aVar) {
        if (k.b().f9270a.c(str, str3)) {
            return;
        }
        k.b().b(str, str2, str3, lVar, 2, str4, str5, map, d.a(aVar));
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logError(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, @NonNull String str4, @NonNull String str5, @Nullable Map<UMDimKey, Object> map, @Nullable bi.a aVar) {
        k.c(str, str2, str3, lVar, str4, str5, map, aVar);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logErrorRawDim(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, @NonNull String str4, @NonNull String str5, @Nullable Map<String, Object> map, @Nullable bi.a aVar) {
        UMDimKey uMDimKeyFindDimKey;
        if (map == null || map.isEmpty()) {
            k.c(str, str2, str3, lVar, str4, str5, null, aVar);
            return;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry != null) {
                String key = entry.getKey();
                if (!m.a(key) && (uMDimKeyFindDimKey = UMDimKey.findDimKey(key)) != null) {
                    map2.put(uMDimKeyFindDimKey, entry.getValue());
                }
            }
        }
        k.c(str, str2, str3, lVar, str4, str5, map2, aVar);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logInfo(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable l lVar, @Nullable Map<UMDimKey, Object> map, @Nullable bi.a aVar) {
        if (k.b().f9270a.c(str, str3)) {
            return;
        }
        k.b().b(str, str2, str3, lVar, 0, null, null, map, d.a(aVar));
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logMtopReq(@NonNull String str, @NonNull String str2, @Nullable l lVar, @NonNull String str3, @NonNull String str4, @NonNull String str5, @Nullable Map<UMTagKey, String> map, @Nullable bi.a aVar) {
        if (k.b().f9270a.c(str, "Mtop")) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put(UMDimKey.DIM_1, str3);
        map2.put(UMDimKey.DIM_2, str4);
        k.a(map2, map);
        h hVarB = k.b();
        d dVarA = d.a(aVar);
        dVarA.b(str5, "requestParams");
        hVarB.b(str, str2, "Mtop", lVar, 1, null, null, map2, dVarA);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024  */
    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logMtopResponse(@NonNull String str, @NonNull String str2, @Nullable l lVar, @NonNull Object obj, @NonNull String str3, @Nullable Map<UMTagKey, String> map, @Nullable bi.a aVar) {
        String strA;
        String str4;
        String retMsg;
        if (obj instanceof MtopResponse) {
            MtopResponse mtopResponse = (MtopResponse) obj;
            if (k.b().f9270a.c(str, "Mtop") || mtopResponse == null) {
                return;
            }
            Map headerFields = mtopResponse.getHeaderFields();
            if (headerFields == null) {
                strA = CodeInputView.EMPTY_TEXT;
            } else {
                strA = ci.d.a("mtop-buytraceid", headerFields);
                if (!m.b(strA)) {
                    strA = ci.d.a("x-eagleeye-id", headerFields);
                    if (!m.b(strA)) {
                        strA = ci.d.a("eagleeye-traceid", headerFields);
                        if (!m.b(strA)) {
                            strA = ci.d.a("EagleEye-TraceId", headerFields);
                            if (!m.b(strA)) {
                                strA = CodeInputView.EMPTY_TEXT;
                            }
                        }
                    }
                }
            }
            HashMap map2 = new HashMap();
            map2.put(UMDimKey.DIM_1, mtopResponse.getApi());
            map2.put(UMDimKey.DIM_2, mtopResponse.getV());
            UMDimKey uMDimKey = UMDimKey.DIM_3;
            if (m.a(strA)) {
                strA = CodeInputView.EMPTY_TEXT;
            }
            map2.put(uMDimKey, strA);
            map2.put(UMDimKey.DIM_4, mtopResponse.getRetCode());
            map2.put(UMDimKey.DIM_5, Integer.valueOf(mtopResponse.getResponseCode()));
            k.a(map2, map);
            if (mtopResponse.isApiSuccess()) {
                str4 = CodeInputView.EMPTY_TEXT;
                retMsg = str4;
            } else {
                String retCode = mtopResponse.getRetCode();
                retMsg = mtopResponse.getRetMsg();
                str4 = retCode;
            }
            h hVarB = k.b();
            d dVarA = d.a(aVar);
            dVarA.b(mtopResponse.getDataJsonObject().toString(), "responseString");
            dVarA.b(mtopResponse.getHeaderFields(), "responseHeaders");
            dVarA.b(str3, "requestParams");
            hVarB.b(str, str2, "Mtop", lVar, 2, str4, retMsg, map2, dVarA);
        }
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logPageLifecycle(@NonNull String str, @NonNull String str2, @Nullable l lVar, int i10, int i11, @NonNull String str3, @NonNull String str4, @Nullable Map<UMTagKey, String> map, @Nullable bi.a aVar) {
        k.d(str, str2, lVar, String.valueOf(i10), String.valueOf(i11), str3, str4, map, aVar);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logPageLifecycle2(@NonNull String str, @NonNull String str2, @Nullable l lVar, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6, @Nullable Map<UMTagKey, String> map, @Nullable bi.a aVar) {
        k.d(str, str2, lVar, str3, str4, str5, str6, map, aVar);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logSimpleInfo(@NonNull String str, @NonNull String str2, @NonNull String str3, @Nullable String str4) {
        if (k.b().f9270a.c(str, str3)) {
            return;
        }
        h hVarB = k.b();
        HashMap map = new HashMap();
        d dVar = new d();
        if (!m.a(str4)) {
            map.put("msg", str4);
        }
        dVar.b(map, "userData");
        hVarB.b(str, str2, str3, null, 0, null, null, null, dVar);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logUIAction(@NonNull String str, @NonNull String str2, @Nullable l lVar, int i10, @NonNull String str3, @NonNull String str4, @Nullable String str5, @Nullable Map<UMTagKey, String> map, @Nullable bi.a aVar) {
        k.e(str, str2, lVar, String.valueOf(i10), CodeInputView.EMPTY_TEXT, str3, str4, str5, map, aVar);
    }

    @Override // com.alibaba.android.umbrella.link.UMLinkLogInterface
    public void logUIAction2(@NonNull String str, @NonNull String str2, @Nullable l lVar, int i10, @NonNull String str3, @NonNull String str4, @NonNull String str5, @Nullable String str6, @Nullable Map<UMTagKey, String> map, @Nullable bi.a aVar) {
        k.e(str, str2, lVar, String.valueOf(i10), str3, str4, str5, str6, map, aVar);
    }
}
