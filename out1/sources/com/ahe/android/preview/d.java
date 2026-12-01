package com.ahe.android.preview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.URLDecoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-138042679")) {
            iSurgeon.surgeon$dispatch("-138042679", new Object[]{context, str});
            return;
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String strDecode = !TextUtils.isEmpty(str) ? URLDecoder.decode(str, "UTF-8") : CodeInputView.EMPTY_TEXT;
            if (!TextUtils.isEmpty(strDecode) && strDecode.contains("AEHybridXTemplateDebug=")) {
                try {
                    Class<?> cls = Class.forName("com.taobao.android.dinamicx.dinamicx_debug_plugin.AHEDebugController");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("AHEUrl", (Object) str);
                    cls.getDeclaredMethod("show", Context.class, JSONObject.class).invoke(null, context, jSONObject);
                    return;
                } catch (ClassNotFoundException e10) {
                    e10.printStackTrace();
                    return;
                }
            }
            if (TextUtils.isEmpty(strDecode) || !strDecode.contains("templateMock=")) {
                return;
            }
            Uri uri = Uri.parse(strDecode);
            String queryParameter = uri.getQueryParameter("previewParam");
            String strSubstring = queryParameter.substring(queryParameter.indexOf("=") + 1);
            Intent intent = new Intent(context, (Class<?>) AHETemplatePreviewActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            for (String str2 : uri.getQueryParameterNames()) {
                intent.putExtra(str2, uri.getQueryParameter(str2));
            }
            intent.putExtra(AHETemplatePreviewActivity.PREVIEW_INFO, strSubstring);
            context.startActivity(intent);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
