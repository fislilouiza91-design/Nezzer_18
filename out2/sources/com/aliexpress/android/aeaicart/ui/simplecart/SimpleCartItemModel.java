package com.aliexpress.android.aeaicart.ui.simplecart;

import aa0.z0;
import androidx.credentials.d1;
import androidx.recyclerview.widget.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/simplecart/SimpleCartItemModel;", "Ljava/io/Serializable;", "()V", "PlaceholderItemModel", "ProductItemModel", "TitleItemModel", "Lcom/aliexpress/android/aeaicart/ui/simplecart/SimpleCartItemModel$PlaceholderItemModel;", "Lcom/aliexpress/android/aeaicart/ui/simplecart/SimpleCartItemModel$ProductItemModel;", "Lcom/aliexpress/android/aeaicart/ui/simplecart/SimpleCartItemModel$TitleItemModel;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SimpleCartItemModel implements Serializable {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/simplecart/SimpleCartItemModel$PlaceholderItemModel;", "Lcom/aliexpress/android/aeaicart/ui/simplecart/SimpleCartItemModel;", "heightInPx", InitSecurityBridge.BLANK_STRING, "useImg", InitSecurityBridge.BLANK_STRING, "usePadding", "(IZZ)V", "getHeightInPx", "()I", "getUseImg", "()Z", "getUsePadding", "component1", "component2", "component3", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", "toString", InitSecurityBridge.BLANK_STRING, "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class PlaceholderItemModel extends SimpleCartItemModel {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final int heightInPx;
        private final boolean useImg;
        private final boolean usePadding;

        public PlaceholderItemModel(int i, boolean z, boolean z2) {
            super(null);
            this.heightInPx = i;
            this.useImg = z;
            this.usePadding = z2;
        }

        public static /* synthetic */ PlaceholderItemModel copy$default(PlaceholderItemModel placeholderItemModel, int i, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = placeholderItemModel.heightInPx;
            }
            if ((i2 & 2) != 0) {
                z = placeholderItemModel.useImg;
            }
            if ((i2 & 4) != 0) {
                z2 = placeholderItemModel.usePadding;
            }
            return placeholderItemModel.copy(i, z, z2);
        }

        public final int component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2115913770") ? ((Integer) iSurgeon.surgeon$dispatch("2115913770", new Object[]{this})).intValue() : this.heightInPx;
        }

        public final boolean component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2115943578") ? ((Boolean) iSurgeon.surgeon$dispatch("2115943578", new Object[]{this})).booleanValue() : this.useImg;
        }

        public final boolean component3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2115973369") ? ((Boolean) iSurgeon.surgeon$dispatch("2115973369", new Object[]{this})).booleanValue() : this.usePadding;
        }

        @NotNull
        public final PlaceholderItemModel copy(int heightInPx, boolean useImg, boolean usePadding) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "158323103") ? (PlaceholderItemModel) iSurgeon.surgeon$dispatch("158323103", new Object[]{this, Integer.valueOf(heightInPx), Boolean.valueOf(useImg), Boolean.valueOf(usePadding)}) : new PlaceholderItemModel(heightInPx, useImg, usePadding);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "756926284")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("756926284", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaceholderItemModel)) {
                return false;
            }
            PlaceholderItemModel placeholderItemModel = (PlaceholderItemModel) other;
            return this.heightInPx == placeholderItemModel.heightInPx && this.useImg == placeholderItemModel.useImg && this.usePadding == placeholderItemModel.usePadding;
        }

        public final int getHeightInPx() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "454118280") ? ((Integer) iSurgeon.surgeon$dispatch("454118280", new Object[]{this})).intValue() : this.heightInPx;
        }

        public final boolean getUseImg() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1926529103") ? ((Boolean) iSurgeon.surgeon$dispatch("-1926529103", new Object[]{this})).booleanValue() : this.useImg;
        }

        public final boolean getUsePadding() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1588652835") ? ((Boolean) iSurgeon.surgeon$dispatch("1588652835", new Object[]{this})).booleanValue() : this.usePadding;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2, types: [int] */
        /* JADX WARN: Type inference failed for: r2v4 */
        /* JADX WARN: Type inference failed for: r2v5 */
        public int hashCode() {
            ?? r2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "148493059")) {
                return ((Integer) iSurgeon.surgeon$dispatch("148493059", new Object[]{this})).intValue();
            }
            int i = this.heightInPx * 31;
            boolean z = this.useImg;
            if (z) {
                r2 = z;
                r2 = 1;
            }
            r2 = z;
            int i2 = (i + r2) * 31;
            boolean z2 = this.usePadding;
            return i2 + (z2 ? 1 : z2);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1193412767")) {
                return (String) iSurgeon.surgeon$dispatch("-1193412767", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("PlaceholderItemModel(heightInPx=");
            sb.append(this.heightInPx);
            sb.append(", useImg=");
            sb.append(this.useImg);
            sb.append(", usePadding=");
            return c.c(sb, this.usePadding, ')');
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/simplecart/SimpleCartItemModel$ProductItemModel;", "Lcom/aliexpress/android/aeaicart/ui/simplecart/SimpleCartItemModel;", "imgUrl", InitSecurityBridge.BLANK_STRING, "title", "storeName", "price", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImgUrl", "()Ljava/lang/String;", "getPrice", "getStoreName", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class ProductItemModel extends SimpleCartItemModel {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private final String imgUrl;

        @NotNull
        private final String price;

        @NotNull
        private final String storeName;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductItemModel(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            super(null);
            i.f(str2, "title");
            i.f(str3, "storeName");
            i.f(str4, "price");
            this.imgUrl = str;
            this.title = str2;
            this.storeName = str3;
            this.price = str4;
        }

        public static /* synthetic */ ProductItemModel copy$default(ProductItemModel productItemModel, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = productItemModel.imgUrl;
            }
            if ((i & 2) != 0) {
                str2 = productItemModel.title;
            }
            if ((i & 4) != 0) {
                str3 = productItemModel.storeName;
            }
            if ((i & 8) != 0) {
                str4 = productItemModel.price;
            }
            return productItemModel.copy(str, str2, str3, str4);
        }

        @Nullable
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2124451917") ? (String) iSurgeon.surgeon$dispatch("2124451917", new Object[]{this}) : this.imgUrl;
        }

        @NotNull
        public final String component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1959164466") ? (String) iSurgeon.surgeon$dispatch("-1959164466", new Object[]{this}) : this.title;
        }

        @NotNull
        public final String component3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1747813553") ? (String) iSurgeon.surgeon$dispatch("-1747813553", new Object[]{this}) : this.storeName;
        }

        @NotNull
        public final String component4() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1536462640") ? (String) iSurgeon.surgeon$dispatch("-1536462640", new Object[]{this}) : this.price;
        }

        @NotNull
        public final ProductItemModel copy(@Nullable String imgUrl, @NotNull String title, @NotNull String storeName, @NotNull String price) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "571733230")) {
                return (ProductItemModel) iSurgeon.surgeon$dispatch("571733230", new Object[]{this, imgUrl, title, storeName, price});
            }
            i.f(title, "title");
            i.f(storeName, "storeName");
            i.f(price, "price");
            return new ProductItemModel(imgUrl, title, storeName, price);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2121234120")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2121234120", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductItemModel)) {
                return false;
            }
            ProductItemModel productItemModel = (ProductItemModel) other;
            return i.a(this.imgUrl, productItemModel.imgUrl) && i.a(this.title, productItemModel.title) && i.a(this.storeName, productItemModel.storeName) && i.a(this.price, productItemModel.price);
        }

        @Nullable
        public final String getImgUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-210505985") ? (String) iSurgeon.surgeon$dispatch("-210505985", new Object[]{this}) : this.imgUrl;
        }

        @NotNull
        public final String getPrice() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-549313780") ? (String) iSurgeon.surgeon$dispatch("-549313780", new Object[]{this}) : this.price;
        }

        @NotNull
        public final String getStoreName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-693664433") ? (String) iSurgeon.surgeon$dispatch("-693664433", new Object[]{this}) : this.storeName;
        }

        @NotNull
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-20285797") ? (String) iSurgeon.surgeon$dispatch("-20285797", new Object[]{this}) : this.title;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-686687617")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-686687617", new Object[]{this})).intValue();
            }
            String str = this.imgUrl;
            return this.price.hashCode() + d1.a(d1.a((str != null ? str.hashCode() : 0) * 31, 31, this.title), 31, this.storeName);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1849542811")) {
                return (String) iSurgeon.surgeon$dispatch("-1849542811", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ProductItemModel(imgUrl=");
            sb.append(this.imgUrl);
            sb.append(", title=");
            sb.append(this.title);
            sb.append(", storeName=");
            sb.append(this.storeName);
            sb.append(", price=");
            return z0.b(sb, this.price, ')');
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/simplecart/SimpleCartItemModel$TitleItemModel;", "Lcom/aliexpress/android/aeaicart/ui/simplecart/SimpleCartItemModel;", "title", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "component1", "copy", "equals", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "hashCode", InitSecurityBridge.BLANK_STRING, "toString", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class TitleItemModel extends SimpleCartItemModel {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TitleItemModel(@NotNull String str) {
            super(null);
            i.f(str, "title");
            this.title = str;
        }

        public static /* synthetic */ TitleItemModel copy$default(TitleItemModel titleItemModel, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = titleItemModel.title;
            }
            return titleItemModel.copy(str);
        }

        @NotNull
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-755715452") ? (String) iSurgeon.surgeon$dispatch("-755715452", new Object[]{this}) : this.title;
        }

        @NotNull
        public final TitleItemModel copy(@NotNull String title) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-800901524")) {
                return (TitleItemModel) iSurgeon.surgeon$dispatch("-800901524", new Object[]{this, title});
            }
            i.f(title, "title");
            return new TitleItemModel(title);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-491366415")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-491366415", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            return (other instanceof TitleItemModel) && i.a(this.title, ((TitleItemModel) other).title);
        }

        @NotNull
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "593476242") ? (String) iSurgeon.surgeon$dispatch("593476242", new Object[]{this}) : this.title;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1831488936") ? ((Integer) iSurgeon.surgeon$dispatch("1831488936", new Object[]{this})).intValue() : this.title.hashCode();
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1235780772") ? (String) iSurgeon.surgeon$dispatch("-1235780772", new Object[]{this}) : z0.b(new StringBuilder("TitleItemModel(title="), this.title, ')');
        }
    }

    public /* synthetic */ SimpleCartItemModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SimpleCartItemModel() {
    }
}
