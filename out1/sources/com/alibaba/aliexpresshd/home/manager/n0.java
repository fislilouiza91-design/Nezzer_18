package com.alibaba.aliexpresshd.home.manager;

import android.widget.ImageView;
import com.alibaba.felin.core.countdown.RichFloorCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n0 implements we.h<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f8272a;

    public n0(o0 o0Var) {
        this.f8272a = o0Var;
    }

    @Override // we.h
    public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1233404578")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1233404578", new Object[]{this, imageView, obj})).booleanValue();
        }
        o0 o0Var = this.f8272a;
        if (o0Var.w0()) {
            RichFloorCountDownView richFloorCountDownView = o0Var.J;
            if (richFloorCountDownView != null) {
                richFloorCountDownView.setVisibility(0);
            }
            RichFloorCountDownView richFloorCountDownView2 = o0Var.J;
            if (richFloorCountDownView2 != null) {
                richFloorCountDownView2.startCountDown(o0Var.s());
                return false;
            }
        } else {
            RichFloorCountDownView richFloorCountDownView3 = o0Var.J;
            if (richFloorCountDownView3 != null) {
                richFloorCountDownView3.setVisibility(8);
                return false;
            }
        }
        return false;
    }

    @Override // we.h
    public final boolean b(@Nullable ImageView imageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527703188")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-527703188", new Object[]{this, imageView})).booleanValue();
        }
        o0 o0Var = this.f8272a;
        if (o0Var.w0()) {
            o0Var.A0();
        } else {
            o0Var.z0();
        }
        return true;
    }
}
