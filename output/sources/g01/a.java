package g01;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.form.component.utils.CompErrorType;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CompErrorType f53268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f53269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f53270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f53271d;

    public a(@NotNull CompErrorType errorType, @NotNull String errorCode, @NotNull String str, @Nullable String str2) {
        kotlin.jvm.internal.i.f(errorType, "errorType");
        kotlin.jvm.internal.i.f(errorCode, "errorCode");
        this.f53268a = errorType;
        this.f53269b = errorCode;
        this.f53270c = str;
        this.f53271d = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "177237317") ? (String) iSurgeon.surgeon$dispatch("177237317", new Object[]{this}) : this.f53269b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-384855265") ? (String) iSurgeon.surgeon$dispatch("-384855265", new Object[]{this}) : this.f53270c;
    }

    @NotNull
    public final CompErrorType c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-347399070") ? (CompErrorType) iSurgeon.surgeon$dispatch("-347399070", new Object[]{this}) : this.f53268a;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-883038481") ? (String) iSurgeon.surgeon$dispatch("-883038481", new Object[]{this}) : this.f53271d;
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
    @NotNull
    public final JSONObject e(@Nullable LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1527435068")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1527435068", new Object[]{this, linkedHashMap});
        }
        JSONObject jSONObject = new JSONObject();
        if (linkedHashMap != null) {
            try {
                for (String str : linkedHashMap.keySet()) {
                    jSONObject.put(str, linkedHashMap.get(str));
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                return jSONObject;
            }
        }
        jSONObject.put("errorCode", this.f53269b);
        jSONObject.put("errorMsg", this.f53270c);
        jSONObject.put("userInput", this.f53271d);
        return jSONObject;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2100141765")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2100141765", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (!kotlin.jvm.internal.i.a(this.f53268a, aVar.f53268a) || !kotlin.jvm.internal.i.a(this.f53269b, aVar.f53269b) || !kotlin.jvm.internal.i.a(this.f53270c, aVar.f53270c) || !kotlin.jvm.internal.i.a(this.f53271d, aVar.f53271d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "763767538")) {
            return ((Integer) iSurgeon.surgeon$dispatch("763767538", new Object[]{this})).intValue();
        }
        CompErrorType compErrorType = this.f53268a;
        int iHashCode = (compErrorType != null ? compErrorType.hashCode() : 0) * 31;
        String str = this.f53269b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f53270c;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f53271d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "431790930")) {
            return (String) iSurgeon.surgeon$dispatch("431790930", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CompErrorInfo(errorType=");
        sb2.append(this.f53268a);
        sb2.append(", errorCode=");
        sb2.append(this.f53269b);
        sb2.append(", errorMsg=");
        sb2.append(this.f53270c);
        sb2.append(", userInput=");
        return a0.b(sb2, this.f53271d, ")");
    }
}
