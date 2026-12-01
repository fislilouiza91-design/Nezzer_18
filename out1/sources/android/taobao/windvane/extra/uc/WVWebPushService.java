package android.taobao.windvane.extra.uc;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.webkit.ValueCallback;
import androidx.annotation.Keep;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.ta.utdid2.device.UTDevice;
import com.taobao.accs.ACCSManager;
import com.uc.webview.export.extension.UCCore;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class WVWebPushService implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "WVWebPushService";
    private static WVWebPushService mInstance = null;
    private static final String serviceClassName = "android.taobao.windvane.extra.jsbridge.WVACCSService";
    private static final String swServiceId = "sw-push";
    private Context mContext;
    private List<String> mResultDataList = null;
    private Handler mMessageHandler = null;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1611468915")) {
                iSurgeon.surgeon$dispatch("-1611468915", new Object[]{this});
            } else {
                WVWebPushService.this.doSendServiceWorkderPushMessage();
            }
        }
    }

    public class b implements ValueCallback<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.webkit.ValueCallback
        public final void onReceiveValue(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1981762400")) {
                iSurgeon.surgeon$dispatch("1981762400", new Object[]{this, obj});
                return;
            }
            if (obj != null) {
                Bundle bundle = (Bundle) obj;
                bundle.getString("appId");
                bundle.getString("messageId");
                bundle.getString("result");
                c1.n.f();
            }
        }
    }

    public WVWebPushService(Context context) {
        this.mContext = context;
        try {
            ACCSManager.registerSerivce(context.getApplicationContext(), swServiceId, serviceClassName);
            if (c1.n.e()) {
                c1.n.f();
            }
        } catch (Exception e10) {
            e10.getStackTrace().toString();
            c1.n.g();
        }
    }

    @Keep
    public static WVWebPushService getInstance(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727739541")) {
            return (WVWebPushService) iSurgeon.surgeon$dispatch("727739541", new Object[]{context});
        }
        if (mInstance == null) {
            WVWebPushService wVWebPushService = new WVWebPushService(context);
            mInstance = wVWebPushService;
            wVWebPushService.init();
        }
        return mInstance;
    }

    private void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "823930607")) {
            iSurgeon.surgeon$dispatch("823930607", new Object[]{this});
            return;
        }
        z0.d.c().a(this);
        this.mResultDataList = new ArrayList();
        if (c1.n.e()) {
            c1.n.f();
        }
    }

    private void sendServiceWorkderPushMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1953203983")) {
            iSurgeon.surgeon$dispatch("-1953203983", new Object[]{this});
        } else {
            if (this.mResultDataList.size() <= 0) {
                return;
            }
            if (this.mMessageHandler == null) {
                this.mMessageHandler = new Handler();
            }
            this.mMessageHandler.postDelayed(new a(), 2000L);
        }
    }

    public void doSendServiceWorkderPushMessage() {
        String strRemove;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1264367588")) {
            iSurgeon.surgeon$dispatch("-1264367588", new Object[]{this});
            return;
        }
        try {
            if (this.mResultDataList.size() > 0 && (strRemove = this.mResultDataList.remove(0)) != null && strRemove.length() > 0) {
                WVUCWebView wVUCWebView = new WVUCWebView(this.mContext);
                if (wVUCWebView.getCurrentViewCoreType() == 3) {
                    JSONObject jSONObject = new JSONObject(strRemove);
                    String strOptString = jSONObject.optString("workerId");
                    String strOptString2 = jSONObject.optString(AHEScrollableLayout.MSG_PROPERTY_data);
                    Bundle bundle = new Bundle();
                    bundle.putString("appId", strOptString);
                    bundle.putString("message", strOptString2);
                    bundle.putString("messageId", System.currentTimeMillis() + CodeInputView.EMPTY_TEXT);
                    if (c1.n.e()) {
                        bundle.toString();
                        wVUCWebView.getCurrentViewCoreType();
                        c1.n.f();
                    }
                    UCCore.notifyCoreEvent(-1, bundle, new b());
                }
                wVUCWebView.destroy();
            }
        } catch (Throwable th2) {
            th2.getMessage();
            c1.n.g();
        }
    }

    public String getUtdidBySdk() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646992910")) {
            return (String) iSurgeon.surgeon$dispatch("646992910", new Object[]{this});
        }
        try {
            Method declaredMethod = UTDevice.class.getDeclaredMethod("getUtdid", Context.class);
            declaredMethod.setAccessible(true);
            String str = (String) declaredMethod.invoke(null, this.mContext);
            c1.n.f();
            return str;
        } catch (Throwable th2) {
            th2.toString();
            c1.n.g();
            return null;
        }
    }

    @Override // z0.b
    public z0.c onEvent(int i10, z0.a aVar, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "210795128")) {
            return (z0.c) iSurgeon.surgeon$dispatch("210795128", new Object[]{this, Integer.valueOf(i10), aVar, objArr});
        }
        switch (i10) {
            case 5001:
                String str = (String) objArr[0];
                String str2 = new String((byte[]) objArr[1]);
                try {
                    c1.n.f();
                    if (!swServiceId.equalsIgnoreCase(str)) {
                        return null;
                    }
                    this.mResultDataList.add(str2);
                    sendServiceWorkderPushMessage();
                    return null;
                } catch (Throwable th2) {
                    th2.getMessage();
                    c1.n.g();
                    return null;
                }
            case 5002:
                if (!c1.n.e()) {
                    return null;
                }
                c1.n.f();
                return null;
            case 5003:
                if (!c1.n.e()) {
                    return null;
                }
                c1.n.f();
                return null;
            default:
                return null;
        }
    }
}
