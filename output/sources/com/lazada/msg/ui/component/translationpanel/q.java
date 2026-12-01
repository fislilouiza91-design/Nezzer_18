package com.lazada.msg.ui.component.translationpanel;

import android.view.View;
import com.taobao.message.opensdk.widget.listener.IEventDispatch;
import com.taobao.message.opensdk.widget.listener.IEventHandler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface q extends IEventDispatch, IEventHandler {
    void doTranslationValues(String str);

    String getTranslationEditText();

    View getTranslationRootView();

    void hideTranslationPanel(boolean z12);

    void refreshTranslationPanel();
}
