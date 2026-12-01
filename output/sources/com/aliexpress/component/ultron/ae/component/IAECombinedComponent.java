package com.aliexpress.component.ultron.ae.component;

import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface IAECombinedComponent extends IAEComponent {
    List<IDMComponent> getComponentList();

    void setComponentList(List<IDMComponent> list);
}
