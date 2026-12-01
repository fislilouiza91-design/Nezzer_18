package com.aliexpress.android.moduleaidetail.legacy.detail.data.productdetail;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detail/data/productdetail/GalaxyProductDetail;", "Ljava/io/Serializable;", "()V", "GalaxySkuPropertyValue", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GalaxyProductDetail implements Serializable {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 :2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R$\u0010\u0018\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R$\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014R\u0016\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010 \u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0010\u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010\u0014R$\u0010#\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0010\u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010\u0014R$\u0010&\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0010\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014R$\u0010)\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0010\u001a\u0004\b*\u0010\u0012\"\u0004\b+\u0010\u0014R$\u0010,\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0010\u001a\u0004\b-\u0010\u0012\"\u0004\b.\u0010\u0014R\"\u0010/\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\t\u001a\u0004\b/\u0010\u000b\"\u0004\b0\u0010\rR\"\u00102\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b2\u00104\"\u0004\b5\u00106R\"\u00107\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00103\u001a\u0004\b8\u00104\"\u0004\b9\u00106¨\u0006<"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/legacy/detail/data/productdetail/GalaxyProductDetail$GalaxySkuPropertyValue;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "getPropertyValueId", "()J", InitSecurityBridge.BLANK_STRING, "skuPropertyValueShowOrder", "I", "getSkuPropertyValueShowOrder", "()I", "setSkuPropertyValueShowOrder", "(I)V", InitSecurityBridge.BLANK_STRING, "imageSummPath", "Ljava/lang/String;", "getImageSummPath", "()Ljava/lang/String;", "setImageSummPath", "(Ljava/lang/String;)V", "skuPropertyValueTips", "getSkuPropertyValueTips", "setSkuPropertyValueTips", "skuPropertyTips", "getSkuPropertyTips", "setSkuPropertyTips", "skuColor", "getSkuColor", "setSkuColor", "propertyValueId", "J", "name", "getName", "setName", "definitionName", "getDefinitionName", "setDefinitionName", "propertyValueTag", "getPropertyValueTag", "setPropertyValueTag", "imagePath", "getImagePath", "setImagePath", "skuPropertySendGoodsCountryCode", "getSkuPropertySendGoodsCountryCode", "setSkuPropertySendGoodsCountryCode", "isFake", "setFake", InitSecurityBridge.BLANK_STRING, "isValid", "Z", "()Z", "setValid", "(Z)V", "showHot", "getShowHot", "setShowHot", "Companion", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class GalaxySkuPropertyValue implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final long serialVersionUID = 4235824636852146296L;

        @Nullable
        private String definitionName;

        @Nullable
        private String imagePath;

        @Nullable
        private String imageSummPath;
        private int isFake;
        private boolean isValid = true;

        @Nullable
        private String name;

        @JvmField
        public long propertyValueId;

        @Nullable
        private String propertyValueTag;
        private boolean showHot;

        @Nullable
        private String skuColor;

        @Nullable
        private String skuPropertySendGoodsCountryCode;

        @Nullable
        private String skuPropertyTips;
        private int skuPropertyValueShowOrder;

        @Nullable
        private String skuPropertyValueTips;

        @Nullable
        public final String getDefinitionName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "842093612") ? (String) iSurgeon.surgeon$dispatch("842093612", new Object[]{this}) : this.definitionName;
        }

        @Nullable
        public final String getImagePath() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1649381080") ? (String) iSurgeon.surgeon$dispatch("-1649381080", new Object[]{this}) : this.imagePath;
        }

        @Nullable
        public final String getImageSummPath() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-908845366") ? (String) iSurgeon.surgeon$dispatch("-908845366", new Object[]{this}) : this.imageSummPath;
        }

        @Nullable
        public final String getName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1445639033") ? (String) iSurgeon.surgeon$dispatch("1445639033", new Object[]{this}) : this.name;
        }

        public final long getPropertyValueId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-734661099") ? ((Long) iSurgeon.surgeon$dispatch("-734661099", new Object[]{this})).longValue() : this.propertyValueId;
        }

        @Nullable
        public final String getPropertyValueTag() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1203160652") ? (String) iSurgeon.surgeon$dispatch("1203160652", new Object[]{this}) : this.propertyValueTag;
        }

        public final boolean getShowHot() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "87507276") ? ((Boolean) iSurgeon.surgeon$dispatch("87507276", new Object[]{this})).booleanValue() : this.showHot;
        }

        @Nullable
        public final String getSkuColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1973866444") ? (String) iSurgeon.surgeon$dispatch("-1973866444", new Object[]{this}) : this.skuColor;
        }

        @Nullable
        public final String getSkuPropertySendGoodsCountryCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "137349647") ? (String) iSurgeon.surgeon$dispatch("137349647", new Object[]{this}) : this.skuPropertySendGoodsCountryCode;
        }

        @Nullable
        public final String getSkuPropertyTips() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1610803890") ? (String) iSurgeon.surgeon$dispatch("1610803890", new Object[]{this}) : this.skuPropertyTips;
        }

        public final int getSkuPropertyValueShowOrder() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1323563847") ? ((Integer) iSurgeon.surgeon$dispatch("-1323563847", new Object[]{this})).intValue() : this.skuPropertyValueShowOrder;
        }

        @Nullable
        public final String getSkuPropertyValueTips() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "68726597") ? (String) iSurgeon.surgeon$dispatch("68726597", new Object[]{this}) : this.skuPropertyValueTips;
        }

        public final int isFake() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "255818198") ? ((Integer) iSurgeon.surgeon$dispatch("255818198", new Object[]{this})).intValue() : this.isFake;
        }

        public final boolean isValid() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1489699962") ? ((Boolean) iSurgeon.surgeon$dispatch("1489699962", new Object[]{this})).booleanValue() : this.isValid;
        }

        public final void setDefinitionName(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1217991474")) {
                iSurgeon.surgeon$dispatch("1217991474", new Object[]{this, str});
            } else {
                this.definitionName = str;
            }
        }

        public final void setFake(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1582910642")) {
                iSurgeon.surgeon$dispatch("1582910642", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.isFake = i;
            }
        }

        public final void setImagePath(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1556410802")) {
                iSurgeon.surgeon$dispatch("-1556410802", new Object[]{this, str});
            } else {
                this.imagePath = str;
            }
        }

        public final void setImageSummPath(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "21901036")) {
                iSurgeon.surgeon$dispatch("21901036", new Object[]{this, str});
            } else {
                this.imageSummPath = str;
            }
        }

        public final void setName(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1572380293")) {
                iSurgeon.surgeon$dispatch("1572380293", new Object[]{this, str});
            } else {
                this.name = str;
            }
        }

        public final void setPropertyValueTag(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1766447122")) {
                iSurgeon.surgeon$dispatch("1766447122", new Object[]{this, str});
            } else {
                this.propertyValueTag = str;
            }
        }

        public final void setShowHot(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "941035008")) {
                iSurgeon.surgeon$dispatch("941035008", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.showHot = z;
            }
        }

        public final void setSkuColor(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-942645462")) {
                iSurgeon.surgeon$dispatch("-942645462", new Object[]{this, str});
            } else {
                this.skuColor = str;
            }
        }

        public final void setSkuPropertySendGoodsCountryCode(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1837235897")) {
                iSurgeon.surgeon$dispatch("-1837235897", new Object[]{this, str});
            } else {
                this.skuPropertySendGoodsCountryCode = str;
            }
        }

        public final void setSkuPropertyTips(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1322873596")) {
                iSurgeon.surgeon$dispatch("-1322873596", new Object[]{this, str});
            } else {
                this.skuPropertyTips = str;
            }
        }

        public final void setSkuPropertyValueShowOrder(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-727186063")) {
                iSurgeon.surgeon$dispatch("-727186063", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.skuPropertyValueShowOrder = i;
            }
        }

        public final void setSkuPropertyValueTips(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1188213817")) {
                iSurgeon.surgeon$dispatch("1188213817", new Object[]{this, str});
            } else {
                this.skuPropertyValueTips = str;
            }
        }

        public final void setValid(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-267383764")) {
                iSurgeon.surgeon$dispatch("-267383764", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.isValid = z;
            }
        }
    }
}
