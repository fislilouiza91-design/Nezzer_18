package com.taobao.android.ultron.datamodel.imp.diff;

import com.taobao.android.ultron.common.model.IDMComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ReplaceDiffInfo implements ComponentDiffInfo {
    IDMComponent component;
    int position;
    IDMComponent replaced;

    public IDMComponent getComponent() {
        return this.component;
    }

    public int getPosition() {
        return this.position;
    }

    public IDMComponent getReplaced() {
        return this.replaced;
    }

    public void setComponent(IDMComponent iDMComponent) {
        this.component = iDMComponent;
    }

    public void setPosition(int i12) {
        this.position = i12;
    }

    public void setReplaced(IDMComponent iDMComponent) {
        this.replaced = iDMComponent;
    }
}
