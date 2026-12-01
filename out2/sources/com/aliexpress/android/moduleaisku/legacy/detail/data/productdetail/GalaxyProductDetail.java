package com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\b"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail;", "Ljava/io/Serializable;", "()V", "GalaxyCountryItem", "GalaxySKUPropertySizeInfo", "GalaxySizeInfo", "GalaxySkuProperty", "GalaxySkuPropertyValue", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GalaxyProductDetail implements Serializable {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxyCountryItem;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "id", "Ljava/lang/String;", "name", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class GalaxyCountryItem implements Serializable {
        private static final long serialVersionUID = 4176208211506972481L;

        @JvmField
        @Nullable
        public String id;

        @JvmField
        @Nullable
        public String name;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySKUPropertySizeInfo;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "name", "Ljava/lang/String;", "value", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class GalaxySKUPropertySizeInfo implements Serializable {
        private static final long serialVersionUID = 2558894199685218486L;

        @JvmField
        @Nullable
        public String name;

        @JvmField
        @Nullable
        public String value;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySizeInfo;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, "Ljava/lang/String;", InitSecurityBridge.BLANK_STRING, "hasSizeInfo", "Z", "title", AEDetailRichTextBannerItem.TYPE_ICON, "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class GalaxySizeInfo implements Serializable {
        private static final long serialVersionUID = 5176908416106972481L;

        @JvmField
        public boolean hasSizeInfo;

        @JvmField
        @Nullable
        public String icon;

        @JvmField
        @Nullable
        public String title;

        @JvmField
        @Nullable
        public String url;
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0016\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\tR\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\tR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\tR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\t¨\u0006!"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySkuProperty;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "order", "I", InitSecurityBridge.BLANK_STRING, "skuPropertyName", "Ljava/lang/String;", "showType", InitSecurityBridge.BLANK_STRING, "skuPropertyId", "J", InitSecurityBridge.BLANK_STRING, "showTypeColor", "Z", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySizeInfo;", "sizeInfo", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySizeInfo;", "Ljava/util/ArrayList;", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySkuPropertyValue;", "skuPropertyValues", "Ljava/util/ArrayList;", "hasSkuImage", "defaultCountry", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxyCountryItem;", "countryList", "skuSizePanelButtonText", "skuSizePanelTitle", "propertySizeChartInfoTitle", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class GalaxySkuProperty implements Serializable {
        private static final long serialVersionUID = 2558897199685518486L;

        @JvmField
        @Nullable
        public ArrayList<GalaxyCountryItem> countryList;

        @JvmField
        @Nullable
        public String defaultCountry;

        @JvmField
        public boolean hasSkuImage;

        @JvmField
        public int order;

        @JvmField
        @Nullable
        public String propertySizeChartInfoTitle;

        @JvmField
        @Nullable
        public String showType;

        @JvmField
        public boolean showTypeColor;

        @JvmField
        @Nullable
        public GalaxySizeInfo sizeInfo;

        @JvmField
        public long skuPropertyId;

        @JvmField
        @Nullable
        public String skuPropertyName;

        @JvmField
        @NotNull
        public ArrayList<GalaxySkuPropertyValue> skuPropertyValues = new ArrayList<>();

        @JvmField
        @Nullable
        public String skuSizePanelButtonText;

        @JvmField
        @Nullable
        public String skuSizePanelTitle;
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0016\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\fR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\fR\u0016\u0010\u0017\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\tR\u0016\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\fR\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006$"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySkuPropertyValue;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "getPropertyValueId", "()J", InitSecurityBridge.BLANK_STRING, "skuPropertyValueShowOrder", "I", InitSecurityBridge.BLANK_STRING, "imageSummPath", "Ljava/lang/String;", "skuPropertyValueTips", "skuPropertyTips", "skuColor", "propertyValueId", "J", "name", "definitionName", "propertyValueTag", "imagePath", "skuPropertySendGoodsCountryCode", "isFake", InitSecurityBridge.BLANK_STRING, "isValid", "Z", "showHot", "topSalesCornerIcon", InitSecurityBridge.BLANK_STRING, "images", "Ljava/util/List;", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySKUPropertySizeInfo;", "propertySizeChartInfo", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class GalaxySkuPropertyValue implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 4235824636852146296L;

        @JvmField
        @Nullable
        public String definitionName;

        @JvmField
        @Nullable
        public String imagePath;

        @JvmField
        @Nullable
        public String imageSummPath;

        @JvmField
        @Nullable
        public List<String> images;

        @JvmField
        public int isFake;

        @JvmField
        public boolean isValid = true;

        @JvmField
        @Nullable
        public String name;

        @JvmField
        @Nullable
        public List<GalaxySKUPropertySizeInfo> propertySizeChartInfo;

        @JvmField
        public long propertyValueId;

        @JvmField
        @Nullable
        public String propertyValueTag;

        @JvmField
        public boolean showHot;

        @JvmField
        @Nullable
        public String skuColor;

        @JvmField
        @Nullable
        public String skuPropertySendGoodsCountryCode;

        @JvmField
        @Nullable
        public String skuPropertyTips;

        @JvmField
        public int skuPropertyValueShowOrder;

        @JvmField
        @Nullable
        public String skuPropertyValueTips;

        @JvmField
        @Nullable
        public String topSalesCornerIcon;

        public final long getPropertyValueId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "988482893") ? ((Long) iSurgeon.surgeon$dispatch("988482893", new Object[]{this})).longValue() : this.propertyValueId;
        }
    }
}
