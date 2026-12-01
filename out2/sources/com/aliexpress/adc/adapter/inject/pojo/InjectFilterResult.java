package com.aliexpress.adc.adapter.inject.pojo;

import aa0.z0;
import android.taobao.windvane.embed.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\rJ\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\rJ\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u000fJJ\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000fJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010'R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010+R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b\u0007\u0010\r\"\u0004\b,\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u000f\"\u0004\b/\u0010\u0014R\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010-\u001a\u0004\b0\u0010\u000f\"\u0004\b1\u0010\u0014¨\u00062"}, d2 = {"Lcom/aliexpress/adc/adapter/inject/pojo/InjectFilterResult;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "success", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "combos", "isPartlyHitInject", "afterInjectUrl", "message", "<init>", "(ZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "isFullHitInject", "()Z", "getUrlAfterInject", "()Ljava/lang/String;", "notHitAnyInject", "origin", "Lkotlin/l;", "printFilterInfo", "(Ljava/lang/String;)V", "component1", "component2", "()Ljava/util/List;", "component3", "component4", "component5", "copy", "(ZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;)Lcom/aliexpress/adc/adapter/inject/pojo/InjectFilterResult;", "toString", InitSecurityBridge.BLANK_STRING, "hashCode", "()I", CyPrCtPickerV2ResultParams.TYPE_OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "setSuccess", "(Z)V", "Ljava/util/List;", "getCombos", "setCombos", "(Ljava/util/List;)V", "setPartlyHitInject", "Ljava/lang/String;", "getAfterInjectUrl", "setAfterInjectUrl", "getMessage", "setMessage", "adc-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class InjectFilterResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String afterInjectUrl;

    @NotNull
    private List<String> combos;
    private boolean isPartlyHitInject;

    @NotNull
    private String message;
    private boolean success;

    public InjectFilterResult(boolean z, @NotNull List<String> list, boolean z2, @Nullable String str, @NotNull String str2) {
        i.f(list, "combos");
        i.f(str2, "message");
        this.success = z;
        this.combos = list;
        this.isPartlyHitInject = z2;
        this.afterInjectUrl = str;
        this.message = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InjectFilterResult copy$default(InjectFilterResult injectFilterResult, boolean z, List list, boolean z2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = injectFilterResult.success;
        }
        if ((i & 2) != 0) {
            list = injectFilterResult.combos;
        }
        if ((i & 4) != 0) {
            z2 = injectFilterResult.isPartlyHitInject;
        }
        if ((i & 8) != 0) {
            str = injectFilterResult.afterInjectUrl;
        }
        if ((i & 16) != 0) {
            str2 = injectFilterResult.message;
        }
        String str3 = str2;
        boolean z3 = z2;
        return injectFilterResult.copy(z, list, z3, str, str3);
    }

    public final boolean component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2059257691") ? ((Boolean) iSurgeon.surgeon$dispatch("-2059257691", new Object[]{this})).booleanValue() : this.success;
    }

    @NotNull
    public final List<String> component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-504134329") ? (List) iSurgeon.surgeon$dispatch("-504134329", new Object[]{this}) : this.combos;
    }

    public final boolean component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2059198109") ? ((Boolean) iSurgeon.surgeon$dispatch("-2059198109", new Object[]{this})).booleanValue() : this.isPartlyHitInject;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1597559458") ? (String) iSurgeon.surgeon$dispatch("1597559458", new Object[]{this}) : this.afterInjectUrl;
    }

    @NotNull
    public final String component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1808910371") ? (String) iSurgeon.surgeon$dispatch("1808910371", new Object[]{this}) : this.message;
    }

    @NotNull
    public final InjectFilterResult copy(boolean success, @NotNull List<String> combos, boolean isPartlyHitInject, @Nullable String afterInjectUrl, @NotNull String message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205783971")) {
            return (InjectFilterResult) iSurgeon.surgeon$dispatch("205783971", new Object[]{this, Boolean.valueOf(success), combos, Boolean.valueOf(isPartlyHitInject), afterInjectUrl, message});
        }
        i.f(combos, "combos");
        i.f(message, "message");
        return new InjectFilterResult(success, combos, isPartlyHitInject, afterInjectUrl, message);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1668789814")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1668789814", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof InjectFilterResult)) {
            return false;
        }
        InjectFilterResult injectFilterResult = (InjectFilterResult) other;
        return this.success == injectFilterResult.success && i.a(this.combos, injectFilterResult.combos) && this.isPartlyHitInject == injectFilterResult.isPartlyHitInject && i.a(this.afterInjectUrl, injectFilterResult.afterInjectUrl) && i.a(this.message, injectFilterResult.message);
    }

    @Nullable
    public final String getAfterInjectUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "297140963") ? (String) iSurgeon.surgeon$dispatch("297140963", new Object[]{this}) : this.afterInjectUrl;
    }

    @NotNull
    public final List<String> getCombos() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1551167885") ? (List) iSurgeon.surgeon$dispatch("1551167885", new Object[]{this}) : this.combos;
    }

    @NotNull
    public final String getMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1628419428") ? (String) iSurgeon.surgeon$dispatch("-1628419428", new Object[]{this}) : this.message;
    }

    public final boolean getSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-501059316") ? ((Boolean) iSurgeon.surgeon$dispatch("-501059316", new Object[]{this})).booleanValue() : this.success;
    }

    @Nullable
    public final String getUrlAfterInject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1881371937") ? (String) iSurgeon.surgeon$dispatch("-1881371937", new Object[]{this}) : this.afterInjectUrl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        ?? r2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "36885997")) {
            return ((Integer) iSurgeon.surgeon$dispatch("36885997", new Object[]{this})).intValue();
        }
        boolean z = this.success;
        if (z) {
            r2 = z;
            r2 = 1;
        }
        r2 = z;
        int iB = a.b(r2 * 31, 31, this.combos);
        boolean z2 = this.isPartlyHitInject;
        int i = (iB + (z2 ? 1 : z2)) * 31;
        String str = this.afterInjectUrl;
        return this.message.hashCode() + ((i + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final boolean isFullHitInject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-373538066") ? ((Boolean) iSurgeon.surgeon$dispatch("-373538066", new Object[]{this})).booleanValue() : this.success;
    }

    public final boolean isPartlyHitInject() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2042533151") ? ((Boolean) iSurgeon.surgeon$dispatch("2042533151", new Object[]{this})).booleanValue() : this.isPartlyHitInject;
    }

    public final boolean notHitAnyInject() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128844004")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2128844004", new Object[]{this})).booleanValue();
        }
        return (this.isPartlyHitInject || this.success) ? false : true;
    }

    public final void printFilterInfo(@NotNull String origin) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1493487476")) {
            iSurgeon.surgeon$dispatch("-1493487476", new Object[]{this, origin});
            return;
        }
        i.f(origin, "origin");
        if (isFullHitInject()) {
            d.A("[upr] isFullHit:" + isFullHitInject() + " , originUrl:" + origin);
            return;
        }
        if (!this.isPartlyHitInject) {
            d.A("[upr] notHitAnyInject , originUrl:".concat(origin));
            return;
        }
        StringBuilder sbA = androidx.appcompat.view.a.a("[upr] isPartlyHitInject , originUrl:", origin, "  afterUrl:");
        sbA.append(this.afterInjectUrl);
        d.A(sbA.toString());
    }

    public final void setAfterInjectUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1504328539")) {
            iSurgeon.surgeon$dispatch("1504328539", new Object[]{this, str});
        } else {
            this.afterInjectUrl = str;
        }
    }

    public final void setCombos(@NotNull List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1454354143")) {
            iSurgeon.surgeon$dispatch("1454354143", new Object[]{this, list});
        } else {
            i.f(list, "<set-?>");
            this.combos = list;
        }
    }

    public final void setMessage(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-557648294")) {
            iSurgeon.surgeon$dispatch("-557648294", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.message = str;
        }
    }

    public final void setPartlyHitInject(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766728735")) {
            iSurgeon.surgeon$dispatch("-766728735", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isPartlyHitInject = z;
        }
    }

    public final void setSuccess(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124660160")) {
            iSurgeon.surgeon$dispatch("-124660160", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.success = z;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304552887")) {
            return (String) iSurgeon.surgeon$dispatch("1304552887", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("InjectFilterResult(success=");
        sb.append(this.success);
        sb.append(", combos=");
        sb.append(this.combos);
        sb.append(", isPartlyHitInject=");
        sb.append(this.isPartlyHitInject);
        sb.append(", afterInjectUrl=");
        sb.append(this.afterInjectUrl);
        sb.append(", message=");
        return z0.b(sb, this.message, ')');
    }

    public InjectFilterResult(boolean z, List list, boolean z2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? EmptyList.INSTANCE : list, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? null : str, (i & 16) != 0 ? InitSecurityBridge.BLANK_STRING : str2);
    }
}
