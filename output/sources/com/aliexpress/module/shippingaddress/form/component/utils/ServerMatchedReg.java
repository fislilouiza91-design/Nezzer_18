package com.aliexpress.module.shippingaddress.form.component.utils;

import com.alibaba.fastjson.serializer.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.taobao.accs.common.Constants;
import g01.k;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006\""}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/component/utils/ServerMatchedReg;", "Ljava/io/Serializable;", "Lcom/aliexpress/module/shippingaddress/form/component/utils/ServerReg;", "serverReg", "", "matchAll", "", Constants.KEY_FLAGS, "<init>", "(Lcom/aliexpress/module/shippingaddress/form/component/utils/ServerReg;ZI)V", "component1", "()Lcom/aliexpress/module/shippingaddress/form/component/utils/ServerReg;", "component2", "()Z", "component3", "()I", "copy", "(Lcom/aliexpress/module/shippingaddress/form/component/utils/ServerReg;ZI)Lcom/aliexpress/module/shippingaddress/form/component/utils/ServerMatchedReg;", "", "toString", "()Ljava/lang/String;", "hashCode", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/module/shippingaddress/form/component/utils/ServerReg;", "getServerReg", "Z", "getMatchAll", "I", "getFlags", "Companion", "a", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final /* data */ class ServerMatchedReg implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private final int flags;
    private final boolean matchAll;

    @NotNull
    private final ServerReg serverReg;

    /* JADX INFO: renamed from: com.aliexpress.module.shippingaddress.form.component.utils.ServerMatchedReg$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a(@Nullable String str, @Nullable List<ServerMatchedReg> list, @Nullable k kVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-257614059")) {
                return (String) iSurgeon.surgeon$dispatch("-257614059", new Object[]{this, str, list, kVar});
            }
            if (str == null || list == null) {
                return str;
            }
            String string = str;
            for (ServerMatchedReg serverMatchedReg : list) {
                if (serverMatchedReg.getServerReg().isValid()) {
                    try {
                        Matcher matcher = Pattern.compile(serverMatchedReg.getServerReg().getReg(), serverMatchedReg.getFlags()).matcher(string);
                        String textTransform = serverMatchedReg.getServerReg().getTextTransform();
                        if (i.a(textTransform, TransformType.TO_UPPER_CASE.name())) {
                            StringBuffer stringBuffer = new StringBuffer();
                            while (matcher.find()) {
                                String strGroup = matcher.group();
                                i.e(strGroup, "matcher.group()");
                                Locale locale = Locale.ROOT;
                                i.e(locale, "Locale.ROOT");
                                String upperCase = strGroup.toUpperCase(locale);
                                i.e(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                                matcher.appendReplacement(stringBuffer, upperCase);
                                if (!serverMatchedReg.getMatchAll()) {
                                    break;
                                }
                            }
                            matcher.appendTail(stringBuffer);
                            string = stringBuffer.toString();
                        } else if (i.a(textTransform, TransformType.TO_LOWER_CASE.name())) {
                            StringBuffer stringBuffer2 = new StringBuffer();
                            while (matcher.find()) {
                                String strGroup2 = matcher.group();
                                i.e(strGroup2, "matcher.group()");
                                Locale locale2 = Locale.ROOT;
                                i.e(locale2, "Locale.ROOT");
                                String lowerCase = strGroup2.toLowerCase(locale2);
                                i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                                matcher.appendReplacement(stringBuffer2, lowerCase);
                                if (!serverMatchedReg.getMatchAll()) {
                                    break;
                                }
                            }
                            matcher.appendTail(stringBuffer2);
                            string = stringBuffer2.toString();
                        } else if (serverMatchedReg.getMatchAll()) {
                            String result = serverMatchedReg.getServerReg().getResult();
                            string = matcher.replaceAll(result != null ? result : "");
                        } else {
                            String result2 = serverMatchedReg.getServerReg().getResult();
                            string = matcher.replaceFirst(result2 != null ? result2 : "");
                        }
                    } catch (Exception e12) {
                        e12.printStackTrace();
                        if (kVar != null) {
                            kVar.a(str, list, serverMatchedReg, e12);
                        }
                    }
                }
            }
            return string;
        }

        @Nullable
        public final List<ServerMatchedReg> b(@Nullable List<ServerReg> list) {
            ServerMatchedReg serverMatchedReg;
            int i12;
            boolean zU;
            int i13;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1781918675")) {
                return (List) iSurgeon.surgeon$dispatch("1781918675", new Object[]{this, list});
            }
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (ServerReg serverReg : list) {
                Companion companion = ServerMatchedReg.INSTANCE;
                companion.getClass();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-438135395")) {
                    serverMatchedReg = (ServerMatchedReg) iSurgeon2.surgeon$dispatch("-438135395", new Object[]{companion, serverReg});
                } else if (serverReg != null) {
                    if (serverReg.getResult() == null) {
                        serverReg.setResult("");
                    }
                    String regOpts = serverReg.getRegOpts();
                    if (regOpts != null) {
                        zU = w.u(regOpts, "g", false);
                        i13 = w.u(regOpts, "i", false) ? 2 : 0;
                        i12 = w.u(regOpts, "m", false) ? 8 : 0;
                    } else {
                        i12 = 0;
                        zU = false;
                        i13 = 0;
                    }
                    serverMatchedReg = new ServerMatchedReg(serverReg, zU, i12 | i13);
                } else {
                    serverMatchedReg = null;
                }
                if (serverMatchedReg != null) {
                    arrayList.add(serverMatchedReg);
                }
            }
            return arrayList;
        }
    }

    public ServerMatchedReg(@NotNull ServerReg serverReg, boolean z12, int i12) {
        i.f(serverReg, "serverReg");
        this.serverReg = serverReg;
        this.matchAll = z12;
        this.flags = i12;
    }

    public static /* synthetic */ ServerMatchedReg copy$default(ServerMatchedReg serverMatchedReg, ServerReg serverReg, boolean z12, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            serverReg = serverMatchedReg.serverReg;
        }
        if ((i13 & 2) != 0) {
            z12 = serverMatchedReg.matchAll;
        }
        if ((i13 & 4) != 0) {
            i12 = serverMatchedReg.flags;
        }
        return serverMatchedReg.copy(serverReg, z12, i12);
    }

    @NotNull
    public final ServerReg component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-584518894") ? (ServerReg) iSurgeon.surgeon$dispatch("-584518894", new Object[]{this}) : this.serverReg;
    }

    public final boolean component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1960255171") ? ((Boolean) iSurgeon.surgeon$dispatch("1960255171", new Object[]{this})).booleanValue() : this.matchAll;
    }

    public final int component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1960284945") ? ((Integer) iSurgeon.surgeon$dispatch("1960284945", new Object[]{this})).intValue() : this.flags;
    }

    @NotNull
    public final ServerMatchedReg copy(@NotNull ServerReg serverReg, boolean matchAll, int flags) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145942122")) {
            return (ServerMatchedReg) iSurgeon.surgeon$dispatch("1145942122", new Object[]{this, serverReg, Boolean.valueOf(matchAll), Integer.valueOf(flags)});
        }
        i.f(serverReg, "serverReg");
        return new ServerMatchedReg(serverReg, matchAll, flags);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688645045")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1688645045", new Object[]{this, other})).booleanValue();
        }
        if (this != other) {
            if (other instanceof ServerMatchedReg) {
                ServerMatchedReg serverMatchedReg = (ServerMatchedReg) other;
                if (!i.a(this.serverReg, serverMatchedReg.serverReg) || this.matchAll != serverMatchedReg.matchAll || this.flags != serverMatchedReg.flags) {
                }
            }
            return false;
        }
        return true;
    }

    public final int getFlags() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-718242058") ? ((Integer) iSurgeon.surgeon$dispatch("-718242058", new Object[]{this})).intValue() : this.flags;
    }

    public final boolean getMatchAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-206279480") ? ((Boolean) iSurgeon.surgeon$dispatch("-206279480", new Object[]{this})).booleanValue() : this.matchAll;
    }

    @NotNull
    public final ServerReg getServerReg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1430727527") ? (ServerReg) iSurgeon.surgeon$dispatch("-1430727527", new Object[]{this}) : this.serverReg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1868999532")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1868999532", new Object[]{this})).intValue();
        }
        ServerReg serverReg = this.serverReg;
        int iHashCode = (serverReg != null ? serverReg.hashCode() : 0) * 31;
        boolean z12 = this.matchAll;
        return ((iHashCode + (z12 ? 1 : z12)) * 31) + this.flags;
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1920065048")) {
            return (String) iSurgeon.surgeon$dispatch("1920065048", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ServerMatchedReg(serverReg=");
        sb2.append(this.serverReg);
        sb2.append(", matchAll=");
        sb2.append(this.matchAll);
        sb2.append(", flags=");
        return b.c(this.flags, ")", sb2);
    }
}
