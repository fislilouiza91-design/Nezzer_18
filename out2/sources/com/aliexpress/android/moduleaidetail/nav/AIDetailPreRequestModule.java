package com.aliexpress.android.moduleaidetail.nav;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.viewmodel.d;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q60.e;
import wd0.c;
import y50.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/nav/AIDetailPreRequestModule;", "Lcom/alibaba/droid/ripper/a;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "Lkotlin/l;", "startPreRequest", "(Ljava/lang/String;)V", "Ly50/i;", "parseRouteParamsFromUrl", "(Ljava/lang/String;)Ly50/i;", "Landroid/app/Application;", "application", "Lcom/alibaba/droid/ripper/e;", "context", InitSecurityBridge.BLANK_STRING, "onLoad", "(Landroid/app/Application;Lcom/alibaba/droid/ripper/e;)Z", "Lq60/e;", "preRequestUseCase", "Lq60/e;", "Lcom/aliexpress/android/moduleaidetail/viewmodel/d;", "clientCache", "Lcom/aliexpress/android/moduleaidetail/viewmodel/d;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AIDetailPreRequestModule extends com.alibaba.droid.ripper.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final e preRequestUseCase = new e();

    @NotNull
    private final d clientCache = new d();

    public static final class a implements c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // wd0.c
        @Nullable
        public final String a(@NotNull String str, @NotNull Context context, @Nullable h hVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1652804595")) {
                return (String) iSurgeon.surgeon$dispatch("-1652804595", new Object[]{this, context, hVar, str});
            }
            i.f(context, "context");
            i.f(str, DialogData.ActionBtn.ACTION_URL);
            try {
                AIDetailPreRequestModule.this.startPreRequest(str);
                Result.constructor-impl(l.a);
                return null;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return null;
            }
        }
    }

    private final y50.i parseRouteParamsFromUrl(String url) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1215338417")) {
            return (y50.i) iSurgeon.surgeon$dispatch("-1215338417", new Object[]{this, url});
        }
        String str = null;
        if (!t.t(url, "http", false)) {
            return null;
        }
        try {
            obj = Result.constructor-impl(Uri.parse(url));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Uri uri = (Uri) obj;
        if (uri == null) {
            return null;
        }
        String strC = f.a.c(url, z.a.J0());
        if (strC == null) {
            strC = uri.getQueryParameter("productId");
        }
        String str2 = strC;
        String queryParameter = uri.getQueryParameter("source");
        String queryParameter2 = uri.getQueryParameter("sourceType");
        String queryParameter3 = uri.getQueryParameter("spm");
        String queryParameter4 = uri.getQueryParameter("channel");
        String queryParameter5 = uri.getQueryParameter("promotionId");
        String queryParameter6 = uri.getQueryParameter("sourcePageFrom");
        String queryParameter7 = uri.getQueryParameter("pdp_ext_f");
        String queryParameter8 = uri.getQueryParameter("pdp_npi");
        if (queryParameter8 != null) {
            try {
                obj2 = Result.constructor-impl(URLDecoder.decode(queryParameter8, "UTF-8"));
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(g.a(th2));
            }
            Object obj3 = queryParameter8;
            if (!Result.isFailure-impl(obj2)) {
                obj3 = obj2;
            }
            str = (String) obj3;
        }
        return new y50.i(url, str2, queryParameter, queryParameter2, queryParameter3, queryParameter4, queryParameter5, (String) null, (String) null, (String) null, (String) null, (String) null, queryParameter6, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, str, (String) null, queryParameter7, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, uri.getQueryParameter("_launchTID"), (String) null, uri.getQueryParameter("queryParam"), -10489984, 23068671);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.moduleaidetail.nav.AIDetailPreRequestModule$startPreRequest$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void startPreRequest(String url) {
        String strJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-103516423")) {
            iSurgeon.surgeon$dispatch("-103516423", new Object[]{this, url});
            return;
        }
        y50.i routeParamsFromUrl = parseRouteParamsFromUrl(url);
        if (routeParamsFromUrl == null || (strJ = routeParamsFromUrl.J()) == null || strJ.length() == 0) {
            return;
        }
        this.preRequestUseCase.a(new p<String, y50.i, l>() { // from class: com.aliexpress.android.moduleaidetail.nav.AIDetailPreRequestModule.startPreRequest.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (y50.i) obj2);
                return l.a;
            }

            public final void invoke(@NotNull String str, @NotNull y50.i iVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-314168865")) {
                    iSurgeon2.surgeon$dispatch("-314168865", new Object[]{this, str, iVar});
                    return;
                }
                i.f(str, "rawData");
                i.f(iVar, "params");
                d dVar = AIDetailPreRequestModule.this.clientCache;
                String strJ2 = iVar.J();
                if (strJ2 == null) {
                    strJ2 = InitSecurityBridge.BLANK_STRING;
                }
                dVar.l(str, strJ2, iVar.i());
            }
        }, routeParamsFromUrl);
    }

    public boolean onLoad(@NotNull Application application, @NotNull com.alibaba.droid.ripper.e context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "299655808")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("299655808", new Object[]{this, application, context})).booleanValue();
        }
        i.f(application, "application");
        i.f(context, "context");
        wd0.d.a(new a());
        return false;
    }
}
