package xh;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f16916a = Pattern.compile("\\$\\$.*?\\$\\$");

    public static String a(Uri uri, String str) {
        String strReplaceAll;
        if (TextUtils.isEmpty(str)) {
            return CodeInputView.EMPTY_TEXT;
        }
        String string = uri.toString();
        HashMap map = zh.a.f17472a;
        if (TextUtils.isEmpty(str)) {
            strReplaceAll = str;
        } else {
            HashMap map2 = zh.a.f17472a;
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
        Matcher matcher = f16916a.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group();
            String queryParameter = uri.getQueryParameter(strGroup.replaceAll("\\$\\$", CodeInputView.EMPTY_TEXT));
            if (TextUtils.isEmpty(queryParameter)) {
                queryParameter = CodeInputView.EMPTY_TEXT;
            }
            str = str.replaceAll(strGroup.replace("$", "\\$"), queryParameter);
        }
        return str;
    }
}
