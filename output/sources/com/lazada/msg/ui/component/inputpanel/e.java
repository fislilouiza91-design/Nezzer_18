package com.lazada.msg.ui.component.inputpanel;

import android.app.Activity;
import com.taobao.message.opensdk.widget.listener.IEventDispatch;
import com.taobao.message.opensdk.widget.listener.IEventHandler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface e extends IEventDispatch, IEventHandler {
    void clearInputText();

    void closeTranslation();

    void deleteInputChar();

    CharSequence getInputText();

    void openTranslation();

    void setInputSelection(int i12, int i13);

    void setInputText(CharSequence charSequence);

    void showLzdMallTheme();

    void showSoftInputFromWindow(Activity activity);
}
