package bl;

import android.content.Context;
import android.content.res.Resources;
import cl.e;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.ahe.jscore.sdk.render.common.Constants;
import com.google.android.play.core.splitinstall.internal.i0;
import fl.f;
import fl.g;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f4557m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f4558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f4565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4567j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f4568k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f4569l;

    static {
        b bVar = new b();
        bVar.f4558a = null;
        bVar.f4559b = null;
        bVar.f4560c = null;
        bVar.f4561d = null;
        bVar.f4562e = null;
        bVar.f4563f = null;
        bVar.f4564g = null;
        bVar.f4565h = null;
        bVar.f4566i = null;
        bVar.f4567j = null;
        bVar.f4568k = null;
        bVar.f4569l = null;
        f4557m = bVar;
    }

    public final void a(Context context, String str, String str2, String str3, String str4, String str5) {
        String string;
        this.f4558a = context;
        this.f4559b = str;
        this.f4560c = str2;
        this.f4561d = str3;
        this.f4562e = str4;
        this.f4563f = str5;
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("build_id", Constants.DefType.DEF_TYPE_STRING, context.getPackageName());
        if (identifier > 0) {
            try {
                string = resources.getString(identifier);
            } catch (Exception e10) {
                e10.getMessage();
                string = AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
            }
        } else {
            string = AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
        }
        this.f4566i = string;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
    public final Boolean b(String str, long j10, String str2, int i10, String str3, String str4, String str5, Map map) {
        boolean zA;
        if (!((this.f4559b == null || this.f4561d == null || this.f4560c == null || this.f4558a == null) ? Boolean.FALSE : Boolean.TRUE).booleanValue()) {
            return Boolean.FALSE;
        }
        if (str == null && (str = this.f4564g) == null) {
            str = "h-adashx.ut.taobao.com";
        }
        String str6 = this.f4560c;
        Context context = this.f4558a;
        fl.a aVar = g.f13409a;
        try {
            String strC = f.c(str6, j10, str2, i10, str3, str4, str5, map);
            if (i0.d(strC)) {
                zA = false;
            } else if (i10 == 61006 || i10 == 1 || e.a.f4763a.f4761d) {
                zA = g.a(context, str6, str, strC, i10);
            } else {
                String str7 = i10 + str2;
                float fNextFloat = hl.f.f13841a.nextFloat();
                Float f10 = (Float) cl.a.C0050a.f4744a.f4743a.get(str7);
                if (fNextFloat < (f10 != null ? Math.min(f10.floatValue(), 1.0f) : 1.0f)) {
                    zA = g.f13409a.b(context, str6, str, strC, i10);
                } else {
                    zA = false;
                }
            }
        } catch (Throwable unused) {
        }
        return Boolean.valueOf(zA);
    }
}
