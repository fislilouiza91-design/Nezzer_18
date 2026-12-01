package com.alibaba.aliexpress.android.search.activate.bean;

import androidx.annotation.Keep;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import w9.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/alibaba/aliexpress/android/search/activate/bean/ActivateBaseViewModel;", "Lw9/a;", "<init>", "()V", "Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", "getBean", "()Lcom/alibaba/aliexpress/android/search/core/net/bean/BaseSearchBean;", CodeInputView.EMPTY_TEXT, "tItemType", "Ljava/lang/String;", "getTItemType", "()Ljava/lang/String;", "setTItemType", "(Ljava/lang/String;)V", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class ActivateBaseViewModel extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String tItemType;

    @Override // w9.a
    @Nullable
    public BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "311399073")) {
            return (BaseSearchBean) iSurgeon.surgeon$dispatch("311399073", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public String getTItemType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1882246842") ? (String) iSurgeon.surgeon$dispatch("1882246842", new Object[]{this}) : this.tItemType;
    }

    public void setTItemType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "549872380")) {
            iSurgeon.surgeon$dispatch("549872380", new Object[]{this, str});
        } else {
            this.tItemType = str;
        }
    }
}
