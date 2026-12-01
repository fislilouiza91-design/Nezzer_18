package tf;

import android.content.Context;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpresshd.ahe.AHETapSettingsAuthBarEventHandler;
import com.alibaba.aliexpresshd.push.pojo.SubscribeDeliveryInfo;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.translationpanel.i;
import d5.c;
import d5.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.collections.y;
import kotlin.jvm.internal.Ref;
import kotlin.l;
import o6.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final x0 f16137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public WeakReference<Context> f16138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public AHETemplateItem f16139c;

    /* JADX INFO: renamed from: tf.a$a, reason: collision with other inner class name */
    public static final class C0197a implements g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ref.ObjectRef<FrameLayout> f16140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f16141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ JSONObject f16142c;

        public C0197a(Ref.ObjectRef<FrameLayout> objectRef, a aVar, JSONObject jSONObject) {
            this.f16140a = objectRef;
            this.f16141b = aVar;
            this.f16142c = jSONObject;
        }

        @Override // d5.g
        public final void onNotificationListener(@Nullable c cVar) {
            AHETemplateItem aHETemplateItem;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1965323150")) {
                iSurgeon.surgeon$dispatch("1965323150", new Object[]{this, cVar});
                return;
            }
            Ref.ObjectRef<FrameLayout> objectRef = this.f16140a;
            a aVar = this.f16141b;
            JSONObject jSONObject = this.f16142c;
            try {
                ArrayList arrayList = cVar.f12778a;
                if (arrayList != null && !arrayList.isEmpty()) {
                    l lVar = null;
                    if (arrayList != null && (aHETemplateItem = (AHETemplateItem) y.G(arrayList)) != null) {
                        objectRef.element = aVar.d(aHETemplateItem, jSONObject);
                        lVar = l.a;
                    }
                    Result.constructor-impl(lVar);
                }
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    public a() {
        x0 x0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1999261828")) {
            x0Var = (x0) iSurgeon.surgeon$dispatch("1999261828", new Object[]{this});
        } else {
            x0 x0Var2 = new x0(i.a("ae_push", true));
            x0Var2.n(AHETapSettingsAuthBarEventHandler.AHE_EVENT_TAPSETTINGSAUTHBAR, new AHETapSettingsAuthBarEventHandler());
            x0Var = x0Var2;
        }
        this.f16137a = x0Var;
    }

    @Nullable
    public final FrameLayout a(@Nullable JSONObject jSONObject) {
        AHETemplateItem aHETemplateItem;
        x0 x0Var = this.f16137a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1787144560")) {
            return (FrameLayout) iSurgeon.surgeon$dispatch("1787144560", new Object[]{this, jSONObject});
        }
        if (jSONObject == null || jSONObject.isEmpty() || (aHETemplateItem = this.f16139c) == null) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
            if (aHETemplateItemF == null || aHETemplateItem.version > aHETemplateItemF.version) {
                x0Var.o(new C0197a(objectRef, this, jSONObject));
                x0Var.e(q.b(aHETemplateItem));
            } else {
                objectRef.element = d(aHETemplateItemF, jSONObject);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
        return (FrameLayout) objectRef.element;
    }

    public final void b(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "802603322")) {
            iSurgeon.surgeon$dispatch("802603322", new Object[]{this, context});
        } else {
            kotlin.jvm.internal.i.f(context, "context");
            this.f16138b = new WeakReference<>(context);
        }
    }

    public final void c(@Nullable SubscribeDeliveryInfo.TemplateInfo templateInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42389576")) {
            iSurgeon.surgeon$dispatch("-42389576", new Object[]{this, templateInfo});
            return;
        }
        if (templateInfo == null) {
            return;
        }
        try {
            String str = templateInfo.name;
            String str2 = templateInfo.version;
            String str3 = templateInfo.url;
            if (str != null && str.length() != 0 && str3 != null && str3.length() != 0 && str2 != null && str2.length() != 0) {
                AHETemplateItem aHETemplateItem = new AHETemplateItem();
                aHETemplateItem.version = Long.parseLong(str2);
                aHETemplateItem.name = str;
                aHETemplateItem.templateUrl = str3;
                this.f16139c = aHETemplateItem;
                Result.constructor-impl(l.a);
            }
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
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
    public final FrameLayout d(AHETemplateItem aHETemplateItem, JSONObject jSONObject) {
        AHERootView aHERootView;
        x0 x0Var = this.f16137a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-364297528")) {
            return (FrameLayout) iSurgeon.surgeon$dispatch("-364297528", new Object[]{this, aHETemplateItem, jSONObject});
        }
        WeakReference<Context> weakReference = this.f16138b;
        Context context = weakReference == null ? null : weakReference.get();
        if (context != null && jSONObject != null && !jSONObject.isEmpty()) {
            FrameLayout frameLayout = new FrameLayout(context);
            try {
                f0<AHERootView> f0VarK = x0Var.k(context, aHETemplateItem);
                AHERootView aHERootView2 = f0VarK == null ? null : f0VarK.f5124a;
                if (aHERootView2 != null) {
                    aHERootView = aHERootView2;
                } else {
                    f0<AHERootView> f0VarD = x0Var.d(context, frameLayout, aHETemplateItem);
                    if (f0VarD == null) {
                        aHERootView = null;
                    } else {
                        aHERootView2 = f0VarD.f5124a;
                        aHERootView = aHERootView2;
                    }
                }
                if (aHERootView != null) {
                    frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                    frameLayout.addView(aHERootView);
                    Result.constructor-impl(this.f16137a.s(context, jSONObject, aHERootView, 0, new AHERenderOptions.a().k(d.f()).c(d.e()).a()));
                    return frameLayout;
                }
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
                return frameLayout;
            }
        }
        return null;
    }
}
