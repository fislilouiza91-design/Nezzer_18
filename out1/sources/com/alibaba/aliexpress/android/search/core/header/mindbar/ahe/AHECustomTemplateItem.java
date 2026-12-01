package com.alibaba.aliexpress.android.search.core.header.mindbar.ahe;

import aa0.z0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/mindbar/ahe/AHECustomTemplateItem;", "Ljava/io/Serializable;", "templateName", CodeInputView.EMPTY_TEXT, "version", CodeInputView.EMPTY_TEXT, "templateUrl", "md5", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getMd5", "()Ljava/lang/String;", "setMd5", "(Ljava/lang/String;)V", "getTemplateName", "setTemplateName", "getTemplateUrl", "setTemplateUrl", "getVersion", "()J", "setVersion", "(J)V", "component1", "component2", "component3", "component4", "copy", "equals", CodeInputView.EMPTY_TEXT, "other", CodeInputView.EMPTY_TEXT, "hashCode", CodeInputView.EMPTY_TEXT, "toString", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AHECustomTemplateItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String md5;

    @Nullable
    private String templateName;

    @Nullable
    private String templateUrl;
    private long version;

    public AHECustomTemplateItem(@Nullable String str, long j10, @Nullable String str2, @Nullable String str3) {
        this.templateName = str;
        this.version = j10;
        this.templateUrl = str2;
        this.md5 = str3;
    }

    public static /* synthetic */ AHECustomTemplateItem copy$default(AHECustomTemplateItem aHECustomTemplateItem, String str, long j10, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aHECustomTemplateItem.templateName;
        }
        if ((i10 & 2) != 0) {
            j10 = aHECustomTemplateItem.version;
        }
        if ((i10 & 4) != 0) {
            str2 = aHECustomTemplateItem.templateUrl;
        }
        if ((i10 & 8) != 0) {
            str3 = aHECustomTemplateItem.md5;
        }
        return aHECustomTemplateItem.copy(str, j10, str2, str3);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-123189005") ? (String) iSurgeon.surgeon$dispatch("-123189005", new Object[]{this}) : this.templateName;
    }

    public final long component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-234683488") ? ((Long) iSurgeon.surgeon$dispatch("-234683488", new Object[]{this})).longValue() : this.version;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "299512821") ? (String) iSurgeon.surgeon$dispatch("299512821", new Object[]{this}) : this.templateUrl;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "510863734") ? (String) iSurgeon.surgeon$dispatch("510863734", new Object[]{this}) : this.md5;
    }

    @NotNull
    public final AHECustomTemplateItem copy(@Nullable String templateName, long version, @Nullable String templateUrl, @Nullable String md5) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-874193581") ? (AHECustomTemplateItem) iSurgeon.surgeon$dispatch("-874193581", new Object[]{this, templateName, Long.valueOf(version), templateUrl, md5}) : new AHECustomTemplateItem(templateName, version, templateUrl, md5);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789595678")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1789595678", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AHECustomTemplateItem)) {
            return false;
        }
        AHECustomTemplateItem aHECustomTemplateItem = (AHECustomTemplateItem) other;
        return i.a(this.templateName, aHECustomTemplateItem.templateName) && this.version == aHECustomTemplateItem.version && i.a(this.templateUrl, aHECustomTemplateItem.templateUrl) && i.a(this.md5, aHECustomTemplateItem.md5);
    }

    @Nullable
    public final String getMd5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1731994727") ? (String) iSurgeon.surgeon$dispatch("1731994727", new Object[]{this}) : this.md5;
    }

    @Nullable
    public final String getTemplateName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1968724718") ? (String) iSurgeon.surgeon$dispatch("-1968724718", new Object[]{this}) : this.templateName;
    }

    @Nullable
    public final String getTemplateUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-632453634") ? (String) iSurgeon.surgeon$dispatch("-632453634", new Object[]{this}) : this.templateUrl;
    }

    public final long getVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1386626739") ? ((Long) iSurgeon.surgeon$dispatch("1386626739", new Object[]{this})).longValue() : this.version;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1982916505")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1982916505", new Object[]{this})).intValue();
        }
        String str = this.templateName;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.version;
        int i10 = ((iHashCode * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        String str2 = this.templateUrl;
        int iHashCode2 = (i10 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.md5;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setMd5(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-724190225")) {
            iSurgeon.surgeon$dispatch("-724190225", new Object[]{this, str});
        } else {
            this.md5 = str;
        }
    }

    public final void setTemplateName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503043060")) {
            iSurgeon.surgeon$dispatch("-503043060", new Object[]{this, str});
        } else {
            this.templateName = str;
        }
    }

    public final void setTemplateUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431177416")) {
            iSurgeon.surgeon$dispatch("-431177416", new Object[]{this, str});
        } else {
            this.templateUrl = str;
        }
    }

    public final void setVersion(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1735949479")) {
            iSurgeon.surgeon$dispatch("-1735949479", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.version = j10;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468785035")) {
            return (String) iSurgeon.surgeon$dispatch("1468785035", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AHECustomTemplateItem(templateName=");
        sb2.append(this.templateName);
        sb2.append(", version=");
        sb2.append(this.version);
        sb2.append(", templateUrl=");
        sb2.append(this.templateUrl);
        sb2.append(", md5=");
        return z0.b(sb2, this.md5, ')');
    }

    public /* synthetic */ AHECustomTemplateItem(String str, long j10, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, j10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
    }
}
