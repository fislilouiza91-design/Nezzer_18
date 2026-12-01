package com.aliexpress.adc.adapter.handler;

import android.net.Uri;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.adapter.inject.pojo.InjectFilterRequest;
import com.aliexpress.adc.adapter.inject.pojo.InjectFilterResult;
import com.aliexpress.adc.cache.i;
import com.aliexpress.adc.cache.pojo.ResourceItem;
import com.aliexpress.adc.cache.pojo.WebResourceRequestBean;
import ir.g;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.e;
import kotlin.f;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ResourceRequestHandlerImpl implements g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public final e a = f.b(new kv1.a<i>() { // from class: com.aliexpress.adc.adapter.handler.ResourceRequestHandlerImpl$resourceRequestManager$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final i m0invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1243915407") ? (i) iSurgeon.surgeon$dispatch("-1243915407", new Object[]{this}) : new i();
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final InjectFilterResult a(@Nullable View view, @NotNull Uri uri) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1469088952")) {
                return (InjectFilterResult) iSurgeon.surgeon$dispatch("-1469088952", new Object[]{this, view, uri});
            }
            if (view != null) {
                String string = uri.toString();
                kotlin.jvm.internal.i.e(string, "uri.toString()");
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1731537312") ? ((Boolean) iSurgeon2.surgeon$dispatch("1731537312", new Object[]{this, string})).booleanValue() : t.l(string, "js", false)) {
                    try {
                        return qp.a.a.b(view, new InjectFilterRequest(uri));
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                        return null;
                    }
                }
            }
            return null;
        }
    }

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
    @Override // ir.g
    @Nullable
    public final as.f a(@NotNull View view, @NotNull as.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-159034909")) {
            return (as.f) iSurgeon.surgeon$dispatch("-159034909", new Object[]{this, view, eVar});
        }
        kotlin.jvm.internal.i.f(view, "view");
        kotlin.jvm.internal.i.f(eVar, "request");
        String string = eVar.getUrl().toString();
        kotlin.jvm.internal.i.e(string, "request.url.toString()");
        a aVar = b;
        Uri url = eVar.getUrl();
        kotlin.jvm.internal.i.e(url, "request.url");
        InjectFilterResult injectFilterResultA = aVar.a(view, url);
        if (injectFilterResultA != null) {
            injectFilterResultA.printFilterInfo(string);
        }
        if (injectFilterResultA != null && !injectFilterResultA.notHitAnyInject()) {
            if (injectFilterResultA.isFullHitInject()) {
                return fs.f.a.b(string, ";", EmptyList.INSTANCE, true);
            }
            if (w.u(string, "feloader", false) && (view instanceof as.g) && er.a.a.I(((as.g) view).getUrl())) {
                return null;
            }
            String urlAfterInject = injectFilterResultA.getUrlAfterInject();
            if (urlAfterInject != null) {
                string = urlAfterInject;
            }
        }
        WebResourceRequestBean webResourceRequestBean = new WebResourceRequestBean(string, eVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        ResourceItem resourceItemA = (InstrumentAPI.support(iSurgeon2, "1970183335") ? (i) iSurgeon2.surgeon$dispatch("1970183335", new Object[]{this}) : (i) this.a.getValue()).a(webResourceRequestBean);
        if (resourceItemA != null) {
            return resourceItemA.getResourceResponse(string);
        }
        return null;
    }
}
