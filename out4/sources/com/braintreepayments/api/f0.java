package com.braintreepayments.api;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f0 {
    public final g0 a;
    public final i0 b;
    public final m0 c;

    public f0() {
        g0 g0Var = new g0();
        i0 i0Var = i0.a;
        m0 m0Var = new m0();
        this.a = g0Var;
        this.b = i0Var;
        this.c = m0Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    public final void a(FragmentActivity fragmentActivity, h0 h0Var) throws BrowserSwitchException {
        String string;
        Context applicationContext = fragmentActivity.getApplicationContext();
        int i = h0Var.b;
        String str = h0Var.d;
        if (i == Integer.MIN_VALUE) {
            string = fragmentActivity.getString(2131887845);
        } else if (str == null) {
            string = fragmentActivity.getString(2131887841);
        } else if (str != null) {
            this.a.getClass();
            Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str.concat("://")));
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            if (applicationContext.getPackageManager().queryIntentActivities(intent, 0).isEmpty()) {
                string = fragmentActivity.getString(2131887843);
            } else {
                string = null;
            }
        } else {
            string = null;
        }
        if (string != null) {
            throw new BrowserSwitchException(string);
        }
    }

    public final k0 b(@NonNull FragmentActivity fragmentActivity) {
        Uri uri;
        Intent intent = fragmentActivity.getIntent();
        Context applicationContext = fragmentActivity.getApplicationContext();
        this.b.getClass();
        j0 j0VarA = i0.a(applicationContext);
        if (j0VarA != null && intent != null) {
            Uri data = intent.getData();
            if (data != null && ((data.getScheme() != null && data.getScheme().equalsIgnoreCase(j0VarA.d)) || ((uri = j0VarA.e) != null && data.getScheme().equals(uri.getScheme()) && data.getHost().equals(uri.getHost())))) {
                return new k0(1, j0VarA, data);
            }
            if (j0VarA.f) {
                return new k0(2, j0VarA, null);
            }
        }
        return null;
    }

    public final k0 c(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        this.b.getClass();
        String string = applicationContext.getApplicationContext().getSharedPreferences("com.braintreepayment.browserswitch.persistentstore", 0).getString("browserSwitch.result", null);
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                return new k0(jSONObject.getInt(com.huawei.hms.support.feature.result.CommonConstant.KEY_STATUS), j0.a(jSONObject.getString("browserSwitchRequest")), Uri.parse(jSONObject.getString("deepLinkUrl")));
            } catch (JSONException e) {
                e.getMessage();
                Arrays.toString(e.getStackTrace());
            }
        }
        return null;
    }
}
