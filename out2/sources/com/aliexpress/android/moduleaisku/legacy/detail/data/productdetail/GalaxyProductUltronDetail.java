package com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductUltronDetail;", "Ljava/io/Serializable;", "()V", "PropGroups", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GalaxyProductUltronDetail implements Serializable {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductUltronDetail$PropGroups;", "Ljava/io/Serializable;", "()V", "groupName", InitSecurityBridge.BLANK_STRING, "getGroupName", "()Ljava/lang/String;", "setGroupName", "(Ljava/lang/String;)V", "props", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductUltronDetail$PropGroups$PropsDTO;", "getProps", "()Ljava/util/List;", "setProps", "(Ljava/util/List;)V", "PropsDTO", "PropsValue", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class PropGroups implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String groupName;

        @Nullable
        private List<PropsDTO> props;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductUltronDetail$PropGroups$PropsDTO;", "Ljava/io/Serializable;", "()V", "attrValues", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductUltronDetail$PropGroups$PropsValue;", "getAttrValues", "()Ljava/util/List;", "setAttrValues", "(Ljava/util/List;)V", "name", InitSecurityBridge.BLANK_STRING, "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "value", "getValue", "setValue", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class PropsDTO implements Serializable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            private List<PropsValue> attrValues;

            @Nullable
            private String name;

            @Nullable
            private String value;

            @Nullable
            public final List<PropsValue> getAttrValues() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "82652853") ? (List) iSurgeon.surgeon$dispatch("82652853", new Object[]{this}) : this.attrValues;
            }

            @Nullable
            public final String getName() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2142363046") ? (String) iSurgeon.surgeon$dispatch("2142363046", new Object[]{this}) : this.name;
            }

            @Nullable
            public final String getValue() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "474682860") ? (String) iSurgeon.surgeon$dispatch("474682860", new Object[]{this}) : this.value;
            }

            public final void setAttrValues(@Nullable List<PropsValue> list) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-709509961")) {
                    iSurgeon.surgeon$dispatch("-709509961", new Object[]{this, list});
                } else {
                    this.attrValues = list;
                }
            }

            public final void setName(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1695988216")) {
                    iSurgeon.surgeon$dispatch("1695988216", new Object[]{this, str});
                } else {
                    this.name = str;
                }
            }

            public final void setValue(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "26667018")) {
                    iSurgeon.surgeon$dispatch("26667018", new Object[]{this, str});
                } else {
                    this.value = str;
                }
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/aliexpress/android/moduleaisku/legacy/detail/data/productdetail/GalaxyProductUltronDetail$PropGroups$PropsValue;", "Ljava/io/Serializable;", "()V", "name", InitSecurityBridge.BLANK_STRING, "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "value", "getValue", "setValue", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class PropsValue implements Serializable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            private String name;

            @Nullable
            private String value;

            @Nullable
            public final String getName() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1023709996") ? (String) iSurgeon.surgeon$dispatch("-1023709996", new Object[]{this}) : this.name;
            }

            @Nullable
            public final String getValue() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1110666366") ? (String) iSurgeon.surgeon$dispatch("1110666366", new Object[]{this}) : this.value;
            }

            public final void setName(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1962995574")) {
                    iSurgeon.surgeon$dispatch("-1962995574", new Object[]{this, str});
                } else {
                    this.name = str;
                }
            }

            public final void setValue(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1732680776")) {
                    iSurgeon.surgeon$dispatch("-1732680776", new Object[]{this, str});
                } else {
                    this.value = str;
                }
            }
        }

        @Nullable
        public final String getGroupName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-981947186") ? (String) iSurgeon.surgeon$dispatch("-981947186", new Object[]{this}) : this.groupName;
        }

        @Nullable
        public final List<PropsDTO> getProps() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2142435141") ? (List) iSurgeon.surgeon$dispatch("-2142435141", new Object[]{this}) : this.props;
        }

        public final void setGroupName(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1954170728")) {
                iSurgeon.surgeon$dispatch("1954170728", new Object[]{this, str});
            } else {
                this.groupName = str;
            }
        }

        public final void setProps(@Nullable List<PropsDTO> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "333114889")) {
                iSurgeon.surgeon$dispatch("333114889", new Object[]{this, list});
            } else {
                this.props = list;
            }
        }
    }
}
