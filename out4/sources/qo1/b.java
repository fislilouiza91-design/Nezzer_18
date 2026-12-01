package qo1;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.lazada.msg.ui.component.translationpanel.p;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends Dialog implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static String f = "true";
    public static String g = "false";
    public final FragmentActivity a;
    public final TextView b;
    public final TextView c;
    public InterfaceC0118b d;
    public final Handler e;

    public class a implements IResultListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        /* JADX INFO: renamed from: qo1.b$a$a, reason: collision with other inner class name */
        public class C0115a implements p.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: qo1.b$a$a$a, reason: collision with other inner class name */
            public class RunnableC0116a implements Runnable {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public RunnableC0116a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "442791652")) {
                        iSurgeon.surgeon$dispatch("442791652", new Object[]{this});
                        return;
                    }
                    C0115a c0115a = C0115a.this;
                    InterfaceC0118b interfaceC0118b = b.this.d;
                    if (interfaceC0118b != null) {
                        interfaceC0118b.b();
                    }
                    if (b.this.isShowing()) {
                        b.this.dismiss();
                    }
                }
            }

            public C0115a() {
            }

            @Override // com.lazada.msg.ui.component.translationpanel.p.a
            public final void onError() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-648608199")) {
                    iSurgeon.surgeon$dispatch("-648608199", new Object[]{this});
                }
            }

            @Override // com.lazada.msg.ui.component.translationpanel.p.a
            public final void onSuccess() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1435914078")) {
                    iSurgeon.surgeon$dispatch("1435914078", new Object[]{this});
                } else {
                    b.this.e.post(new RunnableC0116a());
                }
            }
        }

        /* JADX INFO: renamed from: qo1.b$a$b, reason: collision with other inner class name */
        public class RunnableC0117b implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ boolean a;

            public RunnableC0117b(boolean z) {
                this.a = z;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2100009640")) {
                    iSurgeon.surgeon$dispatch("-2100009640", new Object[]{this});
                    return;
                }
                a aVar = a.this;
                boolean z = this.a;
                b bVar = b.this;
                if (z) {
                    if (b.f.equals(aVar.a)) {
                        InterfaceC0118b interfaceC0118b = bVar.d;
                        if (interfaceC0118b != null) {
                            interfaceC0118b.b();
                        }
                    } else {
                        InterfaceC0118b interfaceC0118b2 = bVar.d;
                        if (interfaceC0118b2 != null) {
                            interfaceC0118b2.a();
                        }
                    }
                }
                if (bVar.isShowing()) {
                    bVar.dismiss();
                }
            }
        }

        public class c implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "387503193")) {
                    iSurgeon.surgeon$dispatch("387503193", new Object[]{this});
                } else {
                    Toast.makeText((Context) b.this.a, 2131888810, 1).show();
                }
            }
        }

        public class d implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public d() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1419951270")) {
                    iSurgeon.surgeon$dispatch("-1419951270", new Object[]{this});
                    return;
                }
                a aVar = a.this;
                if (b.this.isShowing()) {
                    b.this.dismiss();
                }
            }
        }

        public a(String str) {
            this.a = str;
        }

        public final void onResult(int i, Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1240471995")) {
                iSurgeon.surgeon$dispatch("1240471995", new Object[]{this, Integer.valueOf(i), map});
                return;
            }
            b bVar = b.this;
            if (200 != i) {
                bVar.e.post(new c());
            } else if (map != null && !map.isEmpty()) {
                JSONObject object = JSON.parseObject((String) map.get("responseData"));
                if (object != null) {
                    boolean zBooleanValue = object.getBoolean("data").booleanValue();
                    if (zBooleanValue && b.f.equals(this.a)) {
                        p.a(new C0115a());
                        return;
                    } else {
                        bVar.e.post(new RunnableC0117b(zBooleanValue));
                        return;
                    }
                }
                return;
            }
            bVar.e.post(new d());
        }
    }

    /* JADX INFO: renamed from: qo1.b$b, reason: collision with other inner class name */
    public interface InterfaceC0118b {
        void a();

        void b();
    }

    public b(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.e = new Handler(Looper.getMainLooper());
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-928475210")) {
            iSurgeon.surgeon$dispatch("-928475210", new Object[]{this, fragmentActivity});
            return;
        }
        if (km1.a.b().e()) {
            f = "Y";
            g = "N";
        } else {
            f = "true";
            g = "false";
        }
        this.a = fragmentActivity;
        Window window = getWindow();
        window.requestFeature(1);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1243830942")) {
            iSurgeon2.surgeon$dispatch("-1243830942", new Object[]{this});
        } else {
            setContentView(2131558948);
            this.b = (TextView) findViewById(2131366949);
            ((TextView) findViewById(2131366950)).setOnClickListener(this);
            this.b.setOnClickListener(this);
            TextView textView = (TextView) findViewById(2131362743);
            this.c = textView;
            textView.setMovementMethod(ScrollingMovementMethod.getInstance());
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1906027626")) {
                iSurgeon3.surgeon$dispatch("-1906027626", new Object[]{this});
            } else if (km1.a.b().e()) {
                this.c.setText(getContext().getString(2131888755));
            } else {
                HashMap map = new HashMap();
                String str = (String) androidx.appcompat.graphics.drawable.a.b("translation_get_agreement_key");
                map.put("apiName", TextUtils.isEmpty(str) ? "mtop.im.use.app.seller.mtopImSettingService.getTransAgreement" : str);
                map.put("apiVersion", "1.0");
                Boolean bool = Boolean.TRUE;
                map.put("needEcode", bool);
                map.put("needSession", bool);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(CommonConstant.KEY_ACCESS_TOKEN, com.lazada.msg.ui.util.e.d());
                jSONObject.put("accessKey", com.lazada.msg.ui.util.e.e());
                map.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
                ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new c(this));
            }
        }
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = (int) (((double) this.a.getResources().getDisplayMetrics().widthPixels) * 0.93d);
        attributes.height = -2;
        attributes.gravity = 17;
        window.setAttributes(attributes);
        window.setBackgroundDrawableResource(R.color.transparent);
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454786077")) {
            iSurgeon.surgeon$dispatch("1454786077", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        String str2 = (String) androidx.appcompat.graphics.drawable.a.b("translation_update_api_key");
        if (TextUtils.isEmpty(str2)) {
            str2 = "mtop.aliexpress.im.translation.agreement.update";
        }
        map.put("apiName", str2);
        map.put("apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        map.put("needEcode", bool);
        map.put("needSession", bool);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("translationAgreement", str);
        jSONObject.put("userType", Integer.valueOf(ConfigManager.getInstance().getLoginAdapter().getAccountType((String) null)));
        map.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new a(str));
    }

    public final void b(InterfaceC0118b interfaceC0118b) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1509322534")) {
            iSurgeon.surgeon$dispatch("-1509322534", new Object[]{this, interfaceC0118b});
        } else {
            this.d = interfaceC0118b;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2107254163")) {
            iSurgeon.surgeon$dispatch("2107254163", new Object[]{this, view});
            return;
        }
        long id = view.getId();
        if (id == 2131366949) {
            if (km1.a.b().e()) {
                a("Y");
                return;
            } else {
                a(f);
                return;
            }
        }
        if (id == 2131366950) {
            if (km1.a.b().e()) {
                a("N");
            } else {
                a(g);
            }
        }
    }
}
