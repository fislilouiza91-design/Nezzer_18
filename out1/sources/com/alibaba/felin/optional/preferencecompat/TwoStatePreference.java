package com.alibaba.felin.optional.preferencecompat;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.preference.Preference;
import android.text.TextUtils;
import android.util.AttributeSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class TwoStatePreference extends FelinPreference {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f10861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10864j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10865k;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10866a;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f10866a = parcel.readInt() == 1;
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f10866a ? 1 : 0);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public final void a(boolean z10) {
        boolean z11 = this.f10863i != z10;
        if (z11 || !this.f10864j) {
            this.f10863i = z10;
            this.f10864j = true;
            persistBoolean(z10);
            if (z11) {
                notifyDependencyChange(shouldDisableDependents());
                notifyChanged();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final void b() {
        boolean z10;
        int i10;
        CharSequence summary;
        if (!this.f10863i || TextUtils.isEmpty(this.f10861g)) {
            if (this.f10863i || TextUtils.isEmpty(this.f10862h)) {
                z10 = true;
            } else {
                this.f10852b.setText(this.f10862h);
            }
            if (z10) {
                summary = getSummary();
                if (!TextUtils.isEmpty(summary)) {
                    this.f10852b.setText(summary);
                    z10 = false;
                }
            }
            i10 = z10 ? 8 : 0;
            if (i10 != this.f10852b.getVisibility()) {
                this.f10852b.setVisibility(i10);
            }
        }
        this.f10852b.setText(this.f10861g);
        z10 = false;
        if (z10) {
            summary = getSummary();
            if (!TextUtils.isEmpty(summary)) {
                this.f10852b.setText(summary);
                z10 = false;
            }
        }
        if (z10) {
        }
        if (i10 != this.f10852b.getVisibility()) {
            this.f10852b.setVisibility(i10);
        }
    }

    @Override // android.preference.Preference
    public final void onClick() {
        super.onClick();
        boolean z10 = !this.f10863i;
        if (callChangeListener(Boolean.valueOf(z10))) {
            a(z10);
        }
    }

    @Override // android.preference.Preference
    public final Object onGetDefaultValue(TypedArray typedArray, int i10) {
        return Boolean.valueOf(typedArray.getBoolean(i10, false));
    }

    @Override // android.preference.Preference
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        a(savedState.f10866a);
    }

    @Override // android.preference.Preference
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (isPersistent()) {
            return parcelableOnSaveInstanceState;
        }
        SavedState savedState = new SavedState(parcelableOnSaveInstanceState);
        savedState.f10866a = this.f10863i;
        return savedState;
    }

    @Override // android.preference.Preference
    public final void onSetInitialValue(boolean z10, Object obj) {
        a(z10 ? getPersistedBoolean(this.f10863i) : ((Boolean) obj).booleanValue());
    }

    @Override // android.preference.Preference
    public final boolean shouldDisableDependents() {
        boolean z10;
        if (this.f10865k) {
            z10 = this.f10863i;
        } else {
            z10 = !this.f10863i;
        }
        return z10 || super.shouldDisableDependents();
    }
}
