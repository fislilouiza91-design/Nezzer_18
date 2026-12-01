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
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f16925a = new JSONObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ab0.c f16926b;

    public static final class a implements zg0.d {
        public a() {
        }

        public final void onConfigUpdate(String str) {
            if (str != null) {
                g gVar = g.this;
                gVar.a(str);
                ab0.c cVar = gVar.f16926b;
                if (cVar != null) {
                    cVar.putString("pagebuilder_page_prefetch_config", str);
                }
            }
        }
    }

    public final void a(String str) {
        try {
            synchronized (this.f16925a) {
                JSONObject object = JSON.parseObject(str);
                if (object != null) {
                    this.f16925a.clear();
                    this.f16925a.putAll(object);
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
            ab0.c cVar2 = new ab0.c(context, "ae_pagebuilder_page_prefetch_config_sp");
            this.f16926b = cVar2;
            String string = cVar2.getString("pagebuilder_page_prefetch_config", CodeInputView.EMPTY_TEXT);
            if (string == null || TextUtils.isEmpty(string)) {
                string = ib0.a.c().n("pagebuilder_page_prefetch_config", (String) null);
                if (string == null || TextUtils.isEmpty(string)) {
                    string = OrangeConfig.getInstance().getCustomConfig("pagebuilder_page_prefetch_config", (String) null);
                }
                if (!TextUtils.isEmpty(string) && (cVar = this.f16926b) != null) {
                    cVar.putString("pagebuilder_page_prefetch_config", string);
                }
            }
            if (string != null && !TextUtils.isEmpty(string)) {
                a(string);
            }
            Result.constructor-impl(c.a.a("pagebuilder_page_prefetch_config", new a()));
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
