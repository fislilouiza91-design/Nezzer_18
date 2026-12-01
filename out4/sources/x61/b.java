package x61;

import android.text.TextUtils;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.user.pojo.EmailSendCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.util.c0;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import ke.f;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q61.k;
import y61.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Pattern a;

    public b() {
        Pattern patternCompile = Pattern.compile("[0-9]*");
        i.e(patternCompile, "compile(\"[0-9]*\")");
        this.a = patternCompile;
    }

    public static void a(d dVar, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2051826783")) {
            iSurgeon.surgeon$dispatch("2051826783", new Object[]{dVar, businessResult});
            return;
        }
        if (!businessResult.isSuccessful()) {
            dVar.onFailed(businessResult.mResultCode, businessResult.getException().getMessage());
            return;
        }
        Object data = businessResult.getData();
        if (!(data instanceof EmailSendCodeResult)) {
            dVar.onFailed(businessResult.mResultCode, "");
            return;
        }
        EmailSendCodeResult emailSendCodeResult = (EmailSendCodeResult) data;
        if (emailSendCodeResult.success) {
            dVar.onSuccess(emailSendCodeResult);
        } else {
            dVar.onFailed(emailSendCodeResult.code, emailSendCodeResult.codeInfo);
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954190062")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1954190062", new Object[]{this})).booleanValue();
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        return aEApp.getSharedPreferences(aEApp.getPackageName(), 0).getInt("SKY_PASSWORD_MOVE_TO_END", 0) == 1;
    }

    @NotNull
    public final HashMap<String, String> c(@NotNull String str, @NotNull k kVar, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1998546126")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1998546126", new Object[]{this, str, kVar, str2});
        }
        i.f(str, "snsName");
        HashMap<String, String> map = new HashMap<>();
        if (str.equals("instagram") && kVar.o() != null && kVar.o().containsKey("forceShowEnglish")) {
            map.put("forceShowEnglish", (String) kVar.o().get("forceShowEnglish"));
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put(CommonConstant.KEY_COUNTRY_CODE, str2);
        }
        return map;
    }

    public final boolean d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2065836029")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2065836029", new Object[]{this, str})).booleanValue();
        }
        if (x.c(str)) {
            return false;
        }
        return this.a.matcher(str).matches();
    }

    public final void e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-573127248")) {
            iSurgeon.surgeon$dispatch("-573127248", new Object[]{this, str});
        } else {
            i.f(str, "snsName");
            com.aidc.immortal.a.a.getSharedPreferences("SnsTypeStorage", 0).edit().putString("lastLoginSnsType", str).apply();
        }
    }

    public final void f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657030327")) {
            iSurgeon.surgeon$dispatch("1657030327", new Object[]{this, str});
        } else {
            c.a.b(str);
        }
    }

    public final void g(@NotNull String str, @NotNull final d dVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1421413342")) {
            iSurgeon.surgeon$dispatch("1421413342", new Object[]{this, str, dVar, Boolean.valueOf(z), Boolean.TRUE});
            return;
        }
        i.f(str, "email");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-14837383")) {
            iSurgeon2.surgeon$dispatch("-14837383", new Object[]{this, str, dVar, Boolean.valueOf(z), Boolean.TRUE});
            return;
        }
        bm.c cVar = new bm.c();
        cVar.b(str);
        cVar.c();
        cVar.asyncRequest(new b61.b() { // from class: x61.a
            public final void onBusinessResult(BusinessResult businessResult) {
                b.a(dVar, businessResult);
            }
        });
    }

    public final void h(@NotNull SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, @NotNull String str, @NotNull String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1957809652")) {
            iSurgeon.surgeon$dispatch("-1957809652", new Object[]{this, skyLoginOrRegisterFragment, str, str2, str3});
            return;
        }
        i.f(str, "spM_B");
        i.f(str2, "page");
        String strJ = ke.i.j(skyLoginOrRegisterFragment, str, "button", "");
        HashMap map = new HashMap();
        if (d(str3)) {
            map.put("type", "phone");
        } else if (x.d(str3)) {
            map.put("type", "email");
        } else {
            map.put("type", "other");
        }
        c0.n(str2, "AEMember_register_signin_continue_clk", strJ, map);
    }

    public final void i(@NotNull f fVar, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733615599")) {
            iSurgeon.surgeon$dispatch("-733615599", new Object[]{this, fVar, str, str2, str3});
            return;
        }
        i.f(fVar, "spmPageTrack");
        i.f(str, "spmB");
        i.f(str2, "snsName");
        i.f(str3, DictionaryKeys.V2_PAGENAME);
        String strJ = ke.i.j(fVar, str, "button", "");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("snsType", str2);
        c0.n(str3, "AEMember_register_signin_sns_clk", strJ, linkedHashMap);
        r61.b.p(str2, str3);
    }

    public final void j(@NotNull String str, @NotNull LoginErrorInfo loginErrorInfo, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023148812")) {
            iSurgeon.surgeon$dispatch("-1023148812", new Object[]{this, str, loginErrorInfo, str2});
            return;
        }
        i.f(str, "snsName");
        i.f(loginErrorInfo, "loginErrorInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("snsType", str);
        linkedHashMap.put("errCode", String.valueOf(loginErrorInfo.err_code));
        linkedHashMap.put("errMsg", loginErrorInfo.err_msg);
        c0.e(str2, "AEMember_register_signin_sns_failed", linkedHashMap);
    }

    public final void k(@NotNull String str, @Nullable SnsLoginInfo snsLoginInfo, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518875302")) {
            iSurgeon.surgeon$dispatch("-518875302", new Object[]{this, str, snsLoginInfo, str2});
            return;
        }
        i.f(str, "snsName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("snsType", str);
        linkedHashMap.put("newSnsRegister", String.valueOf(snsLoginInfo != null ? Boolean.valueOf(snsLoginInfo.newSnsRegister) : null));
        c0.e(str2, "AEMember_register_signin_sns_success", linkedHashMap);
    }
}
