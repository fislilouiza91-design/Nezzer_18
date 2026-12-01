package bl;

import android.content.Context;
import android.content.res.Resources;
import cl.e;
import com.ahe.jscore.sdk.render.common.Constants;
import com.google.android.play.core.splitinstall.internal.i0;
import fl.f;
import fl.g;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f5961m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f5962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f5965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f5968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f5969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f5970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f5971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f5972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f5973l;

    static {
        b bVar = new b();
        bVar.f5962a = null;
        bVar.f5963b = null;
        bVar.f5964c = null;
        bVar.f5965d = null;
        bVar.f5966e = null;
        bVar.f5967f = null;
        bVar.f5968g = null;
        bVar.f5969h = null;
        bVar.f5970i = null;
        bVar.f5971j = null;
        bVar.f5972k = null;
        bVar.f5973l = null;
        f5961m = bVar;
    }

    public final void a(Context context, String str, String str2, String str3, String str4, String str5) {
        String string;
        this.f5962a = context;
        this.f5963b = str;
        this.f5964c = str2;
        this.f5965d = str3;
        this.f5966e = str4;
        this.f5967f = str5;
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("build_id", Constants.DefType.DEF_TYPE_STRING, context.getPackageName());
        if (identifier > 0) {
            try {
                string = resources.getString(identifier);
            } catch (Exception e12) {
                e12.getMessage();
                string = "unknown";
            }
        } else {
            string = "unknown";
        }
        this.f5970i = string;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
    public final Boolean b(String str, long j12, String str2, int i12, String str3, String str4, String str5, Map map) {
        boolean zA;
        if (!((this.f5963b == null || this.f5965d == null || this.f5964c == null || this.f5962a == null) ? Boolean.FALSE : Boolean.TRUE).booleanValue()) {
            return Boolean.FALSE;
        }
        if (str == null && (str = this.f5968g) == null) {
            str = "h-adashx.ut.taobao.com";
        }
        String str6 = this.f5964c;
        Context context = this.f5962a;
        fl.a aVar = g.f52884a;
        try {
            String strC = f.c(str6, j12, str2, i12, str3, str4, str5, map);
            if (i0.d(strC)) {
                zA = false;
            } else if (i12 == 61006 || i12 == 1 || e.a.f6799a.f6797d) {
                zA = g.a(context, str6, str, strC, i12);
            } else {
                String str7 = i12 + str2;
                float fNextFloat = hl.f.f55064a.nextFloat();
                Float f12 = (Float) cl.a.C0089a.f6780a.f6779a.get(str7);
                if (fNextFloat < (f12 != null ? Math.min(f12.floatValue(), 1.0f) : 1.0f)) {
                    zA = g.f52884a.b(context, str6, str, strC, i12);
                } else {
                    zA = false;
                }
            }
        } catch (Throwable unused) {
        }
        return Boolean.valueOf(zA);
    }
}
