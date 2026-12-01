package com.alibaba.aliexpress.painter.cache.preFetch;

import android.os.RemoteException;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.c;
import anetwork.channel.d;
import anetwork.channel.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.IOException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements c, d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ParcelableInputStream f7917a;

    @Override // anetwork.channel.c
    public final void onFinished(@Nullable g gVar, @Nullable Object obj) throws RemoteException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "468203629")) {
            iSurgeon.surgeon$dispatch("468203629", new Object[]{this, gVar, obj});
            return;
        }
        PreFetchExecutor preFetchExecutor = PreFetchExecutor.f7905a;
        if (preFetchExecutor.i()) {
            System.out.println("PreFetchExecutor.downloadAndParse() - 网络请求完成");
            System.out.println(i.l(gVar == null ? null : Integer.valueOf(gVar.getHttpCode()), "PreFetchExecutor.downloadAndParse() - httpCode: "));
        }
        PreFetchExecutor.e();
        if (gVar == null || this.f7917a == null) {
            return;
        }
        int httpCode = gVar.getHttpCode();
        if (200 > httpCode || httpCode > 299) {
            if (preFetchExecutor.i()) {
                System.out.println(i.l(Integer.valueOf(gVar.getHttpCode()), "PreFetchExecutor.downloadAndParse() - HTTP请求失败，httpCode: "));
                return;
            }
            return;
        }
        try {
            ParcelableInputStream parcelableInputStream = this.f7917a;
            i.c(parcelableInputStream);
            int iAvailable = parcelableInputStream.available();
            byte[] bArr = new byte[iAvailable];
            ParcelableInputStream parcelableInputStream2 = this.f7917a;
            i.c(parcelableInputStream2);
            parcelableInputStream2.read(bArr);
            if (preFetchExecutor.i()) {
                System.out.println("PreFetchExecutor.downloadAndParse() - 读取到数据大小: " + iAvailable + " bytes");
            }
            PreFetchExecutor.d(bArr);
            if (preFetchExecutor.i()) {
                System.out.println("PreFetchExecutor.downloadAndParse() - 状态切换到:  DOWNLOADING");
            }
            preFetchExecutor.j().execute(new PreFetchExecutor.a(PreFetchExecutor.FetchState.DOWNLOADING));
        } catch (IOException e10) {
            if (PreFetchExecutor.f7905a.i()) {
                System.out.println(i.l(e10.getMessage(), "PreFetchExecutor.downloadAndParse() - IOException: "));
            }
        }
    }

    @Override // anetwork.channel.d
    public final void onInputStreamGet(@Nullable ParcelableInputStream parcelableInputStream, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377237902")) {
            iSurgeon.surgeon$dispatch("377237902", new Object[]{this, parcelableInputStream, obj});
        } else {
            this.f7917a = parcelableInputStream;
        }
    }
}
