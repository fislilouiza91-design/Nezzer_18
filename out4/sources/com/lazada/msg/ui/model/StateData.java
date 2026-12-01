package com.lazada.msg.ui.model;

import android.content.Context;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kp1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class StateData implements TypeData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public CharSequence hint;
    public boolean hintCharSet;

    @StringRes
    public int hintResId;
    public boolean hintResIdSet;

    @DrawableRes
    public int iconResId;
    public boolean isError;
    public boolean showDefault;
    public boolean showRefresh;
    public CharSequence title;
    public boolean titleCharSet;

    @StringRes
    public int titleResId;
    public boolean titleResIdSet;
    public b trackData;

    public StateData() {
        this(false);
    }

    @Override // com.lazada.msg.ui.model.TypeData
    public int getDataType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1179375600")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1179375600", new Object[]{this})).intValue();
        }
        return 2147483644;
    }

    @Nullable
    public CharSequence getHint(@Nullable Context context) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1993401940")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("-1993401940", new Object[]{this, context});
        }
        if (this.hintCharSet) {
            return this.hint;
        }
        if (!this.hintResIdSet || (i = this.hintResId) == 0 || context == null) {
            return null;
        }
        return context.getString(i);
    }

    @Nullable
    public CharSequence getTitle(@Nullable Context context) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1643705699")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("1643705699", new Object[]{this, context});
        }
        if (this.titleCharSet) {
            return this.title;
        }
        if (!this.titleResIdSet || (i = this.titleResId) == 0 || context == null) {
            return null;
        }
        return context.getString(i);
    }

    public StateData setHint(@Nullable CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1115360013")) {
            return (StateData) iSurgeon.surgeon$dispatch("-1115360013", new Object[]{this, charSequence});
        }
        this.hint = charSequence;
        this.hintResIdSet = false;
        this.hintResId = 0;
        this.hintCharSet = true;
        return this;
    }

    public StateData setIcon(@DrawableRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023505816")) {
            return (StateData) iSurgeon.surgeon$dispatch("-1023505816", new Object[]{this, Integer.valueOf(i)});
        }
        this.iconResId = i;
        return this;
    }

    public StateData setShowDefault(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275858684")) {
            return (StateData) iSurgeon.surgeon$dispatch("-275858684", new Object[]{this, Boolean.valueOf(z)});
        }
        this.showDefault = z;
        return this;
    }

    public StateData setShowRefresh(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "232076318")) {
            return (StateData) iSurgeon.surgeon$dispatch("232076318", new Object[]{this, Boolean.valueOf(z)});
        }
        this.showRefresh = z;
        return this;
    }

    public StateData setTitle(@Nullable CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31474302")) {
            return (StateData) iSurgeon.surgeon$dispatch("-31474302", new Object[]{this, charSequence});
        }
        this.title = charSequence;
        this.titleResIdSet = false;
        this.titleResId = 0;
        this.titleCharSet = true;
        return this;
    }

    public StateData(boolean z) {
        this.iconResId = 0;
        this.titleResId = 0;
        this.titleResIdSet = false;
        this.titleCharSet = true;
        this.hintResId = 0;
        this.hintResIdSet = false;
        this.hintCharSet = true;
        this.showDefault = true;
        this.isError = z;
        this.showRefresh = z;
    }

    public StateData setHint(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1715614198")) {
            return (StateData) iSurgeon.surgeon$dispatch("1715614198", new Object[]{this, Integer.valueOf(i)});
        }
        this.hintResId = i;
        this.hintResIdSet = true;
        this.hint = null;
        this.hintCharSet = false;
        return this;
    }

    public StateData setTitle(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2042371655")) {
            return (StateData) iSurgeon.surgeon$dispatch("2042371655", new Object[]{this, Integer.valueOf(i)});
        }
        this.titleResId = i;
        this.titleResIdSet = true;
        this.title = null;
        this.titleCharSet = false;
        return this;
    }

    public StateData(@NonNull StateData stateData) {
        this.iconResId = 0;
        this.titleResId = 0;
        this.titleResIdSet = false;
        this.titleCharSet = true;
        this.hintResId = 0;
        this.hintResIdSet = false;
        this.hintCharSet = true;
        this.showRefresh = false;
        this.showDefault = true;
        this.isError = stateData.isError;
        this.iconResId = stateData.iconResId;
        this.titleResId = stateData.titleResId;
        this.titleResIdSet = stateData.titleResIdSet;
        this.title = stateData.title;
        this.titleCharSet = stateData.titleCharSet;
        this.hintResId = stateData.hintResId;
        this.hintResIdSet = stateData.hintResIdSet;
        this.hint = stateData.hint;
        this.hintCharSet = stateData.hintCharSet;
        this.showRefresh = stateData.showRefresh;
    }
}
