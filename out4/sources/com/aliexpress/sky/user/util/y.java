package com.aliexpress.sky.user.util;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.user.pojo.CpfVerifyRequestParams;
import com.alibaba.sky.auth.user.pojo.SaasInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.SkyVerifyCpfActivity;
import com.facebook.AccessToken;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements v.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.sky.user.util.v.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1854436117")) {
                iSurgeon.surgeon$dispatch("1854436117", new Object[]{this});
            }
        }

        @Override // com.aliexpress.sky.user.util.v.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1358660441")) {
                iSurgeon.surgeon$dispatch("1358660441", new Object[]{this});
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    public static int a(String str) {
        byte b = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-717646664")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-717646664", new Object[]{str})).intValue();
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        switch (str.hashCode()) {
            case -1240244679:
                if (!str.equals("google")) {
                    b = -1;
                }
                break;
            case -1128905083:
                if (!str.equals("klarna")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -916346253:
                if (!str.equals("twitter")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 103438:
                if (!str.equals("hms")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 3321844:
                if (!str.equals("line")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 28903346:
                if (!str.equals("instagram")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 101812419:
                if (!str.equals("kakao")) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 104593680:
                if (!str.equals("naver")) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case 497130182:
                if (!str.equals(AccessToken.DEFAULT_GRAPH_DOMAIN)) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return 2131234250;
            case 1:
                return 2131234258;
            case 2:
                return 2131234276;
            case 3:
                return 2131234253;
            case 4:
                return 2131234259;
            case 5:
                return 2131234255;
            case 6:
                return 2131234256;
            case 7:
                return 2131234264;
            case 8:
                return 2131234248;
            default:
                return -1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    public static int b(String str) {
        byte b = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817819182")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1817819182", new Object[]{str})).intValue();
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1240244679:
                if (!str.equals("google")) {
                    b = -1;
                }
                break;
            case -1128905083:
                if (!str.equals("klarna")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -916346253:
                if (!str.equals("twitter")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -792038226:
                if (!str.equals("passkey")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 103438:
                if (!str.equals("hms")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 3321844:
                if (!str.equals("line")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 28903346:
                if (!str.equals("instagram")) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 101812419:
                if (!str.equals("kakao")) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case 104593680:
                if (!str.equals("naver")) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            case 497130182:
                if (!str.equals(AccessToken.DEFAULT_GRAPH_DOMAIN)) {
                    b = -1;
                } else {
                    b = 9;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return 2131234251;
            case 1:
                return 2131234258;
            case 2:
                return 2131234273;
            case 3:
                return 2131234266;
            case 4:
                return 2131234252;
            case 5:
                return 2131234260;
            case 6:
                return 2131234255;
            case 7:
                return 2131234257;
            case 8:
                return 2131234265;
            case 9:
                return 2131234249;
            default:
                return -1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    public static Drawable c(@Nullable String str) {
        byte b = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784669862")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-1784669862", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        Resources resources = com.aidc.immortal.a.a.getResources();
        switch (str.hashCode()) {
            case -1240244679:
                if (!str.equals("google")) {
                    b = -1;
                }
                break;
            case -1128905083:
                if (!str.equals("klarna")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -916346253:
                if (!str.equals("twitter")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 103438:
                if (!str.equals("hms")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 3321844:
                if (!str.equals("line")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 101812419:
                if (!str.equals("kakao")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 104593680:
                if (!str.equals("naver")) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 497130182:
                if (!str.equals(AccessToken.DEFAULT_GRAPH_DOMAIN)) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return resources.getDrawable(2131234204);
            case 1:
                return resources.getDrawable(2131234207);
            case 2:
                return resources.getDrawable(2131234212);
            case 3:
                return resources.getDrawable(2131234205);
            case 4:
                return resources.getDrawable(2131234208);
            case 5:
                return resources.getDrawable(2131234206);
            case 6:
                return resources.getDrawable(2131234209);
            case 7:
                return resources.getDrawable(2131234203);
            default:
                return resources.getDrawable(2131234202);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    public static String d(@Nullable String str) {
        byte b = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-111839683")) {
            return (String) iSurgeon.surgeon$dispatch("-111839683", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        Resources resources = com.aidc.immortal.a.a.getResources();
        switch (str.hashCode()) {
            case -1240244679:
                if (!str.equals("google")) {
                    b = -1;
                }
                break;
            case -1128905083:
                if (!str.equals("klarna")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -916346253:
                if (!str.equals("twitter")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -792038226:
                if (!str.equals("passkey")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 103438:
                if (!str.equals("hms")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 3321844:
                if (!str.equals("line")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 101812419:
                if (!str.equals("kakao")) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 104593680:
                if (!str.equals("naver")) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            case 497130182:
                if (!str.equals(AccessToken.DEFAULT_GRAPH_DOMAIN)) {
                    b = -1;
                } else {
                    b = 8;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return resources.getString(2131891055);
            case 1:
                return "Klarna";
            case 2:
                return resources.getString(2131891058);
            case 3:
                return resources.getString(2131886331);
            case 4:
                return resources.getString(2131891056);
            case 5:
                return resources.getString(2131886685);
            case 6:
                return resources.getString(2131886684);
            case 7:
                return resources.getString(2131891145);
            case 8:
                return resources.getString(2131891054);
            default:
                return str;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    public static int e(@Nullable String str) {
        byte b = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "846887083")) {
            return ((Integer) iSurgeon.surgeon$dispatch("846887083", new Object[]{str})).intValue();
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        Resources resources = com.aidc.immortal.a.a.getResources();
        switch (str.hashCode()) {
            case -1240244679:
                if (!str.equals("google")) {
                    b = -1;
                }
                break;
            case -1128905083:
                if (!str.equals("klarna")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -916346253:
                if (!str.equals("twitter")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 103438:
                if (!str.equals("hms")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 3321844:
                if (!str.equals("line")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 101812419:
                if (!str.equals("kakao")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 104593680:
                if (!str.equals("naver")) {
                    b = -1;
                } else {
                    b = 6;
                }
                break;
            case 497130182:
                if (!str.equals(AccessToken.DEFAULT_GRAPH_DOMAIN)) {
                    b = -1;
                } else {
                    b = 7;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return resources.getColor(2131101040);
            case 1:
                return resources.getColor(2131101043);
            case 2:
                return resources.getColor(2131101046);
            case 3:
                return resources.getColor(2131101041);
            case 4:
                return resources.getColor(2131101044);
            case 5:
                return resources.getColor(2131101042);
            case 6:
                return resources.getColor(2131101045);
            case 7:
                return resources.getColor(2131101039);
            default:
                return resources.getColor(2131101006);
        }
    }

    public static void f(FragmentActivity fragmentActivity, LoginErrorInfo loginErrorInfo, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113513100")) {
            iSurgeon.surgeon$dispatch("-113513100", new Object[]{fragmentActivity, loginErrorInfo, str, str2});
            return;
        }
        if (loginErrorInfo != null) {
            try {
                int i = loginErrorInfo.err_code;
                if (i == 5000) {
                    return;
                }
                if (i == 5001) {
                    aj1.j.d("UselessCodeDelete", "SkySnsEmailExistLoginFragment_5001", null);
                    b0.g(fragmentActivity, str, loginErrorInfo.snsAuthInfo);
                    return;
                }
                if (i == 5003) {
                    b0.g(fragmentActivity, str, loginErrorInfo.snsAuthInfo);
                    return;
                }
                if (i == 4001) {
                    return;
                }
                if (i == 60000) {
                    String str3 = loginErrorInfo.err_msg;
                    v.c(fragmentActivity, SaasInfo.from(str3).getErrMsg(), new a(), SaasInfo.from(str3).getCountryCode(), str2);
                    return;
                }
                if (i == 1013) {
                    g(fragmentActivity);
                    return;
                }
                if (i != 1014 && i != 700005) {
                    if (i != 60002 || fragmentActivity == null || fragmentActivity.getSupportFragmentManager() == null) {
                        return;
                    }
                    v.b(fragmentActivity.getSupportFragmentManager());
                    return;
                }
                String str4 = loginErrorInfo.err_msg;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1199700418")) {
                    iSurgeon2.surgeon$dispatch("1199700418", new Object[]{str4, fragmentActivity});
                } else {
                    h.f(fragmentActivity, str4);
                }
            } catch (Throwable th) {
                com.aliexpress.service.utils.l.b(str, "onSnsLogin", th, new Object[0]);
                dm.j.a("SkySnsUtil_handleSnsLoginFailed", th);
            }
        }
    }

    public static void g(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193879024")) {
            iSurgeon.surgeon$dispatch("-1193879024", new Object[]{fragmentActivity});
            return;
        }
        CpfVerifyRequestParams cpfVerifyRequestParams = new CpfVerifyRequestParams();
        cpfVerifyRequestParams.setRegisterFrom("sns");
        Intent intent = new Intent((Context) fragmentActivity, (Class<?>) SkyVerifyCpfActivity.class);
        intent.putExtra("verifyCPFIntentParam", (Serializable) cpfVerifyRequestParams);
        fragmentActivity.startActivity(intent);
    }
}
