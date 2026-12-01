package com.taobao.message.opensdk.component.panel;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.opensdk.util.DisplayUtil;
import com.taobao.message.opensdk.util.UiUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class KeyBoardPanelSwitch {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "KeyBoardPanelSwitch";
    private static final int heightThreshold = 300;
    private Activity mActivity;
    private View mFocus;
    private InputMethodManager mInputManager;
    private View mResize;
    private View mTarget;
    private boolean shouldPanelOn;
    private int preDiff = 0;
    private int mKeyboardHeight = 0;
    private final int minHeight = DisplayUtil.dip2px(160.0f);

    /* JADX INFO: Access modifiers changed from: private */
    public void changeKeyboardHeight(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1070647963")) {
            iSurgeon.surgeon$dispatch("1070647963", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        int i2 = this.minHeight;
        if (i < i2) {
            i = i2;
        }
        if (this.mKeyboardHeight != i) {
            this.mKeyboardHeight = i;
            addIntSharedpreferences(i);
            MessageLog.d(TAG, "changeKeyboardHeight mKeyboardHeight=" + this.mKeyboardHeight);
        }
    }

    private int getHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1121395802")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1121395802", new Object[]{this})).intValue();
        }
        int keyBoardHeight = UiUtils.getKeyBoardHeight();
        int i = this.minHeight;
        return keyBoardHeight < i ? i : keyBoardHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hide(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540753692")) {
            iSurgeon.surgeon$dispatch("-540753692", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        if (z2) {
            this.mFocus.clearFocus();
        }
        if (z && !this.shouldPanelOn) {
            this.mActivity.getWindow().setSoftInputMode(18);
        }
        this.mResize.setVisibility(this.shouldPanelOn ? 0 : 8);
    }

    private boolean hideSoftInput() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1589017910") ? ((Boolean) iSurgeon.surgeon$dispatch("-1589017910", new Object[]{this})).booleanValue() : this.mInputManager.hideSoftInputFromWindow(this.mFocus.getWindowToken(), 2);
    }

    public static KeyBoardPanelSwitch with(@NonNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-827389703")) {
            return (KeyBoardPanelSwitch) iSurgeon.surgeon$dispatch("-827389703", new Object[]{activity});
        }
        KeyBoardPanelSwitch keyBoardPanelSwitch = new KeyBoardPanelSwitch();
        keyBoardPanelSwitch.mActivity = activity;
        keyBoardPanelSwitch.mInputManager = (InputMethodManager) activity.getSystemService("input_method");
        return keyBoardPanelSwitch;
    }

    public void addIntSharedpreferences(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1946545884")) {
            iSurgeon.surgeon$dispatch("-1946545884", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.mActivity.getApplication()).edit();
        editorEdit.putInt(UiUtils.Preference_KeyBoardHeight, i);
        editorEdit.apply();
    }

    public KeyBoardPanelSwitch build() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206602037")) {
            return (KeyBoardPanelSwitch) iSurgeon.surgeon$dispatch("1206602037", new Object[]{this});
        }
        this.mActivity.getWindow().setSoftInputMode(19);
        measureKeyBoard(this.mActivity);
        return this;
    }

    public KeyBoardPanelSwitch focusOn(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2061394746")) {
            return (KeyBoardPanelSwitch) iSurgeon.surgeon$dispatch("-2061394746", new Object[]{this, view});
        }
        this.mFocus = view;
        return this;
    }

    public KeyBoardPanelSwitch focusWith(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1378690687")) {
            return (KeyBoardPanelSwitch) iSurgeon.surgeon$dispatch("1378690687", new Object[]{this, view});
        }
        this.mTarget = view;
        return this;
    }

    public boolean hideAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1149390857")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1149390857", new Object[]{this})).booleanValue();
        }
        this.shouldPanelOn = false;
        if (hideSoftInput() && this.mResize.getVisibility() == 8) {
            return false;
        }
        this.mActivity.getWindow().setSoftInputMode(18);
        this.mResize.setVisibility(8);
        return true;
    }

    public boolean isKeyBoardShowing() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545052492")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1545052492", new Object[]{this})).booleanValue();
        }
        if (this.mTarget == null) {
            return false;
        }
        Rect rect = new Rect();
        this.mTarget.getWindowVisibleDisplayFrame(rect);
        return this.mTarget.getRootView().getHeight() - rect.bottom > heightThreshold;
    }

    public boolean isResizeShowing() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "224927137")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("224927137", new Object[]{this})).booleanValue();
        }
        View view = this.mResize;
        return view != null && view.getVisibility() == 0;
    }

    public void measureKeyBoard(@NonNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2126010129")) {
            iSurgeon.surgeon$dispatch("2126010129", new Object[]{this, activity});
        } else {
            activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.taobao.message.opensdk.component.panel.KeyBoardPanelSwitch.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    int i;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2023814963")) {
                        iSurgeon2.surgeon$dispatch("-2023814963", new Object[]{this});
                        return;
                    }
                    Rect rect = new Rect();
                    KeyBoardPanelSwitch.this.mTarget.getWindowVisibleDisplayFrame(rect);
                    int height = KeyBoardPanelSwitch.this.mTarget.getRootView().getHeight();
                    int i2 = height - rect.bottom;
                    StringBuilder sbA = q.a(height, "screenHeight:", " r.bottom:");
                    sbA.append(rect.bottom);
                    sbA.append(" heightDifference:");
                    sbA.append(i2);
                    MessageLog.d(KeyBoardPanelSwitch.TAG, sbA.toString());
                    if (i2 <= KeyBoardPanelSwitch.heightThreshold) {
                        if (i2 <= KeyBoardPanelSwitch.heightThreshold) {
                            if (KeyBoardPanelSwitch.this.preDiff != i2) {
                                if (i2 > 0) {
                                    KeyBoardPanelSwitch.this.hide(true, false);
                                } else {
                                    KeyBoardPanelSwitch.this.hide(true, true);
                                }
                            }
                            KeyBoardPanelSwitch.this.preDiff = i2;
                            return;
                        }
                        return;
                    }
                    if (KeyBoardPanelSwitch.this.preDiff != i2) {
                        KeyBoardPanelSwitch keyBoardPanelSwitch = KeyBoardPanelSwitch.this;
                        if (keyBoardPanelSwitch.preDiff <= KeyBoardPanelSwitch.heightThreshold) {
                            i = KeyBoardPanelSwitch.this.preDiff;
                        } else {
                            i = i2 > KeyBoardPanelSwitch.this.preDiff ? i2 - KeyBoardPanelSwitch.this.preDiff : 0;
                        }
                        keyBoardPanelSwitch.changeKeyboardHeight(i2 - i);
                        KeyBoardPanelSwitch.this.mActivity.getWindow().setSoftInputMode(18);
                        KeyBoardPanelSwitch.this.shouldPanelOn = false;
                        KeyBoardPanelSwitch.this.hide(false, false);
                    }
                    KeyBoardPanelSwitch.this.preDiff = i2;
                }
            });
        }
    }

    public void resizeLayout4KeyBoard(@NonNull View view, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346828264")) {
            iSurgeon.surgeon$dispatch("-1346828264", new Object[]{this, view, Integer.valueOf(i)});
            return;
        }
        MessageLog.d(TAG, "resizeLayout4KeyBoard height:" + i);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.height == i) {
            return;
        }
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public KeyBoardPanelSwitch resizeOn(@NonNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376474900")) {
            return (KeyBoardPanelSwitch) iSurgeon.surgeon$dispatch("-376474900", new Object[]{this, view});
        }
        this.mResize = view;
        return this;
    }

    public KeyBoardPanelSwitch setTranslucent(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225694650")) {
            return (KeyBoardPanelSwitch) iSurgeon.surgeon$dispatch("-225694650", new Object[]{this, Boolean.valueOf(z)});
        }
        this.mTarget.setFitsSystemWindows(z);
        return this;
    }

    public void show() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192258615")) {
            iSurgeon.surgeon$dispatch("-1192258615", new Object[]{this});
            return;
        }
        this.shouldPanelOn = true;
        if (hideSoftInput() && this.mResize.getVisibility() == 0) {
            return;
        }
        resizeLayout4KeyBoard(this.mResize, getHeight());
        this.mActivity.getWindow().setSoftInputMode(34);
        this.mResize.setVisibility(0);
    }

    public void showSoftInput() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919991809")) {
            iSurgeon.surgeon$dispatch("1919991809", new Object[]{this});
        } else {
            this.mFocus.requestFocus();
            this.mFocus.post(new Runnable() { // from class: com.taobao.message.opensdk.component.panel.KeyBoardPanelSwitch.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // java.lang.Runnable
                public void run() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-889004665")) {
                        iSurgeon2.surgeon$dispatch("-889004665", new Object[]{this});
                    } else {
                        KeyBoardPanelSwitch.this.mInputManager.showSoftInput(KeyBoardPanelSwitch.this.mFocus, 0);
                    }
                }
            });
        }
    }
}
