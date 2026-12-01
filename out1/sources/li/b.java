package li;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f14612a;

    public b(Context context) {
        String[] strArrSplit;
        if (context == null) {
            return;
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 1152).metaData;
            Set<String> setKeySet = bundle.keySet();
            ArrayList<String> arrayList = new ArrayList();
            arrayList.addAll(setKeySet);
            Collections.sort(arrayList);
            for (String str : arrayList) {
                if (str != null && (strArrSplit = str.split(":")) != null && strArrSplit.length >= 2 && "$classPath".equals(strArrSplit[0])) {
                    String str2 = strArrSplit[1];
                    String string = bundle.getString(str);
                    if (TextUtils.isEmpty(string) && strArrSplit.length >= 3) {
                        string = strArrSplit[2];
                    }
                    if (!TextUtils.isEmpty(string)) {
                        c.f14613a.put(str2, string.replace("$classPath:", CodeInputView.EMPTY_TEXT));
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
