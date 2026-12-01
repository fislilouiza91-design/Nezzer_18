package xh;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.orange.OrangeConfig;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f16917a = new JSONObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ab0.c f16918b;

    public static final class a implements zg0.d {
        public a() {
        }

        public final void onConfigUpdate(String str) {
            if (str != null) {
                b bVar = b.this;
                bVar.a(str);
                ab0.c cVar = bVar.f16918b;
                if (cVar != null) {
                    cVar.putString("weex_prefetch_data", str);
                }
            }
        }
    }

    public final void a(String str) {
        try {
            synchronized (this.f16917a) {
                JSONObject object = JSON.parseObject(str);
                if (object != null) {
                    this.f16917a.clear();
                    this.f16917a.putAll(object);
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Override // xh.c
    public final void init(@NotNull Context context) {
        ab0.c cVar;
        try {
            ab0.c cVar2 = new ab0.c(context, "weex_prefetch_data_sp");
            this.f16918b = cVar2;
            String string = cVar2.getString("weex_prefetch_data", CodeInputView.EMPTY_TEXT);
            if (string == null || TextUtils.isEmpty(string)) {
                if (string == null || TextUtils.isEmpty(string)) {
                    string = OrangeConfig.getInstance().getCustomConfig("weex_prefetch_data", (String) null);
                }
                if (!TextUtils.isEmpty(string) && (cVar = this.f16918b) != null) {
                    cVar.putString("weex_prefetch_data", string);
                }
            }
            if (string != null && !TextUtils.isEmpty(string)) {
                a(string);
            }
            Result.constructor-impl(c.a.a("weex_prefetch_data", new a()));
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
