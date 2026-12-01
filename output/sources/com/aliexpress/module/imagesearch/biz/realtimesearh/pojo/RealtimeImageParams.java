package com.aliexpress.module.imagesearch.biz.realtimesearh.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/module/imagesearch/biz/realtimesearh/pojo/RealtimeImageParams;", "", "imageInput", "Lcom/aliexpress/module/imagesearch/biz/realtimesearh/pojo/ImageInput;", "(Lcom/aliexpress/module/imagesearch/biz/realtimesearh/pojo/ImageInput;)V", "getImageInput", "()Lcom/aliexpress/module/imagesearch/biz/realtimesearh/pojo/ImageInput;", "setImageInput", "imageOutput", "Lcom/aliexpress/module/imagesearch/biz/realtimesearh/pojo/ImageOutput;", "getImageOutput", "()Lcom/aliexpress/module/imagesearch/biz/realtimesearh/pojo/ImageOutput;", "setImageOutput", "(Lcom/aliexpress/module/imagesearch/biz/realtimesearh/pojo/ImageOutput;)V", "isDarkFrame", "", "()Z", "setDarkFrame", "(Z)V", "shouldNavigate", "getShouldNavigate", "setShouldNavigate", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RealtimeImageParams {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private ImageInput imageInput;

    @Nullable
    private ImageOutput imageOutput;
    private boolean isDarkFrame;
    private boolean shouldNavigate;

    public RealtimeImageParams(@NotNull ImageInput imageInput) {
        i.f(imageInput, "imageInput");
        this.imageInput = imageInput;
    }

    @NotNull
    public final ImageInput getImageInput() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-408525982") ? (ImageInput) iSurgeon.surgeon$dispatch("-408525982", new Object[]{this}) : this.imageInput;
    }

    @Nullable
    public final ImageOutput getImageOutput() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1099241026") ? (ImageOutput) iSurgeon.surgeon$dispatch("-1099241026", new Object[]{this}) : this.imageOutput;
    }

    public final boolean getShouldNavigate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "313646185") ? ((Boolean) iSurgeon.surgeon$dispatch("313646185", new Object[]{this})).booleanValue() : this.shouldNavigate;
    }

    public final boolean isDarkFrame() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2038279498") ? ((Boolean) iSurgeon.surgeon$dispatch("-2038279498", new Object[]{this})).booleanValue() : this.isDarkFrame;
    }

    public final void setDarkFrame(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "136559166")) {
            iSurgeon.surgeon$dispatch("136559166", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isDarkFrame = z12;
        }
    }

    public final void setImageInput(@NotNull ImageInput imageInput) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "540730314")) {
            iSurgeon.surgeon$dispatch("540730314", new Object[]{this, imageInput});
        } else {
            i.f(imageInput, "<set-?>");
            this.imageInput = imageInput;
        }
    }

    public final void setImageOutput(@Nullable ImageOutput imageOutput) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2131319518")) {
            iSurgeon.surgeon$dispatch("2131319518", new Object[]{this, imageOutput});
        } else {
            this.imageOutput = imageOutput;
        }
    }

    public final void setShouldNavigate(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-625613541")) {
            iSurgeon.surgeon$dispatch("-625613541", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.shouldNavigate = z12;
        }
    }
}
