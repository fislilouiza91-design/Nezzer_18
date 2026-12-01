package com.aliexpress.android.aeaicart.usecase;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final z a = new z();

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
    public final void a(@NotNull AEApp aEApp) {
        EmptyList emptyList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "411189685")) {
            iSurgeon.surgeon$dispatch("411189685", new Object[]{this, aEApp});
            return;
        }
        kotlin.jvm.internal.i.f(aEApp, "context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1641623459")) {
            emptyList = (List) iSurgeon2.surgeon$dispatch("1641623459", new Object[]{this, aEApp});
        } else {
            SharedPreferences sharedPreferences = aEApp.getSharedPreferences("simple_cart", 0);
            String str = InitSecurityBridge.BLANK_STRING;
            String string = sharedPreferences.getString("imgList", InitSecurityBridge.BLANK_STRING);
            if (string != null) {
                str = string;
            }
            if (str.length() == 0) {
                emptyList = EmptyList.INSTANCE;
            } else {
                List listM = kotlin.text.w.M(str, new String[]{","}, 0, 6);
                EmptyList arrayList = new ArrayList();
                for (Object obj : listM) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                emptyList = arrayList;
            }
        }
        if (emptyList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : (Iterable) emptyList) {
            if (str2.length() > 0) {
                arrayList2.add(RequestParams.p().O0(str2).N0(PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST).d0(false));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        te.g.n().w(aEApp, arrayList2);
    }

    public final void b(@NotNull Context context, @NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "729640222")) {
            iSurgeon.surgeon$dispatch("729640222", new Object[]{this, context, arrayList});
            return;
        }
        kotlin.jvm.internal.i.f(arrayList, "imgList");
        if (fu.a.a.a()) {
            context.getSharedPreferences("simple_cart", 0).edit().putString("imgList", kotlin.collections.y.N(arrayList, ",", (String) null, (String) null, (kv1.l) null, 62)).apply();
        }
    }
}
