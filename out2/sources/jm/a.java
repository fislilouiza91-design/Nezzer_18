package jm;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.taobao.windvane.jsbridge.c;
import android.text.TextUtils;
import com.alibaba.snsauth.user.ins.InsUserPlugin;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.alibaba.snsauth.user.ins.sdk.ui.InsOpenAuthActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321967526")) {
            iSurgeon.surgeon$dispatch("321967526", new Object[]{context});
        } else {
            om.a.b(context);
        }
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1748318917")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1748318917", new Object[0])).booleanValue();
        }
        InsAccessToken insAccessTokenCurrentToken = InsAccessToken.currentToken();
        return (insAccessTokenCurrentToken == null || insAccessTokenCurrentToken.accessToken == null || insAccessTokenCurrentToken.isExpired()) ? false : true;
    }

    public static void c(Activity activity, HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1525739726")) {
            iSurgeon.surgeon$dispatch("-1525739726", new Object[]{activity, map});
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) InsOpenAuthActivity.class);
        if (map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                intent.putExtra(entry.getKey(), entry.getValue());
            }
        }
        activity.startActivityForResult(intent, 0);
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1072428376")) {
            iSurgeon.surgeon$dispatch("-1072428376", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "454950119")) {
            iSurgeon2.surgeon$dispatch("454950119", new Object[0]);
        } else {
            InsAccessToken.replaceToken(null);
        }
    }

    public static void e(int i, int i2, Intent intent, InsUserPlugin.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446858250")) {
            ((Boolean) iSurgeon.surgeon$dispatch("446858250", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), intent, aVar})).getClass();
            return;
        }
        if (i == 0) {
            if (i2 == 0) {
                if (intent == null || TextUtils.isEmpty(intent.getStringExtra(InsAccessToken.ACCESS_TOKEN))) {
                    aVar.a(new mm.a(-106, "Instagram Other Error"));
                    return;
                } else {
                    aVar.b(intent.getStringExtra(InsAccessToken.ACCESS_TOKEN));
                    return;
                }
            }
            if (i2 == 1) {
                aVar.a(new mm.a(intent.getIntExtra("error_code", -101), intent.getStringExtra("error_msg")));
            } else {
                if (i2 != 2) {
                    return;
                }
                aVar.a(new mm.a(intent.getIntExtra("error_code", -101), intent.getStringExtra("error_msg")));
            }
        }
    }

    public static void f(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1595402995")) {
            iSurgeon.surgeon$dispatch("1595402995", new Object[]{str, str2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1210499060")) {
            iSurgeon2.surgeon$dispatch("1210499060", new Object[]{str, str2});
            return;
        }
        HashMap mapA = c.a(InsAccessToken.ACCESS_TOKEN, str, InsAccessToken.USER_ID, str2);
        mapA.put(InsAccessToken.CREATED, String.valueOf(System.currentTimeMillis()));
        mapA.put(InsAccessToken.EXPIRES_IN, String.valueOf(2592000));
        InsAccessToken.tokenFromParameters(mapA).save();
    }
}
