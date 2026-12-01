package u7;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.LinkedHashMap;
import ke.i;
import kotlin.Result;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f16443a;

    public e(String str) {
        this.f16443a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = this.f16443a;
            if (str == null) {
                str = CodeInputView.EMPTY_TEXT;
            }
            linkedHashMap.put("error", str);
            i.t("InitFontTak", "TypeFace_HOOK_ERROR", linkedHashMap);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
