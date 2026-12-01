package u1;

import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f16311a = 0;

    @RequiresApi(JSONToken.COLON)
    public static class a {
        @DoNotInline
        public static int a(Locale locale) {
            return TextUtils.getLayoutDirectionFromLocale(locale);
        }
    }

    static {
        new Locale(CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT);
    }
}
