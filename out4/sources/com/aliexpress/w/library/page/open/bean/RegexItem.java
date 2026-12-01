package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/RegexItem;", "Ljava/io/Serializable;", "msg", "", "regex", "(Ljava/lang/String;Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "getRegex", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RegexItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final String msg;

    @Nullable
    private final String regex;

    /* JADX WARN: Illegal instructions before constructor call */
    public RegexItem() {
        String str = null;
        this(str, str, 3, str);
    }

    @Nullable
    public final String getMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1024040321") ? (String) iSurgeon.surgeon$dispatch("1024040321", new Object[]{this}) : this.msg;
    }

    @Nullable
    public final String getRegex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1612255737") ? (String) iSurgeon.surgeon$dispatch("-1612255737", new Object[]{this}) : this.regex;
    }

    public RegexItem(@Nullable String str, @Nullable String str2) {
        this.msg = str;
        this.regex = str2;
    }

    public /* synthetic */ RegexItem(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
