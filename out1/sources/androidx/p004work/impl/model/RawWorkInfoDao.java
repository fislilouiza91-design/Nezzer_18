package androidx.p004work.impl.model;

import androidx.annotation.NonNull;
import androidx.p002lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.RawQuery;
import java.util.List;
import o2.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Dao
public interface RawWorkInfoDao {
    @NonNull
    @RawQuery(observedEntities = {WorkSpec.class})
    List<WorkSpec.WorkInfoPojo> getWorkInfoPojos(@NonNull e eVar);

    @NonNull
    @RawQuery(observedEntities = {WorkSpec.class})
    LiveData<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosLiveData(@NonNull e eVar);
}
