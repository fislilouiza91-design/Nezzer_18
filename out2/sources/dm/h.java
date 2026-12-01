package dm;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.sky.auth.snsuser.ui.SnsLoginActivity;
import com.alibaba.sky.auth.user.pojo.RegisterCheckRules;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.l;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static String a;

    public static void a(BusinessResult businessResult, SnsLoginActivity snsLoginActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "318891902")) {
            iSurgeon.surgeon$dispatch("318891902", new Object[]{businessResult, snsLoginActivity});
        } else {
            new Handler(Looper.getMainLooper()).post(new g(businessResult, snsLoginActivity));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void b(SnsLoginActivity snsLoginActivity, RegisterCheckRules registerCheckRules) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1870108225")) {
            iSurgeon.surgeon$dispatch("-1870108225", new Object[]{registerCheckRules, snsLoginActivity});
        } else {
            snsLoginActivity.getApplication().getSharedPreferences(snsLoginActivity.getPackageName(), 0).edit().putString("registerCheckRules", com.alibaba.sky.util.d.b(registerCheckRules)).commit();
        }
    }

    public static void c(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1687380603")) {
            iSurgeon.surgeon$dispatch("1687380603", new Object[]{str, str2});
        }
    }

    @NonNull
    public static String d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "287052580")) {
            return (String) iSurgeon.surgeon$dispatch("287052580", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return "Page_Unknown";
        }
        return str.startsWith("Page_") ? str : "Page_".concat(str);
    }

    public static String e(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1095473104")) {
            return (String) iSurgeon.surgeon$dispatch("-1095473104", new Object[]{application});
        }
        String str = a;
        if (str != null) {
            return str;
        }
        if (application == null) {
            return "4khm4sddhre!34%#";
        }
        if (Build.VERSION.SDK_INT >= 23) {
            a = ne.a.c(application);
        } else {
            a = ne.a.a(application);
        }
        if (a.equals("null")) {
            a = "4khm4sddhre!34%#";
        }
        if (a.length() > 16) {
            a = a.substring(0, 16);
        } else if (a.length() < 16) {
            StringBuilder sb = new StringBuilder();
            sb.append(a);
            sb.append(String.format("%1$0" + (16 - a.length()) + "d", 0));
            a = sb.toString();
        }
        return a;
    }

    public static boolean f(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-799770233")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-799770233", new Object[]{activity, "email"})).booleanValue();
        }
        if (activity != null) {
            try {
                RegisterCheckRules registerCheckRules = (RegisterCheckRules) com.alibaba.sky.util.d.a(RegisterCheckRules.class, activity.getApplication().getSharedPreferences(activity.getPackageName(), 0).getString("registerCheckRules", InitSecurityBridge.BLANK_STRING));
                if (registerCheckRules != null && registerCheckRules.getReturnObject() != null && registerCheckRules.getReturnObject().getBusinessProcess() != null && registerCheckRules.getReturnObject().getBusinessProcess().getEMAIL_REGISTER() != null) {
                    Iterator<String> it = registerCheckRules.getReturnObject().getBusinessProcess().getEMAIL_REGISTER().iterator();
                    while (it.hasNext()) {
                        if ("CPF".equals(it.next())) {
                            return true;
                        }
                    }
                }
            } catch (Exception e) {
                j.a("isNeedCpfVerify", e);
            }
        }
        return false;
    }

    public static void g(SnsLoginActivity snsLoginActivity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011219320")) {
            iSurgeon.surgeon$dispatch("-2011219320", new Object[]{snsLoginActivity, str});
        } else {
            d61.e.b().b(new f(snsLoginActivity, str));
        }
    }

    public static String h(Application application, String str) throws Exception {
        byte b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1930919567")) {
            return (String) iSurgeon.surgeon$dispatch("-1930919567", new Object[]{application, str});
        }
        if (str == null || str.length() < 8 || !str.substring(0, 8).equals("$token1$")) {
            return str;
        }
        String strSubstring = str.substring(8);
        String strE = e(application);
        byte[] byteArray = null;
        ByteArrayOutputStream byteArrayOutputStream = null;
        byteArray = null;
        if (strE == null) {
            l.e("AESTool", "decrypt key is null", new Object[0]);
            return null;
        }
        if (strE.length() != 16) {
            l.e("AESTool", "decrypt Key lenth is not 16byt", new Object[0]);
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(strE.getBytes("UTF-8"), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec("0129130405060718".getBytes()));
        if (strSubstring != null && strSubstring.length() != 0) {
            byte[] bytes = strSubstring.getBytes();
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream((int) (((double) bytes.length) * 0.67d));
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < bytes.length && (b = bytes[i3]) != 61; i3++) {
                    try {
                        int i4 = e61.a.b[b];
                        int i5 = i % 4;
                        if (i5 == 0) {
                            i2 = i4 & 63;
                        } else if (i5 == 1) {
                            byteArrayOutputStream2.write((i2 << 2) + ((i4 >> 4) & 3));
                            i2 = i4 & 15;
                        } else if (i5 == 2) {
                            byteArrayOutputStream2.write((i2 << 4) + ((i4 >> 2) & 15));
                            i2 = i4 & 3;
                        } else if (i5 == 3) {
                            byteArrayOutputStream2.write((i2 << 6) + (i4 & 63));
                            i2 = 0;
                        }
                        i++;
                    } catch (Throwable th) {
                        th = th;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                byteArray = byteArrayOutputStream2.toByteArray();
                try {
                    byteArrayOutputStream2.close();
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return new String(cipher.doFinal(byteArray));
    }

    public static String i(Application application, String str) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-542918472") ? (String) iSurgeon.surgeon$dispatch("-542918472", new Object[]{application, str}) : android.taobao.windvane.embed.a.c("$token1$", je.a.a(str, e(application)));
    }
}
