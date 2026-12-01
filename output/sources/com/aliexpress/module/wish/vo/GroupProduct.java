package com.aliexpress.module.wish.vo;

import androidx.appcompat.view.menu.a;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.module.module_store.SellerStoreActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\bHÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006#"}, d2 = {"Lcom/aliexpress/module/wish/vo/GroupProduct;", "", "()V", "userId", "", SellerStoreActivity.GROUP_ID, "", "index", "", "productId", "(Ljava/lang/String;JIJ)V", "getGroupId", "()J", "setGroupId", "(J)V", "getIndex", "()I", "setIndex", "(I)V", "getProductId", "setProductId", "getUserId", "()Ljava/lang/String;", "setUserId", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", "toString", "module-wish_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class GroupProduct {
    private long groupId;
    private int index;
    private long productId;

    @NotNull
    private String userId;

    public GroupProduct(@NotNull String userId, long j12, int i12, long j13) {
        i.f(userId, "userId");
        this.userId = userId;
        this.groupId = j12;
        this.index = i12;
        this.productId = j13;
    }

    public static /* synthetic */ GroupProduct copy$default(GroupProduct groupProduct, String str, long j12, int i12, long j13, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = groupProduct.userId;
        }
        if ((i13 & 2) != 0) {
            j12 = groupProduct.groupId;
        }
        if ((i13 & 4) != 0) {
            i12 = groupProduct.index;
        }
        if ((i13 & 8) != 0) {
            j13 = groupProduct.productId;
        }
        int i14 = i12;
        return groupProduct.copy(str, j12, i14, j13);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getProductId() {
        return this.productId;
    }

    @NotNull
    public final GroupProduct copy(@NotNull String userId, long groupId, int index, long productId) {
        i.f(userId, "userId");
        return new GroupProduct(userId, groupId, index, productId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupProduct)) {
            return false;
        }
        GroupProduct groupProduct = (GroupProduct) other;
        return i.a(this.userId, groupProduct.userId) && this.groupId == groupProduct.groupId && this.index == groupProduct.index && this.productId == groupProduct.productId;
    }

    public final long getGroupId() {
        return this.groupId;
    }

    public final int getIndex() {
        return this.index;
    }

    public final long getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int iHashCode = this.userId.hashCode() * 31;
        long j12 = this.groupId;
        int i12 = (((iHashCode + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.index) * 31;
        long j13 = this.productId;
        return i12 + ((int) (j13 ^ (j13 >>> 32)));
    }

    public final void setGroupId(long j12) {
        this.groupId = j12;
    }

    public final void setIndex(int i12) {
        this.index = i12;
    }

    public final void setProductId(long j12) {
        this.productId = j12;
    }

    public final void setUserId(@NotNull String str) {
        i.f(str, "<set-?>");
        this.userId = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupProduct(userId=");
        sb2.append(this.userId);
        sb2.append(", groupId=");
        sb2.append(this.groupId);
        sb2.append(", index=");
        sb2.append(this.index);
        sb2.append(", productId=");
        return a.b(sb2, this.productId, ')');
    }

    public /* synthetic */ GroupProduct(String str, long j12, int i12, long j13, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? "" : str, (i13 & 2) != 0 ? -1L : j12, (i13 & 4) != 0 ? -1 : i12, (i13 & 8) != 0 ? -1L : j13);
    }

    public GroupProduct() {
        this("", 0L, 0, 0L, 14, null);
    }
}
