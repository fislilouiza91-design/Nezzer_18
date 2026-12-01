package com.aliexpress.arch.vo;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0016\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/arch/vo/PageInfo;", InitSecurityBridge.BLANK_STRING, "index", InitSecurityBridge.BLANK_STRING, "count", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCount", "()Ljava/lang/Integer;", "setCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getIndex", "setIndex", "Companion", "module-wish_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class PageInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final PageInfo EmptyInfo;

    @Nullable
    private Integer count;

    @Nullable
    private Integer index;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/arch/vo/PageInfo$Companion;", InitSecurityBridge.BLANK_STRING, "()V", "EmptyInfo", "Lcom/aliexpress/arch/vo/PageInfo;", "getEmptyInfo", "()Lcom/aliexpress/arch/vo/PageInfo;", "module-wish_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PageInfo getEmptyInfo() {
            return PageInfo.EmptyInfo;
        }

        private Companion() {
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        EmptyInfo = new PageInfo(defaultConstructorMarker, defaultConstructorMarker, 3, defaultConstructorMarker);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PageInfo() {
        Integer num = null;
        this(num, num, 3, num);
    }

    @Nullable
    public Integer getCount() {
        return this.count;
    }

    @Nullable
    public Integer getIndex() {
        return this.index;
    }

    public void setCount(@Nullable Integer num) {
        this.count = num;
    }

    public void setIndex(@Nullable Integer num) {
        this.index = num;
    }

    public PageInfo(@Nullable Integer num, @Nullable Integer num2) {
        this.index = num;
        this.count = num2;
    }

    public /* synthetic */ PageInfo(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
    }
}
