package ur;

import android.net.Uri;
import android.text.TextUtils;
import anetwork.channel.entity.j;
import anetwork.channel.h;
import anetwork.channel.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nRobustDegradableNetwork.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RobustDegradableNetwork.kt\ncom/aliexpress/adc/ssr/net/RobustDegradableNetwork\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,117:1\n215#2,2:118\n*S KotlinDebug\n*F\n+ 1 RobustDegradableNetwork.kt\ncom/aliexpress/adc/ssr/net/RobustDegradableNetwork\n*L\n34#1:118,2\n*E\n"})
public final class g extends y3.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a implements g0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final k a;

        @Nullable
        public final Object b;

        @NotNull
        public final g0.c c;

        @NotNull
        public final AtomicBoolean d;

        @NotNull
        public String e;

        public a(@NotNull k kVar, @Nullable Object obj, @NotNull g0.c cVar) {
            i.f(kVar, "request");
            this.a = kVar;
            this.b = obj;
            this.c = cVar;
            this.d = new AtomicBoolean(false);
            this.e = InitSecurityBridge.BLANK_STRING;
        }

        public final boolean a(int i, String str) {
            boolean zBooleanValue;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-389352762")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-389352762", new Object[]{this, Integer.valueOf(i), str})).booleanValue();
            }
            if (!TextUtils.isEmpty(str)) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1257326846")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1257326846", new Object[]{this, Integer.valueOf(i)})).booleanValue();
                } else {
                    zBooleanValue = 300 <= i && i < 400 && i != 304;
                }
                if (zBooleanValue) {
                    return true;
                }
            }
            return false;
        }

        public final void onDataReceived(@Nullable h hVar, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2053356665")) {
                iSurgeon.surgeon$dispatch("-2053356665", new Object[]{this, hVar, obj});
            } else {
                if (this.d.get()) {
                    return;
                }
                this.c.onDataReceived(hVar, obj);
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void onFinished(@Nullable anetwork.channel.g gVar, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1024995660")) {
                iSurgeon.surgeon$dispatch("-1024995660", new Object[]{this, gVar, obj});
                return;
            }
            boolean z = this.d.get();
            g0.c cVar = this.c;
            if (!z) {
                cVar.onFinished(gVar, obj);
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "842948284");
            k kVar = this.a;
            Object obj2 = this.b;
            if (zSupport) {
                iSurgeon2.surgeon$dispatch("842948284", new Object[]{this, kVar, obj2, null, cVar});
                return;
            }
            y3.a aVar = new y3.a(com.aidc.immortal.a.a, 1);
            j jVar = new j(this.e);
            jVar.c = kVar.getHeaders();
            aVar.a(jVar, obj2, cVar);
        }

        public final boolean onResponseCode(int i, @Nullable Map<String, List<String>> map, @Nullable Object obj) {
            boolean zA;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "469567570")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("469567570", new Object[]{this, Integer.valueOf(i), map, obj})).booleanValue();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1394654299")) {
                zA = ((Boolean) iSurgeon2.surgeon$dispatch("1394654299", new Object[]{this, map, Integer.valueOf(i)})).booleanValue();
            } else {
                try {
                    String strC = u3.h.c("Location", map);
                    String string = Uri.parse(strC).toString();
                    i.e(string, "parse(location).toString()");
                    this.e = string;
                    zA = a(i, strC);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                    zA = false;
                }
            }
            this.d.set(zA);
            if (zA) {
                return false;
            }
            return this.c.onResponseCode(i, map, obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull AEApp aEApp) {
        super(aEApp, 1);
        i.f(aEApp, "context");
    }

    @NotNull
    public final Future a(@Nullable k kVar, @Nullable Object obj, @Nullable anetwork.channel.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757340311")) {
            return (Future) iSurgeon.surgeon$dispatch("757340311", new Object[]{this, kVar, obj, null, iVar});
        }
        for (Map.Entry<String, String> entry : c.a.b(kVar != null ? kVar.j() : null).entrySet()) {
            if (kVar != null) {
                kVar.addHeader(entry.getKey(), entry.getValue());
            }
        }
        return (!(iVar instanceof g0.c) || kVar == null) ? super/*anetwork.channel.aidl.adapter.b*/.a(kVar, obj, iVar) : super/*anetwork.channel.aidl.adapter.b*/.a(kVar, obj, new a(kVar, obj, (g0.c) iVar));
    }
}
