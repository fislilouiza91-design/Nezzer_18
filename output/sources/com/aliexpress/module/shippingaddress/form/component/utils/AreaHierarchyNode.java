package com.aliexpress.module.shippingaddress.form.component.utils;

import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R$\u0010\u0018\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014¨\u0006\u001d"}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/component/utils/AreaHierarchyNode;", "Ljava/io/Serializable;", "<init>", "()V", "", "isValid", "()Z", "", FirebaseAnalytics.Param.LEVEL, "Ljava/lang/Integer;", "getLevel", "()Ljava/lang/Integer;", "setLevel", "(Ljava/lang/Integer;)V", "", "code", "Ljava/lang/String;", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "name", "getName", "setName", "postCode", "getPostCode", "setPostCode", "Companion", "a", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class AreaHierarchyNode implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int COUNTRY_LEVEL = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private static final int DEFAULT_CURRENT_LEVEL = 2;
    private static final int FOUTH_LEVEL = 4;
    private static final int SECOND_LEVEL = 2;
    private static final int THIRD_LEVEL = 3;

    @JSONField(name = "code")
    @Nullable
    private String code;

    @JSONField(name = FirebaseAnalytics.Param.LEVEL)
    @Nullable
    private Integer level = 0;

    @JSONField(name = "name")
    @Nullable
    private String name;

    @JSONField(name = "postCode")
    @Nullable
    private String postCode;

    /* JADX INFO: renamed from: com.aliexpress.module.shippingaddress.form.component.utils.AreaHierarchyNode$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1116700061") ? ((Integer) iSurgeon.surgeon$dispatch("1116700061", new Object[]{this})).intValue() : AreaHierarchyNode.COUNTRY_LEVEL;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "162004344") ? ((Integer) iSurgeon.surgeon$dispatch("162004344", new Object[]{this})).intValue() : AreaHierarchyNode.DEFAULT_CURRENT_LEVEL;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-334234573") ? ((Integer) iSurgeon.surgeon$dispatch("-334234573", new Object[]{this})).intValue() : AreaHierarchyNode.FOUTH_LEVEL;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1820902017") ? ((Integer) iSurgeon.surgeon$dispatch("-1820902017", new Object[]{this})).intValue() : AreaHierarchyNode.SECOND_LEVEL;
        }

        public final int e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1767697132") ? ((Integer) iSurgeon.surgeon$dispatch("1767697132", new Object[]{this})).intValue() : AreaHierarchyNode.THIRD_LEVEL;
        }
    }

    @Nullable
    public final String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1452626640") ? (String) iSurgeon.surgeon$dispatch("1452626640", new Object[]{this}) : this.code;
    }

    @Nullable
    public final Integer getLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1720839152") ? (Integer) iSurgeon.surgeon$dispatch("1720839152", new Object[]{this}) : this.level;
    }

    @Nullable
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-693918610") ? (String) iSurgeon.surgeon$dispatch("-693918610", new Object[]{this}) : this.name;
    }

    @Nullable
    public final String getPostCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-780098672") ? (String) iSurgeon.surgeon$dispatch("-780098672", new Object[]{this}) : this.postCode;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    @JSONField(deserialize = false, serialize = false)
    public final boolean isValid() {
        boolean z12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619646181")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1619646181", new Object[]{this})).booleanValue();
        }
        Integer num = this.level;
        if (num != null) {
            i.c(num);
            if (num.intValue() >= 1) {
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            z12 = false;
        }
        if (!z12) {
            return z12;
        }
        Integer num2 = this.level;
        if (num2 != null && num2.intValue() == 1) {
            return (TextUtils.isEmpty(this.code) || TextUtils.isEmpty(this.name)) ? false : true;
        }
        return (this.code == null || this.name == null) ? false : true;
    }

    public final void setCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1788996110")) {
            iSurgeon.surgeon$dispatch("1788996110", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public final void setLevel(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707588674")) {
            iSurgeon.surgeon$dispatch("707588674", new Object[]{this, num});
        } else {
            this.level = num;
        }
    }

    public final void setName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-329397200")) {
            iSurgeon.surgeon$dispatch("-329397200", new Object[]{this, str});
        } else {
            this.name = str;
        }
    }

    public final void setPostCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1704417102")) {
            iSurgeon.surgeon$dispatch("1704417102", new Object[]{this, str});
        } else {
            this.postCode = str;
        }
    }
}
