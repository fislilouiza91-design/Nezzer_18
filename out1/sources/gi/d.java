package gi;

import android.content.Context;
import android.text.TextUtils;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.concurrent.ConcurrentHashMap;
import ph.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f13622a;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f13622a = concurrentHashMap;
        qh.a.a().getClass();
        concurrentHashMap.put("sdk-version", "6.5.11.9");
    }

    public static ConcurrentHashMap a() {
        Object objB;
        Object objA;
        Context context = fh.c.E.f13359b;
        ConcurrentHashMap concurrentHashMap = f13622a;
        if (context != null) {
            if (!concurrentHashMap.containsKey("pt")) {
                String strB = b(context, "package_type");
                if (TextUtils.isEmpty(strB)) {
                    concurrentHashMap.put("pt", CodeInputView.EMPTY_TEXT);
                } else {
                    concurrentHashMap.put("pt", strB);
                }
            }
            if (!concurrentHashMap.containsKey("pid")) {
                String strB2 = b(context, "project_id");
                if (TextUtils.isEmpty(strB2)) {
                    concurrentHashMap.put("pid", CodeInputView.EMPTY_TEXT);
                } else {
                    concurrentHashMap.put("pid", strB2);
                }
            }
            if (!concurrentHashMap.containsKey("bid")) {
                String strB3 = b(context, "build_id");
                if (TextUtils.isEmpty(strB3)) {
                    concurrentHashMap.put("bid", CodeInputView.EMPTY_TEXT);
                } else {
                    concurrentHashMap.put("bid", strB3);
                }
            }
            if (!concurrentHashMap.containsKey("bv")) {
                String strB4 = b(context, "base_version");
                if (TextUtils.isEmpty(strB4)) {
                    concurrentHashMap.put("bv", CodeInputView.EMPTY_TEXT);
                } else {
                    concurrentHashMap.put("bv", strB4);
                }
            }
        }
        String str = null;
        try {
            try {
                objB = k.b(Class.forName("com.taobao.updatecenter.hotpatch.HotPatchManager"));
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            objB = null;
        }
        if (objB != null && (objA = k.a(objB, "getPatchSuccessedVersion")) != null) {
            str = objA + CodeInputView.EMPTY_TEXT;
        }
        if (TextUtils.isEmpty(str)) {
            concurrentHashMap.put("hv", CodeInputView.EMPTY_TEXT);
        } else {
            concurrentHashMap.put("hv", str);
        }
        if (!concurrentHashMap.containsKey("sdk-version")) {
            qh.a.a().getClass();
            concurrentHashMap.put("sdk-version", "6.5.11.9");
        }
        return concurrentHashMap;
    }

    public static String b(Context context, String str) {
        int identifier = 0;
        if (context == null) {
            return null;
        }
        try {
            identifier = context.getResources().getIdentifier(str, Constants.DefType.DEF_TYPE_STRING, context.getPackageName());
        } catch (Throwable th2) {
            ph.e.m("SdkMeta", "getString Id error", th2);
        }
        if (identifier != 0) {
            return context.getString(identifier);
        }
        return null;
    }
}
