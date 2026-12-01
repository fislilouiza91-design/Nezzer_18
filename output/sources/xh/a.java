package xh;

import android.net.Uri;
import android.text.TextUtils;
import com.aliexpress.module.navigation.service.pojo.WeexUrlConvertRule;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f73017a = Pattern.compile("\\$\\$.*?\\$\\$");

    public static String a(Uri uri, String str) {
        String strReplaceAll;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String string = uri.toString();
        HashMap map = zh.a.f75369a;
        if (TextUtils.isEmpty(str)) {
            strReplaceAll = str;
        } else {
            HashMap map2 = zh.a.f75369a;
            strReplaceAll = str;
            for (String str2 : map2.keySet()) {
                if (strReplaceAll.indexOf(str2) != -1) {
                    strReplaceAll = strReplaceAll.replaceAll("\\$\\$org_url\\$\\$", ((zh.b) map2.get(str2)).a(string));
                }
            }
        }
        if (!TextUtils.isEmpty(str) && !str.equalsIgnoreCase(strReplaceAll)) {
            str = strReplaceAll;
        }
        Matcher matcher = f73017a.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group();
            String queryParameter = uri.getQueryParameter(strGroup.replaceAll("\\$\\$", ""));
            if (TextUtils.isEmpty(queryParameter)) {
                queryParameter = "";
            }
            str = str.replaceAll(strGroup.replace(WeexUrlConvertRule.KEY_QUERY_PATH_VALUE, "\\$"), queryParameter);
        }
        return str;
    }
}
