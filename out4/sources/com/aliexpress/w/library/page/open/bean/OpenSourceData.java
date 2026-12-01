package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.s;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/OpenSourceData;", "Ljava/io/Serializable;", "<init>", "()V", "", OpenSourceData.BUSINESS_REDIRECT_URL, "Ljava/lang/String;", "getBusinessRedirectUrl", "()Ljava/lang/String;", "setBusinessRedirectUrl", "(Ljava/lang/String;)V", "source", "getSource", "setSource", "Companion", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OpenSourceData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String BIZ_SCENE_URL = "registerBizScene";

    @NotNull
    public static final String BUSINESS_REDIRECT_URL = "businessRedirectUrl";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final String SOURCE_KEY = "source";

    @Nullable
    private String businessRedirectUrl;

    @Nullable
    private String source;

    /* JADX INFO: renamed from: com.aliexpress.w.library.page.open.bean.OpenSourceData$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @NotNull
        public final String a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1439774507")) {
                return (String) iSurgeon.surgeon$dispatch("-1439774507", new Object[]{this, str});
            }
            OpenSourceData openSourceDataD = a.a.d();
            String strB = "https://m.aliexpress.com/app/w/cards/PopupBindCard.html";
            if (openSourceDataD != null) {
                String source = openSourceDataD.getSource();
                if (source != null) {
                    strB = s.b("https://m.aliexpress.com/app/w/cards/PopupBindCard.html", "source", source);
                    i.e(strB, "addParamToUrl(gotoUrl, O…ourceData.SOURCE_KEY, it)");
                }
                String businessRedirectUrl = openSourceDataD.getBusinessRedirectUrl();
                if (businessRedirectUrl != null) {
                    strB = s.b(strB, OpenSourceData.BUSINESS_REDIRECT_URL, businessRedirectUrl);
                    i.e(strB, "addParamToUrl(gotoUrl, O…USINESS_REDIRECT_URL, it)");
                }
                if (str != null) {
                    String strB2 = s.b(strB, "mainTitle", str);
                    i.e(strB2, "addParamToUrl(gotoUrl, \"mainTitle\", it)");
                    return strB2;
                }
            }
            return strB;
        }
    }

    @JvmStatic
    @NotNull
    public static final String getBindCardUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1985738163") ? (String) iSurgeon.surgeon$dispatch("-1985738163", new Object[]{str}) : INSTANCE.a(str);
    }

    @Nullable
    public final String getBusinessRedirectUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1189772056") ? (String) iSurgeon.surgeon$dispatch("-1189772056", new Object[]{this}) : this.businessRedirectUrl;
    }

    @Nullable
    public final String getSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1827646564") ? (String) iSurgeon.surgeon$dispatch("-1827646564", new Object[]{this}) : this.source;
    }

    public final void setBusinessRedirectUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848505970")) {
            iSurgeon.surgeon$dispatch("-848505970", new Object[]{this, str});
        } else {
            this.businessRedirectUrl = str;
        }
    }

    public final void setSource(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2077406658")) {
            iSurgeon.surgeon$dispatch("2077406658", new Object[]{this, str});
        } else {
            this.source = str;
        }
    }
}
