package com.lazada.msg.ui.component.translationpanel;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.lazada.msg.ui.util.m0;
import com.ta.audid.store.Module;
import com.taobao.accs.common.Constants;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public volatile int b;
    public final Context d;
    public String e;
    public final AtomicInteger a = new AtomicInteger();
    public final Handler c = new Handler(Looper.getMainLooper());
    public final Pattern f = Pattern.compile("\\[.*?\\]", 2);

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ b b;

        public a(String str, b bVar) {
            this.a = str;
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1212648730")) {
                iSurgeon.surgeon$dispatch("-1212648730", new Object[]{this});
            } else {
                c cVar = c.this;
                c.a(cVar.a.incrementAndGet(), this.b, cVar, this.a);
            }
        }
    }

    public interface b {
        void onEndLoadingView(String str);

        void onStartLoadingView();

        void onTranslateError(boolean z);

        void onTranslation(String str, String str2);
    }

    public c(Context context) {
        this.d = context;
    }

    public static void a(int i, b bVar, c cVar, String str) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391431055")) {
            iSurgeon.surgeon$dispatch("-1391431055", new Object[]{cVar, Integer.valueOf(i), str, bVar});
            return;
        }
        if (km1.a.b().g()) {
            bVar.onTranslateError(false);
            bVar.onStartLoadingView();
            HashMap map = new HashMap();
            String str2 = (String) androidx.appcompat.graphics.drawable.a.b("translation_generaltranslate_api_key");
            if (TextUtils.isEmpty(str2)) {
                str2 = "mtop.alibaba.translation.generaltranslate";
            }
            map.put("apiName", str2);
            map.put("apiVersion", "1.0");
            Boolean bool = Boolean.TRUE;
            map.put("needEcode", bool);
            map.put("needSession", bool);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sourceText", com.lazada.msg.ui.util.j.b(str, cVar.f));
            jSONObject.put("fieldType", "message");
            String str3 = cVar.e;
            Context context = cVar.d;
            jSONObject.put("sourceLanguage", m0.a(context, str3));
            jSONObject.put("targetLanguage", m0.b(context, cVar.e));
            jSONObject.put("platform", km1.a.b().c());
            jSONObject.put("format", "text");
            jSONObject.put(Module.MODULE_APPNAME, km1.a.b().a());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("action", "send_tranx");
            jSONObject2.put(Constants.KEY_OS_VERSION, "android");
            jSONObject2.put("userType", "seller");
            jSONObject2.put("version", m0.c());
            jSONObject2.put("userId", ConfigManager.getInstance().getLoginAdapter().getIdentifier());
            jSONObject2.put("receiverId", cVar.e);
            jSONObject.put("paramMap", jSONObject2.toJSONString());
            map.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
            ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new d(i, bVar, cVar, str));
        }
    }

    public final void b(String str, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1354500009")) {
            iSurgeon.surgeon$dispatch("-1354500009", new Object[]{this, str, bVar});
            return;
        }
        Handler handler = this.c;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new a(str, bVar), 100L);
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "985836714")) {
            iSurgeon.surgeon$dispatch("985836714", new Object[]{this, str});
        } else {
            this.e = str;
        }
    }
}
