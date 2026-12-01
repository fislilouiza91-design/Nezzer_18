package com.aliexpress.android.globalhouyi.norm;

import android.content.Context;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.layermanager.PopRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface IFaceAdapter {
    boolean cancelCrowdPopCheckRequest(PopRequest popRequest);

    boolean cancelPopCheckRequest(PopRequest popRequest);

    boolean doneConstraintMockRequest();

    String getCurAppVersion(Context context);

    long getCurrentTimeStamp(Context context);

    String getDeviceId();

    String getUserId();

    void navToUrl(Context context, String str);

    void onSetUpFinished();

    void prepareCrowdPopCheckRequest(PopRequest popRequest);

    void preparePopCheckRequest(PopRequest popRequest);

    void registerNavPreprocessor(Context context, PopLayer popLayer);

    void registerTrackViewTypes(Context context, PopLayer popLayer);

    boolean runNewRunnable(Runnable runnable);

    boolean startCrowdPopCheckRequest(PopRequest popRequest, ICrowdCheckRequestListener iCrowdCheckRequestListener);

    boolean startPopCheckRequest(PopRequest popRequest, IUserCheckRequestListener iUserCheckRequestListener);
}
