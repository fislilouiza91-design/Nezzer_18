package hn1;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends Dialog implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Context a;
    public final TextView b;
    public final EditText c;
    public b d;

    public class a implements IResultListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onResult(int i, Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1295525069")) {
                iSurgeon.surgeon$dispatch("-1295525069", new Object[]{this, Integer.valueOf(i), map});
            }
        }
    }

    public interface b {
        void a(String str);
    }

    public c(@NonNull Context context) {
        super(context);
        new Handler(Looper.getMainLooper());
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158595267")) {
            iSurgeon.surgeon$dispatch("-158595267", new Object[]{this, context});
            return;
        }
        this.a = context;
        Window window = getWindow();
        window.requestFeature(1);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1163787003")) {
            iSurgeon2.surgeon$dispatch("1163787003", new Object[]{this});
        } else {
            setContentView(2131558883);
            this.c = (EditText) findViewById(2131363102);
            this.b = (TextView) findViewById(2131363098);
            b(false);
            this.b.setOnClickListener(this);
            this.b.setMovementMethod(ScrollingMovementMethod.getInstance());
            this.c.addTextChangedListener(new hn1.b(this));
        }
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        DisplayMetrics displayMetrics = this.a.getResources().getDisplayMetrics();
        attributes.width = (int) (((double) displayMetrics.widthPixels) * 0.93d);
        attributes.height = (int) (((double) displayMetrics.heightPixels) * 0.6d);
        attributes.gravity = 17;
        window.setAttributes(attributes);
        window.setBackgroundDrawableResource(R.color.transparent);
    }

    public final void a(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443021706")) {
            iSurgeon.surgeon$dispatch("443021706", new Object[]{this, str, str2, str3});
            return;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("apiName", str, "apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        mapA.put("needEcode", bool);
        mapA.put("needSession", bool);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("actionCode", str2);
        jSONObject.put("targetAccountId", str3);
        mapA.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(mapA, new a());
    }

    public final void b(boolean z) {
        TextView textView = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1127305861")) {
            iSurgeon.surgeon$dispatch("-1127305861", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            textView.setClickable(true);
            textView.setFocusable(true);
            textView.setEnabled(true);
            textView.setTextColor(textView.getContext().getResources().getColor(2131099998));
            textView.setBackgroundResource(2131233992);
            return;
        }
        textView.setClickable(false);
        textView.setFocusable(false);
        textView.setEnabled(false);
        textView.setTextColor(textView.getContext().getResources().getColor(2131099997));
        textView.setBackgroundResource(2131233991);
    }

    public final void c(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041340189")) {
            iSurgeon.surgeon$dispatch("2041340189", new Object[]{this, bVar});
        } else {
            this.d = bVar;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440059028")) {
            iSurgeon.surgeon$dispatch("-440059028", new Object[]{this, view});
            return;
        }
        if (view.getId() != 2131363098 || (bVar = this.d) == null) {
            return;
        }
        bVar.a(this.c.getText().toString());
        if (isShowing()) {
            dismiss();
        }
    }
}
