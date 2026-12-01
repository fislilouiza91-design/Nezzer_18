package ci;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.m;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    public static String a(@NonNull String str, @NonNull Map map) {
        List list = (List) map.get(str);
        if (list == null || list.isEmpty()) {
            return CodeInputView.EMPTY_TEXT;
        }
        String strValueOf = String.valueOf(list.get(0));
        return m.b(strValueOf) ? strValueOf : CodeInputView.EMPTY_TEXT;
    }

    public static String b(@Nullable Object obj) {
        if (obj == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        return obj instanceof String ? obj.toString() : JSON.toJSONString(obj);
    }
}
