package android.taobao.windvane.extra.jsbridge;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.config.EnvEnum;
import android.taobao.windvane.connect.HttpConnector;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.WindVaneInterface;
import android.widget.Toast;
import c1.n;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.google.android.gms.internal.fido.d0;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import x.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVServer extends WVApiPlugin implements Handler.Callback {
    public static final String API_SERVER = "WVServer";
    private static final int NOTIFY_RESULT = 500;
    private static final int NOT_REG_LOGIN = 510;
    static boolean NeedApiLock = false;
    private static final String TAG = "WVServer";
    static long lastlocktime;
    static long notiTime;
    private Handler mHandler;
    private ExecutorService singleExecutor = Executors.newSingleThreadExecutor();
    private LinkedBlockingQueue<a1.a> lockQueue = new LinkedBlockingQueue<>();
    private final Object lockLock = new Object();
    private Object jsContext = null;
    private String mParams = null;
    private boolean needLock = false;
    private boolean isUserLogin = false;

    public class a implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Toast.makeText(((WVApiPlugin) WVServer.this).mContext, "哎呦喂，被挤爆啦，请稍后重试", 1).show();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Toast.makeText(((WVApiPlugin) WVServer.this).mContext, " 哎呦喂，被挤爆啦，请稍后重试", 1).show();
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f288b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public JSONObject f289c = new JSONObject();

        public d(Object obj) {
            this.f287a = null;
            this.f287a = obj;
        }

        public final String toString() {
            return this.f289c.toString();
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f291b;

        public e(Object obj, String str) {
            this.f290a = obj;
            this.f291b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a1.a aVar;
            boolean z10;
            android.taobao.windvane.extra.jsbridge.a params = WVServer.this.parseParams(this.f291b);
            if (params == null) {
                d dVar = new d(this.f290a);
                JSONArray jSONArrayPut = new JSONArray().put(WVResult.PARAM_ERR);
                if (jSONArrayPut != null) {
                    try {
                        dVar.f289c.put("ret", jSONArrayPut);
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
                WVServer.this.callResult(dVar);
                return;
            }
            if (WVServer.this.needLock) {
                synchronized (WVServer.this.lockLock) {
                    try {
                        int size = WVServer.this.lockQueue.size();
                        aVar = (a1.a) WVServer.this.lockQueue.peek();
                        if (n.e()) {
                            Objects.toString(aVar);
                            n.a();
                        }
                        z10 = WVServer.this.lockQueue.offer(new a1.a()) && size > 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z10 && aVar != null) {
                    aVar.b();
                }
            }
            WVServer.this.mParams = this.f291b;
            WVServer.this.jsContext = this.f290a;
            android.taobao.windvane.connect.d dVarWrapRequest = WVServer.this.wrapRequest(params);
            if (dVarWrapRequest == null) {
                n.h();
            } else {
                WVServer.this.parseResult(this.f290a, new HttpConnector().c(dVarWrapRequest, null));
            }
        }
    }

    public WVServer() {
        this.mHandler = null;
        this.mHandler = new Handler(Looper.getMainLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callResult(d dVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = NOTIFY_RESULT;
        messageObtain.obj = dVar;
        this.mHandler.sendMessage(messageObtain);
    }

    private void notifyNext() {
        a1.a aVarPoll;
        if (this.needLock) {
            synchronized (this.lockLock) {
                aVarPoll = this.lockQueue.poll();
            }
            if (aVarPoll != null) {
                aVarPoll.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public android.taobao.windvane.extra.jsbridge.a parseParams(String str) {
        try {
            android.taobao.windvane.extra.jsbridge.a aVar = new android.taobao.windvane.extra.jsbridge.a();
            aVar.f298f = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            aVar.f293a = jSONObject.getString(AHECanIUseDataParser.AHE_API_TYPE);
            aVar.f294b = jSONObject.optString("v", "*");
            aVar.f295c = jSONObject.optInt("post", 0) != 0;
            aVar.f296d = jSONObject.optInt("ecode", 0) != 0;
            aVar.f297e = jSONObject.optInt("isSec", 1) != 0;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("param");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    aVar.f298f.put(next, jSONObjectOptJSONObject.getString(next));
                }
            }
            return aVar;
        } catch (JSONException unused) {
            n.g();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseResult(Object obj, android.taobao.windvane.connect.e eVar) {
        byte[] bArr;
        d dVar = new d(obj);
        JSONArray jSONArrayPut = new JSONArray().put(WVResult.FAIL);
        if (jSONArrayPut != null) {
            try {
                dVar.f289c.put("ret", jSONArrayPut);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        String strValueOf = String.valueOf(eVar.f277a);
        if (strValueOf != null) {
            try {
                dVar.f289c.put("code", strValueOf);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (!(eVar.f277a == 200) || (bArr = eVar.f279c) == null) {
            n.a();
            int i10 = eVar.f277a;
            if (i10 == 420 || i10 == 499 || i10 == 599) {
                lastlocktime = System.currentTimeMillis();
                NeedApiLock = true;
                Handler handler = this.mHandler;
                if (handler != null) {
                    handler.post(new b());
                }
            } else if (i10 >= 410 && i10 <= 419) {
                HashMap map = eVar.f278b;
                String str = (map == null || !map.containsKey("location")) ? "http://h5.m.taobao.com/" : (String) map.get("location");
                Intent intent = new Intent();
                intent.setData(Uri.parse(str));
                intent.setPackage(this.mContext.getPackageName());
                try {
                    this.mContext.startActivity(intent);
                    Handler handler2 = this.mHandler;
                    if (handler2 != null) {
                        handler2.post(new c());
                    }
                } catch (Exception unused) {
                }
            }
            callResult(dVar);
            return;
        }
        try {
            String str2 = new String(bArr, "utf-8");
            if (n.e()) {
                "parseResult: content=".concat(str2);
                n.a();
            }
            try {
                JSONObject jSONObject = new JSONObject(str2);
                jSONObject.put("code", String.valueOf(eVar.f277a));
                JSONArray jSONArray = jSONObject.getJSONArray("ret");
                int length = jSONArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    String string = jSONArray.getString(i11);
                    if (string.startsWith("SUCCESS")) {
                        dVar.f288b = true;
                        break;
                    } else {
                        if (string.startsWith("ERR_SID_INVALID")) {
                            int i12 = f.f16838a;
                            break;
                        }
                    }
                }
                dVar.f289c = jSONObject;
                callResult(dVar);
            } catch (Exception unused2) {
                "parseResult mtop response parse fail, content: ".concat(str2);
                n.g();
                callResult(dVar);
            }
        } catch (UnsupportedEncodingException e12) {
            e12.printStackTrace();
            callResult(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public android.taobao.windvane.connect.d wrapRequest(android.taobao.windvane.extra.jsbridge.a aVar) {
        z.a aVar2 = new z.a();
        aVar2.a(AHECanIUseDataParser.AHE_API_TYPE, aVar.f293a);
        aVar2.a("v", aVar.f294b);
        int i10 = f.f16838a;
        n.h();
        String strB = null;
        if (aVar.f296d) {
            this.mHandler.sendEmptyMessage(NOT_REG_LOGIN);
            return null;
        }
        HashMap map = aVar.f298f;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str != null && str2 != null) {
                    aVar2.f17360b.put(str, str2);
                }
            }
        }
        EnvEnum envEnum = y.a.f16947l;
        String strC = "http://api." + y.a.f16947l.getValue() + ".taobao.com/rest/api3.do";
        if (aVar.f297e) {
            aVar2.f17361c = true;
            strB = d0.b(aVar2);
        } else if (aVar.f295c) {
            strB = d0.b(aVar2);
        } else {
            strC = d0.c(aVar2);
        }
        android.taobao.windvane.connect.d dVar = new android.taobao.windvane.connect.d(strC);
        dVar.f276d = false;
        if (strB != null) {
            dVar.f275c = "POST";
            try {
                dVar.f274b = strB.getBytes("utf-8");
                return dVar;
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
            }
        }
        return dVar;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        try {
            q0.a.commitOffMonitor(wVCallBackContext.getWebview().getUrl(), "WVServer:" + str2, "101");
        } catch (Throwable unused) {
        }
        if (c1.e.a()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - notiTime > FelinCountDownView.HOURS_MILL) {
                notiTime = jCurrentTimeMillis;
                if (this.mContext instanceof Activity) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
                    builder.setMessage("因安全原因，lib-mtop.js 需升级至1.5.0以上，WVServer接口已废弃，请使用MtopWVPlugin。 详询 ：益零");
                    builder.setTitle("警告(仅debug版本会弹出)");
                    builder.setCancelable(true);
                    builder.setPositiveButton(R.string.ok, new a());
                    builder.create();
                    builder.show();
                }
            }
        }
        if (!"send".equals(str)) {
            return false;
        }
        if (NeedApiLock && System.currentTimeMillis() - lastlocktime < 5000) {
            Toast.makeText(this.mContext, "哎呦喂，被挤爆啦，请稍后重试", 1).show();
            return true;
        }
        NeedApiLock = false;
        send(wVCallBackContext, str2);
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            if (this.isUserLogin) {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArrayPut = new JSONArray().put("ERR_SID_INVALID");
                if (jSONArrayPut != null) {
                    try {
                        jSONObject.put("ret", jSONArrayPut);
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
                Object obj = this.jsContext;
                if (obj instanceof WVCallBackContext) {
                    ((WVCallBackContext) obj).error(jSONObject.toString());
                }
                if (n.e()) {
                    jSONObject.toString();
                    n.a();
                }
                this.isUserLogin = false;
            }
            notifyNext();
            return true;
        }
        if (i10 == 1) {
            notifyNext();
            this.isUserLogin = false;
            this.singleExecutor.execute(new e(this.jsContext, this.mParams));
            if (n.e()) {
                n.a();
            }
            return true;
        }
        if (i10 == NOTIFY_RESULT) {
            Object obj2 = message.obj;
            if (obj2 instanceof d) {
                d dVar = (d) obj2;
                boolean z10 = dVar.f288b;
                Object obj3 = dVar.f287a;
                if (z10) {
                    if (obj3 instanceof WVCallBackContext) {
                        ((WVCallBackContext) obj3).success(dVar.f289c.toString());
                    }
                } else if (obj3 instanceof WVCallBackContext) {
                    ((WVCallBackContext) obj3).error(dVar.f289c.toString());
                }
                if (n.e()) {
                    dVar.f289c.toString();
                    n.a();
                }
            }
            notifyNext();
            return true;
        }
        if (i10 != NOT_REG_LOGIN) {
            return false;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArrayPut2 = new JSONArray().put(WVResult.FAIL);
        if (jSONArrayPut2 != null) {
            try {
                jSONObject2.put("ret", jSONArrayPut2);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        try {
            jSONObject2.put("code", "-1");
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
        Object obj4 = this.jsContext;
        if (obj4 instanceof WVCallBackContext) {
            ((WVCallBackContext) obj4).error(jSONObject2.toString());
        }
        if (n.e()) {
            jSONObject2.toString();
            n.a();
        }
        notifyNext();
        return true;
    }

    public boolean isLock() {
        return this.needLock;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onDestroy() {
        this.lockQueue.clear();
        this.jsContext = null;
    }

    @WindVaneInterface
    public void send(Object obj, String str) {
        this.singleExecutor.execute(new e(obj, str));
    }

    public void setLock(boolean z10) {
        this.needLock = z10;
    }
}
